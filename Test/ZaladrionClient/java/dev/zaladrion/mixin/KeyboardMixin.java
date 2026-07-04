package dev.zaladrion.mixin;

import net.minecraft.client.Keyboard;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Keyboard.class)
public class KeyboardMixin {
    @Inject(method = "<init>", at = @At("RETURN"))
    private void zaladrion$init(CallbackInfo ci) {
        // Compatibility-safe placeholder mixin. The previous keyboard hook is not
        // stable across Minecraft 1.21.11 and caused mixin application to fail.
    }
}
