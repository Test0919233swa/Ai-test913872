package dev.zaladrion.module;

public enum Category {
    COMBAT("Combat", "C"),
    MOVEMENT("Movement", "M"),
    PLAYER("Player", "P"),
    RENDER("Render", "R"),
    UTILITY("Utility", "U"),
    VISUAL("Visual", "V"),
    CHAT("Chat", "Ch"),
    ECONOMY("Economy", "E"),
    HUD("HUD", "H"),
    MISC("Misc", "Mi");

    private final String name;
    private final String icon; // We can use FontAwesome or similar character codes later

    Category(String name, String icon) {
        this.name = name;
        this.icon = icon;
    }

    public String getName() {
        return name;
    }

    public String getIcon() {
        return icon;
    }
}
