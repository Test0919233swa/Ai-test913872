package dev.zaladrion.mixin;

import net.minecraft.client.MinecraftClient;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MinecraftClient.class)
public class ZaladrionBootstrapMixin {
    @Inject(method = "run", at = @At("HEAD"))
    private void zaladrion$bootstrap(CallbackInfo ci) {
        // Compatibility-safe bootstrap hook. Keeps the mixin config valid without
        // targeting unstable client methods that can break on newer Minecraft versions.
    }
}
