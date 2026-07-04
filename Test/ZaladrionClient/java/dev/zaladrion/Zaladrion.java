package dev.zaladrion;

import dev.zaladrion.command.CommandManager;
import dev.zaladrion.config.ConfigManager;
import dev.zaladrion.event.EventBus;
import dev.zaladrion.event.events.KeyEvent;
import dev.zaladrion.gui.ClickGui;
import dev.zaladrion.gui.ZaladrionClickGuiScreen;
import dev.zaladrion.module.ModuleManager;
import dev.zaladrion.service.LocalProtocolService;
import dev.zaladrion.service.ServiceManager;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Zaladrion implements ClientModInitializer {
    public static final String MOD_ID = "zaladrion";
    public static final String MOD_NAME = "Zaladrion";
    public static final String PROTOCOL_VERSION = "1";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_NAME);
    public static final MinecraftClient MC = MinecraftClient.getInstance();

    private LocalProtocolService protocolService;

    @Override
    public void onInitializeClient() {
        LOGGER.info("Initializing Zaladrion client backend");

        CommandManager.initialize();
        ModuleManager.initialize();
        ConfigManager.initialize(MC.runDirectory);
        ConfigManager.load();

        protocolService = new LocalProtocolService(27864);
        ServiceManager.register(protocolService);
        ServiceManager.initializeAll();

        ClientTickEvents.END_CLIENT_TICK.register(client -> ModuleManager.onClientTick());
        
        EventBus.subscribe(KeyEvent.class, event -> {
            if (event.getKey() == org.lwjgl.glfw.GLFW.GLFW_KEY_RIGHT_SHIFT && event.getAction() == org.lwjgl.glfw.GLFW.GLFW_PRESS) {
                ClickGui.setVisible(!ClickGui.isVisible());
                if (ClickGui.isVisible()) {
                    MC.setScreen(new ZaladrionClickGuiScreen());
                } else if (MC.currentScreen instanceof ZaladrionClickGuiScreen) {
                    MC.setScreen(null);
                }
            }
        });

        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            ConfigManager.save();
            if (protocolService != null) {
                protocolService.shutdown();
            }
        }, "Zaladrion Shutdown"));
    }
}
