package dev.zaladrion.networking;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import dev.zaladrion.Zaladrion;
import dev.zaladrion.config.ConfigManager;
import dev.zaladrion.module.Module;
import dev.zaladrion.module.ModuleManager;
import dev.zaladrion.module.setting.IntSetting;
import dev.zaladrion.module.setting.Setting;

import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public final class LocalIpcServer {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();

    private final int port;
    private HttpServer server;
    private ExecutorService executor;

    public LocalIpcServer(int port) {
        this.port = port;
    }

    public void start() {
        if (server != null) {
            return;
        }

        try {
            server = HttpServer.create(new InetSocketAddress("127.0.0.1", port), 0);
            executor = Executors.newSingleThreadExecutor(runnable -> {
                Thread thread = new Thread(runnable, "Zaladrion IPC");
                thread.setDaemon(true);
                return thread;
            });

            server.createContext("/health", this::handleHealth);
            server.createContext("/state", this::handleState);
            server.createContext("/modules/toggle", this::handleModuleToggle);
            server.createContext("/config/save", this::handleConfigSave);
            server.createContext("/config/reload", this::handleConfigReload);
            server.createContext("/profiles", this::handleProfiles);
            server.createContext("/profiles/switch", this::handleProfileSwitch);
            server.createContext("/profiles/create", this::handleProfileCreate);
            server.setExecutor(executor);
            server.start();

            Zaladrion.LOGGER.info("Zaladrion IPC listening on 127.0.0.1:{}", port);
        } catch (IOException exception) {
            Zaladrion.LOGGER.error("Failed to start Zaladrion IPC server", exception);
        }
    }

    public void stop() {
        if (server != null) {
            server.stop(1);
            server = null;
        }
        if (executor != null) {
            executor.shutdownNow();
            executor = null;
        }
    }

    private void handleHealth(HttpExchange exchange) throws IOException {
        if (!requireMethod(exchange, "GET")) {
            return;
        }

        JsonObject response = new JsonObject();
        response.addProperty("status", "ok");
        response.addProperty("mod", Zaladrion.MOD_ID);
        response.addProperty("name", Zaladrion.MOD_NAME);
        response.addProperty("protocolVersion", Zaladrion.PROTOCOL_VERSION);
        writeJson(exchange, 200, response);
    }

    private void handleState(HttpExchange exchange) throws IOException {
        if (!requireMethod(exchange, "GET")) {
            return;
        }

        writeJson(exchange, 200, createStateSnapshot());
    }

    private void handleModuleToggle(HttpExchange exchange) throws IOException {
        if (!requireMethod(exchange, "POST")) {
            return;
        }

        JsonObject request = readJson(exchange);
        String moduleName = request.has("module") ? request.get("module").getAsString() : "";
        Module module = ModuleManager.getModuleByName(moduleName);
        if (module == null) {
            writeError(exchange, 404, "unknown_module", "Unknown module: " + moduleName);
            return;
        }

        boolean enabled = request.has("enabled") ? request.get("enabled").getAsBoolean() : !module.isEnabled();
        module.setEnabled(enabled);
        ConfigManager.save();

        JsonObject response = new JsonObject();
        response.addProperty("module", module.getName());
        response.addProperty("enabled", module.isEnabled());
        writeJson(exchange, 200, response);
    }

    private void handleConfigSave(HttpExchange exchange) throws IOException {
        if (!requireMethod(exchange, "POST")) {
            return;
        }

        ConfigManager.save();
        writeJson(exchange, 200, okResponse("saved"));
    }

    private void handleConfigReload(HttpExchange exchange) throws IOException {
        if (!requireMethod(exchange, "POST")) {
            return;
        }

        ConfigManager.load();
        writeJson(exchange, 200, createStateSnapshot());
    }

    private void handleProfiles(HttpExchange exchange) throws IOException {
        if (!requireMethod(exchange, "GET")) {
            return;
        }

        JsonObject response = new JsonObject();
        response.addProperty("activeProfile", ConfigManager.getActiveProfileName());
        response.add("profiles", GSON.toJsonTree(ConfigManager.getProfiles()));
        writeJson(exchange, 200, response);
    }

    private void handleProfileSwitch(HttpExchange exchange) throws IOException {
        if (!requireMethod(exchange, "POST")) {
            return;
        }

        JsonObject request = readJson(exchange);
        String profileName = request.has("profile") ? request.get("profile").getAsString() : "";
        boolean switched = ConfigManager.switchProfile(profileName);
        if (!switched) {
            writeError(exchange, 400, "invalid_profile", "Unable to switch profile");
            return;
        }

        JsonObject response = new JsonObject();
        response.addProperty("activeProfile", ConfigManager.getActiveProfileName());
        response.addProperty("profilePath", ConfigManager.getActiveProfileFile().getAbsolutePath());
        writeJson(exchange, 200, response);
    }

    private void handleProfileCreate(HttpExchange exchange) throws IOException {
        if (!requireMethod(exchange, "POST")) {
            return;
        }

        JsonObject request = readJson(exchange);
        String profileName = request.has("profile") ? request.get("profile").getAsString() : "";
        boolean created = ConfigManager.createProfile(profileName);
        if (!created) {
            writeError(exchange, 400, "invalid_profile", "Unable to create profile");
            return;
        }

        JsonObject response = new JsonObject();
        response.addProperty("activeProfile", ConfigManager.getActiveProfileName());
        response.addProperty("profilePath", ConfigManager.getActiveProfileFile().getAbsolutePath());
        writeJson(exchange, 200, response);
    }

    private JsonObject createStateSnapshot() {
        JsonObject root = new JsonObject();
        root.addProperty("protocolVersion", Zaladrion.PROTOCOL_VERSION);
        root.addProperty("activeProfile", ConfigManager.getActiveProfileName());
        if (ConfigManager.getActiveProfileFile() != null) {
            root.addProperty("activeProfilePath", ConfigManager.getActiveProfileFile().getAbsolutePath());
        }

        JsonObject modules = new JsonObject();
        for (Module module : ModuleManager.getModules()) {
            JsonObject moduleJson = new JsonObject();
            moduleJson.addProperty("name", module.getName());
            moduleJson.addProperty("description", module.getDescription());
            moduleJson.addProperty("category", module.getCategory().getName());
            moduleJson.addProperty("enabled", module.isEnabled());
            moduleJson.addProperty("keybind", module.getKeybind());

            JsonObject settings = new JsonObject();
            for (Setting<?> setting : module.getSettings()) {
                JsonObject settingJson = new JsonObject();
                settingJson.addProperty("name", setting.getName());
                settingJson.addProperty("description", setting.getDescription());
                settingJson.addProperty("visible", setting.isVisible());
                Object value = setting.getValue();
                if (value instanceof Boolean booleanValue) {
                    settingJson.addProperty("type", "boolean");
                    settingJson.addProperty("value", booleanValue);
                } else if (value instanceof Number numberValue) {
                    settingJson.addProperty("type", "integer");
                    settingJson.addProperty("value", numberValue);
                    if (setting instanceof IntSetting intSetting) {
                        settingJson.addProperty("min", intSetting.getMin());
                        settingJson.addProperty("max", intSetting.getMax());
                    }
                } else if (value instanceof String stringValue) {
                    settingJson.addProperty("type", "string");
                    settingJson.addProperty("value", stringValue);
                } else {
                    settingJson.addProperty("type", "unknown");
                }
                settings.add(setting.getName(), settingJson);
            }

            moduleJson.add("settings", settings);
            modules.add(module.getName(), moduleJson);
        }
        root.add("modules", modules);
        return root;
    }

    private JsonObject readJson(HttpExchange exchange) throws IOException {
        try (InputStreamReader reader = new InputStreamReader(exchange.getRequestBody(), StandardCharsets.UTF_8)) {
            return JsonParser.parseReader(reader).getAsJsonObject();
        } catch (Exception exception) {
            return new JsonObject();
        }
    }

    private boolean requireMethod(HttpExchange exchange, String method) throws IOException {
        if ("OPTIONS".equals(exchange.getRequestMethod())) {
            writePreflight(exchange);
            return false;
        }

        if (method.equals(exchange.getRequestMethod())) {
            return true;
        }

        writeError(exchange, 405, "method_not_allowed", "Expected " + method);
        return false;
    }

    private JsonObject okResponse(String status) {
        JsonObject response = new JsonObject();
        response.addProperty("status", status);
        return response;
    }

    private void writeError(HttpExchange exchange, int status, String code, String message) throws IOException {
        JsonObject error = new JsonObject();
        error.addProperty("error", code);
        error.addProperty("message", message);
        writeJson(exchange, status, error);
    }

    private void writeJson(HttpExchange exchange, int status, JsonObject response) throws IOException {
        byte[] body = GSON.toJson(response).getBytes(StandardCharsets.UTF_8);
        writeCorsHeaders(exchange);
        exchange.getResponseHeaders().set("Content-Type", "application/json; charset=utf-8");
        exchange.sendResponseHeaders(status, body.length);
        try (OutputStream outputStream = exchange.getResponseBody()) {
            outputStream.write(body);
        }
    }

    private void writePreflight(HttpExchange exchange) throws IOException {
        writeCorsHeaders(exchange);
        exchange.sendResponseHeaders(204, -1);
        exchange.close();
    }

    private void writeCorsHeaders(HttpExchange exchange) {
        exchange.getResponseHeaders().set("Access-Control-Allow-Origin", "*");
        exchange.getResponseHeaders().set("Access-Control-Allow-Methods", "GET, POST, OPTIONS");
        exchange.getResponseHeaders().set("Access-Control-Allow-Headers", "Content-Type");
    }
}
