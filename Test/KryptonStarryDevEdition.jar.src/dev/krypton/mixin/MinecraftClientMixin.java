package dev.krypton.mixin;

import bll;
import fa;
import fqr;
import ho;
import isu;
import may;
import mdl;
import mk;
import nc;
import net.minecraft.class_1041;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_239;
import net.minecraft.class_310;
import net.minecraft.class_3966;
import net.minecraft.class_437;
import net.minecraft.class_638;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import pju;
import qb;
import su;
import xr;

@Mixin({class_310.class})
public class MinecraftClientMixin {
  @Shadow
  @Nullable
  public class_638 field_1687;
  
  @Shadow
  @Final
  private class_1041 field_1704;
  
  @Shadow
  private int field_1752;
  
  @Inject(method = {"method_1574"}, at = {@At("HEAD")})
  private void onTick(CallbackInfo paramCallbackInfo) {
    xr xr = new xr();
    mdl.ae((bll)xr);
    if (this.field_1687 != null) {
      mk mk = new mk();
      mdl.ae((bll)mk);
    } 
  }
  
  @Inject(method = {"method_15993"}, at = {@At("HEAD")})
  private void onResolutionChanged(CallbackInfo paramCallbackInfo) {
    mdl.ae((bll)new qb(this.field_1704));
  }
  
  @Inject(method = {"method_1583"}, at = {@At("RETURN")}, cancellable = true)
  private void onItemUseReturn(CallbackInfo paramCallbackInfo) {
    fqr fqr = new fqr(this.field_1752);
    mdl.ae((bll)fqr);
    if (fqr.ay())
      paramCallbackInfo.cancel(); 
    this.field_1752 = fqr.yrb;
  }
  
  @Inject(method = {"method_1583"}, at = {@At("HEAD")}, cancellable = true)
  private void onItemUseHead(CallbackInfo paramCallbackInfo) {
    pju pju = new pju(this.field_1752);
    mdl.ae((bll)pju);
    if (pju.ay())
      paramCallbackInfo.cancel(); 
    this.field_1752 = pju.yrb;
  }
  
  @Inject(method = {"method_1536"}, at = {@At("HEAD")}, cancellable = true)
  private void onAttack(CallbackInfoReturnable<Boolean> paramCallbackInfoReturnable) {
    class_3966 class_3966;
    class_1657 class_1657;
    may may = new may();
    mdl.ae((bll)may);
    if (may.ay()) {
      paramCallbackInfoReturnable.cancel();
      paramCallbackInfoReturnable.setReturnValue(Boolean.valueOf(false));
      return;
    } 
    ho ho = (ho)((nc)((fa)fa.euq).bs).is(ho.class);
    if (!ho.kd.ax())
      return; 
    if (((class_310)fa.lr).field_1724 == null)
      return; 
    if (((class_310)fa.lr).field_1755 != null)
      return; 
    class_239 class_239 = ((class_310)fa.lr).field_1765;
    if (class_239 instanceof class_3966) {
      class_3966 = (class_3966)class_239;
    } else {
      return;
    } 
    class_1297 class_1297 = class_3966.method_17782();
    if (class_1297 instanceof class_1657) {
      class_1657 = (class_1657)class_1297;
    } else {
      return;
    } 
    if (ho.vo(class_1657))
      may.li(); 
  }
  
  @Inject(method = {"method_1590"}, at = {@At("HEAD")}, cancellable = true)
  private void onBlockBreaking(boolean paramBoolean, CallbackInfo paramCallbackInfo) {
    su su = new su();
    mdl.ae((bll)su);
    if (su.ay())
      paramCallbackInfo.cancel(); 
  }
  
  @Inject(method = {"method_1507"}, at = {@At("HEAD")}, cancellable = true)
  private void onSetScreen(class_437 paramclass_437, CallbackInfo paramCallbackInfo) {
    isu isu = new isu(paramclass_437);
    mdl.ae((bll)isu);
    if (isu.ay())
      paramCallbackInfo.cancel(); 
  }
  
  @Inject(method = {"<init>"}, at = {@At("TAIL")})
  private void onInit(CallbackInfo paramCallbackInfo) {
    ((fa)fa.euq).ouo();
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\dev\krypton\mixin\MinecraftClientMixin.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */