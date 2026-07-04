package dev.krypton.mixin;

import bll;
import dn;
import egh;
import fa;
import mdl;
import nc;
import net.minecraft.class_1041;
import net.minecraft.class_11909;
import net.minecraft.class_11910;
import net.minecraft.class_310;
import net.minecraft.class_312;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import vgo;
import vy;

@Mixin({class_312.class})
public abstract class MouseMixin {
  @Shadow
  @Final
  private class_310 field_1779;
  
  @Shadow
  public abstract double method_68879(class_1041 paramclass_1041);
  
  @Shadow
  public abstract double method_68883(class_1041 paramclass_1041);
  
  @Inject(method = {"method_1601"}, at = {@At("HEAD")}, cancellable = true)
  private void onMouseButton(long paramLong, class_11910 paramclass_11910, int paramInt, CallbackInfo paramCallbackInfo) {
    if (paramclass_11910.comp_4801() == -1)
      return; 
    class_11909 class_11909 = new class_11909(method_68879(this.field_1779.method_22683()), method_68883(this.field_1779.method_22683()), paramclass_11910);
    vgo vgo = new vgo(class_11909, paramLong, paramInt);
    mdl.ae((bll)vgo);
    if (vgo.ay())
      paramCallbackInfo.cancel(); 
  }
  
  @Inject(method = {"method_1598"}, at = {@At("HEAD")}, cancellable = true)
  private void onMouseScroll(long paramLong, double paramDouble1, double paramDouble2, CallbackInfo paramCallbackInfo) {
    dn dn = new dn(paramDouble2);
    mdl.ae((bll)dn);
    if (dn.ay())
      paramCallbackInfo.cancel(); 
  }
  
  @Redirect(method = {"method_1606"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/class_746;method_5872(DD)V"))
  private void updateMouseChangeLookDirection(class_746 paramclass_746, double paramDouble1, double paramDouble2) {
    egh egh = (egh)((nc)((fa)fa.euq).bs).is(egh.class);
    if (egh != null && egh.pbm()) {
      if (egh.jw.zke((Enum)vy.gn)) {
        egh.bmd += (float)(paramDouble1 / 10.0D / egh.iaa.apn());
        egh.beu += (float)(paramDouble2 / 10.0D / egh.iaa.apn());
        if (Math.abs(egh.beu) > 90.0F)
          egh.beu = (egh.beu > 0.0F) ? 90.0F : -90.0F; 
      } else {
        paramclass_746.method_5872(paramDouble1, paramDouble2);
      } 
    } else {
      paramclass_746.method_5872(paramDouble1, paramDouble2);
    } 
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\dev\krypton\mixin\MouseMixin.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */