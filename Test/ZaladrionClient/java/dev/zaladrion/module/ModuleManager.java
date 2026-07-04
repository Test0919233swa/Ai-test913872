package dev.zaladrion.module;

import dev.zaladrion.event.EventBus;
import dev.zaladrion.event.events.KeyEvent;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

public class ModuleManager {
    private static final List<Module> modules = new ArrayList<>();
    private static boolean initialized;

    public static void initialize() {
        if (initialized) {
            return;
        }
        initialized = true;

        addModule(new dev.zaladrion.module.modules.hud.FpsCounter());
        addModule(new dev.zaladrion.module.modules.hud.PingDisplay());
        addModule(new dev.zaladrion.module.modules.hud.CpsCounter());
        addModule(new dev.zaladrion.module.modules.hud.BpsCounter());
        addModule(new dev.zaladrion.module.modules.hud.Coordinates());
        addModule(new dev.zaladrion.module.modules.hud.Direction());
        addModule(new dev.zaladrion.module.modules.hud.ArmorHud());
        addModule(new dev.zaladrion.module.modules.hud.DurabilityHud());
        addModule(new dev.zaladrion.module.modules.hud.TotemCounter());
        addModule(new dev.zaladrion.module.modules.hud.PotionEffects());
        addModule(new dev.zaladrion.module.modules.hud.ActiveModules());
        addModule(new dev.zaladrion.module.modules.hud.Watermark());
        addModule(new dev.zaladrion.module.modules.visual.Fullbright());
        addModule(new dev.zaladrion.module.modules.visual.Zoom());
        addModule(new dev.zaladrion.module.modules.visual.CustomCrosshair());
        addModule(new dev.zaladrion.module.modules.visual.BetterTooltips());
        addModule(new dev.zaladrion.module.modules.visual.ItemDurabilityOverlay());
        addModule(new dev.zaladrion.module.modules.visual.NoPumpkinOverlay());
        addModule(new dev.zaladrion.module.modules.visual.NoFireOverlay());
        addModule(new dev.zaladrion.module.modules.visual.ClearWater());
        addModule(new dev.zaladrion.module.modules.visual.GuiScaleOverride());
        addModule(new dev.zaladrion.module.modules.utility.Waypoints());
        addModule(new dev.zaladrion.module.modules.utility.DeathWaypoint());
        addModule(new dev.zaladrion.module.modules.utility.InventorySearch());
        addModule(new dev.zaladrion.module.modules.utility.FriendManagerModule());
        addModule(new dev.zaladrion.module.modules.utility.CoordinateClipboard());
        addModule(new dev.zaladrion.module.modules.utility.ConfigProfiles());
        addModule(new dev.zaladrion.module.modules.utility.KeybindManagerModule());
        addModule(new dev.zaladrion.module.modules.chat.ChatTimestamps());
        addModule(new dev.zaladrion.module.modules.chat.ChatFilter());
        addModule(new dev.zaladrion.module.modules.chat.ChatSearch());
        addModule(new dev.zaladrion.module.modules.chat.ChatCopy());
        addModule(new dev.zaladrion.module.modules.chat.CommandShortcuts());
        addModule(new dev.zaladrion.module.modules.economy.AhSellShortcut());
        addModule(new dev.zaladrion.module.modules.economy.QuickHome());
        addModule(new dev.zaladrion.module.modules.economy.QuickSpawn());
        addModule(new dev.zaladrion.module.modules.economy.QuickWarp());
        addModule(new dev.zaladrion.module.modules.economy.CommandMacroManager());
        addModule(new dev.zaladrion.module.modules.economy.EconomyHud());
        addModule(new dev.zaladrion.module.modules.economy.AuctionNotifications());
        addModule(new dev.zaladrion.module.modules.combat.Aimbot());
        
        EventBus.subscribe(KeyEvent.class, event -> {
            if (event.getAction() == org.lwjgl.glfw.GLFW.GLFW_PRESS) {
                for (Module module : modules) {
                    if (module.getKeybind() == event.getKey() && module.getKeybind() != 0) {
                        module.toggle();
                    }
                }
            }
        });
    }

    public static void addModule(Module module) {
        modules.add(module);
    }

    public static List<Module> getModules() {
        return Collections.unmodifiableList(modules);
    }

    public static List<Module> getModulesByCategory(Category category) {
        return modules.stream().filter(m -> m.getCategory() == category).collect(Collectors.toList());
    }

    public static List<Module> getModulesByCategoryAndQuery(Category category, String query) {
        String normalizedQuery = normalize(query);
        return modules.stream()
                .filter(module -> module.getCategory() == category)
                .filter(module -> normalizedQuery.isBlank()
                        || normalize(module.getName()).contains(normalizedQuery)
                        || normalize(module.getDescription()).contains(normalizedQuery))
                .collect(Collectors.toList());
    }

    @SuppressWarnings("unchecked")
    public static <T extends Module> T getModule(Class<T> clazz) {
        for (Module module : modules) {
            if (module.getClass() == clazz) {
                return (T) module;
            }
        }
        return null;
    }

    public static Module getModuleByName(String name) {
        String normalizedName = normalize(name);
        for (Module module : modules) {
            if (normalize(module.getName()).equals(normalizedName)) {
                return module;
            }
        }
        return null;
    }

    public static boolean setModuleEnabled(String name, boolean enabled) {
        Module module = getModuleByName(name);
        if (module == null) {
            return false;
        }
        module.setEnabled(enabled);
        return true;
    }

    public static void onClientTick() {
        for (Module module : modules) {
            if (module.isEnabled()) {
                module.onTick();
            }
        }
    }

    private static String normalize(String value) {
        return value == null ? "" : value.toLowerCase(Locale.ROOT).replace(" ", "").replace("_", "");
    }
}
