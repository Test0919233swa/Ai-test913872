package dev.zaladrion.mixin;

import net.minecraft.client.Mouse;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Mouse.class)
public class MouseMixin {
    @Inject(method = "<init>", at = @At("RETURN"))
    private void zaladrion$init(CallbackInfo ci) {
        // Compatibility-safe placeholder mixin. The previous mouse hooks were not
        // stable across Minecraft 1.21.11 and caused the mixin application to fail.
    }
}
