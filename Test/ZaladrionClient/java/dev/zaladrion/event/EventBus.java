package dev.zaladrion.event;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

public class EventBus {
    private static final Map<Class<? extends Event>, List<Listener<?>>> LISTENERS = new HashMap<>();

    public static <T extends Event> void subscribe(Class<T> eventClass, Consumer<T> callback) {
        subscribe(eventClass, 0, callback);
    }

    public static <T extends Event> void subscribe(Class<T> eventClass, int priority, Consumer<T> callback) {
        LISTENERS.computeIfAbsent(eventClass, k -> new ArrayList<>()).add(new Listener<>(priority, callback));
        LISTENERS.get(eventClass).sort((left, right) -> Integer.compare(((Listener<?>) right).getPriority(), ((Listener<?>) left).getPriority()));
    }

    @SuppressWarnings("unchecked")
    public static <T extends Event> void post(T event) {
        List<Listener<?>> listeners = LISTENERS.get(event.getClass());
        if (listeners != null) {
            for (Listener<?> listener : listeners) {
                ((Listener<T>) listener).callback.accept(event);
                if (event.isCancelled()) {
                    break;
                }
            }
        }
    }

    public static void clear() {
        LISTENERS.clear();
    }

    private static class Listener<T extends Event> {
        private final int priority;
        private final Consumer<T> callback;

        public Listener(int priority, Consumer<T> callback) {
            this.priority = priority;
            this.callback = callback;
        }

        public int getPriority() {
            return priority;
        }
    }
}
