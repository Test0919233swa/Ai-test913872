package dev.zaladrion.service;

public interface ModService {
    String getName();

    default void initialize() {
    }

    default void shutdown() {
    }
}
