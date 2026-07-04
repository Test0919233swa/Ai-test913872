package dev.krypton.mixin;

import ca;
import com.mojang.blaze3d.systems.RenderSystem;
import mef;
import mq;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ux;

@Mixin({RenderSystem.class})
public abstract class RenderSystemMixin {
  @Inject(method = {"flipFrame"}, at = {@At("TAIL")})
  private static void krypton$flipFrame(CallbackInfo paramCallbackInfo) {
    mef.axww();
    mq.tw();
    ca.kz();
    ux.ny();
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\dev\krypton\mixin\RenderSystemMixin.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */