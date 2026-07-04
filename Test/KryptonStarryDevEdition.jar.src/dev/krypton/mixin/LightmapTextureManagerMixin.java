package dev.krypton.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTexture;
import egg;
import fa;
import nc;
import net.minecraft.class_3695;
import net.minecraft.class_765;
import net.minecraft.class_9848;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_765.class})
public abstract class LightmapTextureManagerMixin {
  @Shadow
  @Final
  private GpuTexture field_57927;
  
  @Inject(method = {"method_3313"}, at = {@At(value = "INVOKE", target = "Lnet/minecraft/class_3695;method_15396(Ljava/lang/String;)V", shift = At.Shift.AFTER)}, cancellable = true)
  private void update$skip(float paramFloat, CallbackInfo paramCallbackInfo, @Local class_3695 paramclass_3695) {
    if (((egg)((nc)((fa)fa.euq).bs).is(egg.class)).pbm()) {
      RenderSystem.getDevice().createCommandEncoder().clearColorTexture(this.field_57927, class_9848.method_61324(255, 255, 255, 255));
      paramclass_3695.method_15407();
      paramCallbackInfo.cancel();
    } 
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\dev\krypton\mixin\LightmapTextureManagerMixin.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */