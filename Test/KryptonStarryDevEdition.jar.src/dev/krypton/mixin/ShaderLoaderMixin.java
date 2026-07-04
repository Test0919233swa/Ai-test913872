package dev.krypton.mixin;

import net.minecraft.class_10151;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import s;

@Mixin({class_10151.class})
public abstract class ShaderLoaderMixin {
  @Inject(method = {"method_62945(Lnet/minecraft/class_10151$class_10153;Lnet/minecraft/class_3300;Lnet/minecraft/class_3695;)V"}, at = {@At("TAIL")})
  private void krypton$reloadPipelines(CallbackInfo paramCallbackInfo) {
    s.yq();
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\dev\krypton\mixin\ShaderLoaderMixin.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */