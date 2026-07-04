package dev.zaladrion.command;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CommandManagerTest {
    @Test
    void unknownCommandsAreRejected() {
        assertFalse(CommandManager.handleCommand(".unknown-command"));
    }

    @Test
    void helpCommandIsAccepted() {
        assertTrue(CommandManager.handleCommand(".help"));
    }
}
