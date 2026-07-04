package dev.zaladrion.mixin;

import org.junit.jupiter.api.Test;

import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertFalse;

class MixinConfigCompatibilityTest {
    @Test
    void mixinConfigDoesNotIncludeFragileRenderHooks() throws Exception {
        Path configPath = Path.of("ZaladrionClient", "resources", "zaladrion.mixins.json");
        String config = Files.readString(configPath);

        assertFalse(config.contains("GameRendererMixin"), "Render hook mixin should not be enabled");
        assertFalse(config.contains("LightmapTextureManagerMixin"), "Lightmap hook mixin should not be enabled");
    }
}
