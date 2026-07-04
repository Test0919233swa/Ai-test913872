package dev.zaladrion.service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class ServiceManager {
    private static final List<ModService> SERVICES = new ArrayList<>();

    private ServiceManager() {
    }

    public static void register(ModService service) {
        SERVICES.add(service);
    }

    public static List<ModService> getServices() {
        return Collections.unmodifiableList(SERVICES);
    }

    public static void initializeAll() {
        for (ModService service : SERVICES) {
            service.initialize();
        }
    }

    public static void shutdownAll() {
        for (ModService service : SERVICES) {
            service.shutdown();
        }
    }
}
