package dev.krypton.mixin;

import bll;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.systems.RenderSystem;
import fa;
import gpz;
import lk;
import mdl;
import mh;
import net.minecraft.class_11228;
import net.minecraft.class_11246;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_4184;
import net.minecraft.class_437;
import net.minecraft.class_4587;
import net.minecraft.class_757;
import net.minecraft.class_758;
import net.minecraft.class_9779;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;
import s;
import wy;

@Mixin({class_757.class})
public abstract class GameRendererMixin {
  @Shadow
  @Final
  class_11246 field_59966;
  
  @Shadow
  @Final
  private class_4184 field_18765;
  
  @Shadow
  @Final
  private class_310 field_4015;
  
  @Shadow
  @Final
  private class_11228 field_59965;
  
  @Shadow
  @Final
  private class_758 field_60793;
  
  @Unique
  private gpz renderer;
  
  @Shadow
  protected abstract void method_3186(class_4587 paramclass_4587, float paramFloat);
  
  @Shadow
  protected abstract void method_3198(class_4587 paramclass_4587, float paramFloat);
  
  @Inject(method = {"method_3188"}, at = {@At(value = "INVOKE_STRING", target = "Lnet/minecraft/class_3695;method_15405(Ljava/lang/String;)V", args = {"ldc=hand"})}, locals = LocalCapture.CAPTURE_FAILEXCEPTION)
  private void onRenderWorld(class_9779 paramclass_9779, CallbackInfo paramCallbackInfo, @Local(ordinal = 0) Matrix4f paramMatrix4f1, @Local(ordinal = 1) Matrix4f paramMatrix4f2, @Local(ordinal = 0) float paramFloat, @Local class_4587 paramclass_4587) {
    if ((class_310)fa.lr == null || ((class_310)fa.lr).field_1687 == null || ((class_310)fa.lr).field_1724 == null)
      return; 
    if (this.renderer == null)
      this.renderer = new gpz(s.jzm, s.jjm); 
    RenderSystem.getModelViewStack().pushMatrix().mul((Matrix4fc)paramMatrix4f2);
    ((class_4587)fa.wwv).method_22903();
    method_3198((class_4587)fa.wwv, this.field_18765.method_55437());
    if (((Boolean)((class_310)fa.lr).field_1690.method_42448().method_41753()).booleanValue())
      method_3186((class_4587)fa.wwv, this.field_18765.method_55437()); 
    Matrix4f matrix4f = (new Matrix4f((Matrix4fc)((class_4587)fa.wwv).method_23760().method_23761())).invert();
    RenderSystem.getModelViewStack().mul((Matrix4fc)matrix4f);
    ((class_4587)fa.wwv).method_22909();
    gpz.kfv(paramMatrix4f1, (new Matrix4f((Matrix4fc)paramMatrix4f2)).mul((Matrix4fc)matrix4f));
    this.renderer.htr();
    mdl.ae((bll)new wy(paramclass_4587, this.renderer, paramFloat, (this.field_18765.method_71156()).field_1352, (this.field_18765.method_71156()).field_1351, (this.field_18765.method_71156()).field_1350));
    this.renderer.otr(paramclass_4587);
    RenderSystem.getModelViewStack().popMatrix();
  }
  
  @Inject(method = {"method_3202"}, at = {@At("HEAD")}, cancellable = true)
  private void onShouldRenderBlockOutline(CallbackInfoReturnable<Boolean> paramCallbackInfoReturnable) {
    if (((mh)((fa)fa.euq).xp().is(mh.class)).pbm())
      paramCallbackInfoReturnable.setReturnValue(Boolean.valueOf(false)); 
  }
  
  @Inject(method = {"method_3192"}, at = {@At(value = "INVOKE", target = "Lnet/minecraft/class_11228;method_70890(Lcom/mojang/blaze3d/buffers/GpuBufferSlice;)V", shift = At.Shift.AFTER)})
  private void onRenderGui(class_9779 paramclass_9779, boolean paramBoolean, CallbackInfo paramCallbackInfo) {
    class_437 class_437 = this.field_4015.field_1755;
    if (class_437 instanceof lk) {
      lk lk = (lk)class_437;
      this.field_59966.method_70926();
      int i = (int)this.field_4015.field_1729.method_68879(this.field_4015.method_22683());
      int j = (int)this.field_4015.field_1729.method_68883(this.field_4015.method_22683());
      class_332 class_332 = new class_332(this.field_4015, this.field_59966, i, j);
      lk.qpp(class_332, i, j, paramclass_9779.method_60636());
      RenderSystem.getDevice().createCommandEncoder().clearDepthTexture(this.field_4015.method_1522().method_30278(), 1.0D);
      this.field_59965.method_70890(this.field_60793.method_71109(class_758.class_4596.field_60101));
      this.field_59965.method_70879();
    } 
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\dev\krypton\mixin\GameRendererMixin.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */