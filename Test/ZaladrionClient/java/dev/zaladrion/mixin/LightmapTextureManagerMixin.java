package dev.zaladrion.mixin;

import dev.zaladrion.module.ModuleManager;
import dev.zaladrion.module.modules.visual.Fullbright;
import net.minecraft.client.render.LightmapTextureManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LightmapTextureManager.class)
public class LightmapTextureManagerMixin {
    @Inject(method = "getBrightness", at = @At("HEAD"), cancellable = true)
    private static void onGetBrightness(float ambientLight, int lightLevel, CallbackInfoReturnable<Float> cir) {
        Fullbright fullbright = ModuleManager.getModule(Fullbright.class);
        if (fullbright != null && fullbright.isEnabled()) {
            cir.setReturnValue(1.0f);
        }
    }
}
