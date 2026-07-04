package dev.krypton.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import egh;
import fa;
import mh;
import nc;
import net.minecraft.class_1297;
import net.minecraft.class_1937;
import net.minecraft.class_4184;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin({class_4184.class})
public class CameraMixin {
  @Shadow
  private boolean field_18719;
  
  @Unique
  private float tickDelta;
  
  @Inject(method = {"method_19321"}, at = {@At("HEAD")})
  private void onUpdateHead(class_1937 paramclass_1937, class_1297 paramclass_1297, boolean paramBoolean1, boolean paramBoolean2, float paramFloat, CallbackInfo paramCallbackInfo) {
    this.tickDelta = paramFloat;
  }
  
  @ModifyArgs(method = {"method_19321"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/class_4184;method_19327(DDD)V"))
  private void update(Args paramArgs) {
    mh mh = (mh)((nc)((fa)fa.euq).bs).is(mh.class);
    if (mh.pbm()) {
      paramArgs.set(0, Double.valueOf(mh.lh(this.tickDelta)));
      paramArgs.set(1, Double.valueOf(mh.tx(this.tickDelta)));
      paramArgs.set(2, Double.valueOf(mh.osc(this.tickDelta)));
    } 
  }
  
  @ModifyArgs(method = {"method_19321"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/class_4184;method_19325(FF)V"))
  private void onUpdateSetRotationArgs(Args paramArgs) {
    mh mh = (mh)((nc)((fa)fa.euq).bs).is(mh.class);
    egh egh = (egh)((nc)((fa)fa.euq).bs).is(egh.class);
    if (egh.pbm()) {
      paramArgs.set(0, Float.valueOf(egh.bmd));
      paramArgs.set(1, Float.valueOf(egh.beu));
    } 
    if (mh.pbm()) {
      paramArgs.set(0, Float.valueOf((float)mh.ykl(this.tickDelta)));
      paramArgs.set(1, Float.valueOf((float)mh.fue(this.tickDelta)));
    } 
  }
  
  @ModifyArgs(method = {"method_19321"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/class_4184;method_19327(DDD)V"))
  private void onUpdateSetPosArgs(Args paramArgs, @Local(argsOnly = true) float paramFloat) {
    mh mh = (mh)((nc)((fa)fa.euq).bs).is(mh.class);
    if (mh.pbm()) {
      paramArgs.set(0, Double.valueOf(mh.lh(paramFloat)));
      paramArgs.set(1, Double.valueOf(mh.tx(paramFloat)));
      paramArgs.set(2, Double.valueOf(mh.osc(paramFloat)));
    } 
  }
  
  @Inject(method = {"method_19321"}, at = {@At("TAIL")})
  private void onUpdateTail(class_1937 paramclass_1937, class_1297 paramclass_1297, boolean paramBoolean1, boolean paramBoolean2, float paramFloat, CallbackInfo paramCallbackInfo) {
    mh mh = (mh)((nc)((fa)fa.euq).bs).is(mh.class);
    if (mh.pbm())
      this.field_18719 = true; 
  }
  
  @Inject(method = {"method_19318"}, at = {@At("HEAD")}, cancellable = true)
  private void onClipToSpaceHead(float paramFloat, CallbackInfoReturnable<Float> paramCallbackInfoReturnable) {
    mh mh = (mh)((nc)((fa)fa.euq).bs).is(mh.class);
    if (mh.pbm()) {
      paramCallbackInfoReturnable.setReturnValue(Float.valueOf(0.0F));
      return;
    } 
    egh egh = (egh)((nc)((fa)fa.euq).bs).is(egh.class);
    if (egh.pbm() && egh.eo.ax())
      paramCallbackInfoReturnable.setReturnValue(Float.valueOf(paramFloat)); 
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\dev\krypton\mixin\CameraMixin.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */