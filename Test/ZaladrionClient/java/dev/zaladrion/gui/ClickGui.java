package dev.zaladrion.gui;

import dev.zaladrion.module.Category;

public class ClickGui {
    private static boolean visible = false;
    private static Category activeCategory = Category.COMBAT;

    public static void render() {
        // The in-game GUI is rendered via a Minecraft Screen and does not rely on ImGui.
    }

    public static void setVisible(boolean visible) {
        ClickGui.visible = visible;
    }

    public static boolean isVisible() {
        return visible;
    }

    public static Category getActiveCategory() {
        return activeCategory;
    }

    public static void setActiveCategory(Category category) {
        if (category != null) {
            activeCategory = category;
        }
    }
}
