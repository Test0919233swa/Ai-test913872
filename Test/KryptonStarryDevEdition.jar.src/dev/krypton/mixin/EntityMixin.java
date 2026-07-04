package dev.krypton.mixin;

import bll;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import fa;
import kx;
import mdl;
import mh;
import nc;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_238;
import net.minecraft.class_310;
import net.minecraft.class_4048;
import net.minecraft.class_4050;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import sn;
import vi;

@Mixin({class_1297.class})
public abstract class EntityMixin {
  @Shadow
  private class_4048 field_18065;
  
  @Inject(method = {"method_5871"}, at = {@At("HEAD")}, cancellable = true)
  private void getTargetingMargin(CallbackInfoReturnable<Float> paramCallbackInfoReturnable) {
    mdl.ae((bll)new vi((class_1297)this, paramCallbackInfoReturnable));
  }
  
  @Inject(method = {"method_18376"}, at = {@At("HEAD")}, cancellable = true)
  private void onGetPose(CallbackInfoReturnable<class_4050> paramCallbackInfoReturnable) {
    mdl.ae((bll)new kx((class_1297)this, paramCallbackInfoReturnable));
  }
  
  @Inject(method = {"method_5872"}, at = {@At("HEAD")}, cancellable = true)
  private void updateChangeLookDirection(double paramDouble1, double paramDouble2, CallbackInfo paramCallbackInfo) {
    if (this != ((class_310)fa.lr).field_1724)
      return; 
    mh mh = (mh)((nc)((fa)fa.euq).bs).is(mh.class);
    if (mh.pbm()) {
      mh.bi(paramDouble1 * 0.15D, paramDouble2 * 0.15D);
      paramCallbackInfo.cancel();
    } 
  }
  
  @Inject(method = {"method_33332"}, at = {@At("HEAD")}, cancellable = true)
  private void calculateBoundingBox(CallbackInfoReturnable<class_238> paramCallbackInfoReturnable) {
    EntityMixin entityMixin = this;
    if (entityMixin instanceof class_1309) {
      class_1309 class_1309 = (class_1309)entityMixin;
      if (class_1309 instanceof class_1657) {
        class_1657 class_1657 = (class_1657)class_1309;
        if (class_1657.method_7340())
          return; 
      } 
      sn sn = (sn)((nc)((fa)fa.euq).bs).is(sn.class);
      if (!sn.pbm())
        return; 
      paramCallbackInfoReturnable.setReturnValue(this.field_18065.method_30231(class_1309.field_6014, class_1309.field_6036, class_1309.field_5969));
    } 
  }
  
  @ModifyReturnValue(method = {"method_18376"}, at = {@At("RETURN")})
  private class_4050 modifyGetPose(class_4050 paramclass_4050) {
    return (this != ((class_310)fa.lr).field_1724) ? paramclass_4050 : ((paramclass_4050 == class_4050.field_18081 && !((class_310)fa.lr).field_1724.method_5715()) ? class_4050.field_18076 : paramclass_4050);
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\dev\krypton\mixin\EntityMixin.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */