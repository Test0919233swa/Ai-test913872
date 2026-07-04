package dev.krypton.mixin;

import ax;
import fa;
import net.minecraft.class_10055;
import net.minecraft.class_1007;
import net.minecraft.class_11890;
import net.minecraft.class_11901;
import net.minecraft.class_310;
import net.minecraft.class_8685;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import zk;

@Mixin({class_1007.class})
public abstract class PlayerEntityRendererMixin<T extends class_11890 & class_11901> {
  @Inject(method = {"method_62604(Lnet/minecraft/class_11890;Lnet/minecraft/class_10055;F)V"}, at = {@At("TAIL")})
  private void onUpdateRenderState(T paramT, class_10055 paramclass_10055, float paramFloat, CallbackInfo paramCallbackInfo) {
    class_310 class_310 = class_310.method_1551();
    if (class_310.field_1724 == null)
      return; 
    boolean bool = (paramT.method_5628() == class_310.field_1724.method_5628()) ? true : false;
    if (!bool) {
      zk zk = (zk)((fa)fa.euq).xp().is(zk.class);
      if (zk != null && zk.pbm() && zk.uhj()) {
        paramclass_10055.field_53525 = null;
        paramclass_10055.field_53337 = null;
      } 
      ax ax = (ax)((fa)fa.euq).xp().is(ax.class);
      if (ax != null && ax.pbm() && ax.rw()) {
        class_8685 class_8685 = ax.ty();
        if (class_8685 != null)
          paramclass_10055.field_53520 = class_8685; 
      } 
    } else {
      ax ax = (ax)((fa)fa.euq).xp().is(ax.class);
      if (ax != null && ax.pbm() && ax.ml()) {
        class_8685 class_8685 = ax.ty();
        if (class_8685 != null)
          paramclass_10055.field_53520 = class_8685; 
      } 
    } 
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\dev\krypton\mixin\PlayerEntityRendererMixin.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */