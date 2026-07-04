package dev.zaladrion.notification;

import java.util.ArrayList;
import java.util.List;

public class NotificationManager {
    public enum Type {
        SUCCESS, WARNING, ERROR, INFO
    }

    public static class Notification {
        public String message;
        public Type type;
        public long timer;
        public float alpha = 0f;

        public Notification(String message, Type type) {
            this.message = message;
            this.type = type;
            this.timer = System.currentTimeMillis() + 3000;
        }
    }

    private static final List<Notification> notifications = new ArrayList<>();

    public static void add(String message, Type type) {
        notifications.add(new Notification(message, type));
    }

    public static void render() {
        removeExpired();
    }

    public static List<Notification> getNotifications() {
        removeExpired();
        return List.copyOf(notifications);
    }

    private static void removeExpired() {
        long now = System.currentTimeMillis();
        notifications.removeIf(notification -> notification.timer <= now);
    }
}
