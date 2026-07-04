package dev.zaladrion.service;

import dev.zaladrion.Zaladrion;
import dev.zaladrion.networking.LocalIpcServer;

public final class LocalProtocolService implements ModService {
    private final LocalIpcServer server;

    public LocalProtocolService(int port) {
        this.server = new LocalIpcServer(port);
    }

    @Override
    public String getName() {
        return "local_protocol";
    }

    @Override
    public void initialize() {
        server.start();
    }

    @Override
    public void shutdown() {
        server.stop();
    }

    public LocalIpcServer getServer() {
        return server;
    }
}
