package dev.krypton.mixin;

import bll;
import fa;
import mdl;
import net.minecraft.class_310;
import net.minecraft.class_329;
import net.minecraft.class_332;
import net.minecraft.class_9779;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import tf;
import vap;
import xh;

@Mixin({class_329.class})
public class InGameHudMixin {
  @Inject(method = {"method_1753"}, at = {@At("HEAD")})
  private void onRenderHud(class_332 paramclass_332, class_9779 paramclass_9779, CallbackInfo paramCallbackInfo) {
    xh xh = new xh(paramclass_332, paramclass_9779.method_60637(true));
    mdl.ae((bll)xh);
    tf.ao(paramclass_332);
  }
  
  @Inject(method = {"method_1765"}, at = {@At("HEAD")}, cancellable = true)
  private void onRenderStatusEffects(class_332 paramclass_332, class_9779 paramclass_9779, CallbackInfo paramCallbackInfo) {
    vap vap = (vap)((fa)fa.euq).xp().is(vap.class);
    if (vap != null && vap.pbm())
      paramCallbackInfo.cancel(); 
  }
  
  @Inject(method = {"method_1736"}, at = {@At("HEAD")}, cancellable = true)
  private void onRenderCrosshair(class_332 paramclass_332, class_9779 paramclass_9779, CallbackInfo paramCallbackInfo) {
    if (((class_310)fa.lr).field_1755 instanceof sv)
      paramCallbackInfo.cancel(); 
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\dev\krypton\mixin\InGameHudMixin.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */