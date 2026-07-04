package dev.zaladrion.gui;

public class ImGuiLoader {
    private static boolean initialized = false;

    public static void onInitialize() {
        initialized = true;
    }

    public static void onRender() {
        if (initialized) {
            ClickGui.render();
        }
    }

    public static void onDestroy() {
        initialized = false;
    }
}
