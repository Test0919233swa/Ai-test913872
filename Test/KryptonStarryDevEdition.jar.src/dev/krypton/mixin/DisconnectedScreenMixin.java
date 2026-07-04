package dev.krypton.mixin;

import azz;
import fa;
import net.minecraft.class_2561;
import net.minecraft.class_412;
import net.minecraft.class_4185;
import net.minecraft.class_419;
import net.minecraft.class_437;
import net.minecraft.class_442;
import net.minecraft.class_8021;
import net.minecraft.class_8667;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_419.class})
public abstract class DisconnectedScreenMixin extends class_437 {
  @Shadow
  @Final
  private class_8667 field_44552;
  
  @Unique
  private class_4185 reconnectBtn;
  
  @Unique
  private double time;
  
  protected DisconnectedScreenMixin(class_2561 paramclass_2561) {
    super(paramclass_2561);
  }
  
  @Inject(method = {"method_25426"}, at = {@At(value = "INVOKE", target = "Lnet/minecraft/class_8667;method_48222()V", shift = At.Shift.BEFORE)})
  private void addButtons(CallbackInfo paramCallbackInfo) {
    azz azz = getAutoReconnect();
    if (azz == null)
      return; 
    this.time = azz.xbd() * 20.0D;
    if (azz.btr() != null && !azz.dyh()) {
      this.reconnectBtn = (new class_4185.class_7840((class_2561)class_2561.method_43470(getText()), paramclass_4185 -> tryConnecting())).method_46431();
      this.field_44552.method_52736((class_8021)this.reconnectBtn);
    } 
  }
  
  public void method_25393() {
    azz azz = getAutoReconnect();
    if (azz == null || !azz.pbm() || azz.btr() == null)
      return; 
    if (this.time <= 0.0D) {
      tryConnecting();
    } else {
      this.time--;
      if (this.reconnectBtn != null)
        this.reconnectBtn.method_25355((class_2561)class_2561.method_43470(getText())); 
    } 
  }
  
  @Unique
  private azz getAutoReconnect() {
    return ((fa)fa.euq == null || ((fa)fa.euq).xp() == null) ? null : (azz)((fa)fa.euq).xp().is(azz.class);
  }
  
  @Unique
  private String getText() {
    azz azz = getAutoReconnect();
    String str = "Reconnect";
    if (azz != null && azz.pbm())
      str = str + " " + str; 
    return str;
  }
  
  @Unique
  private void tryConnecting() {
    azz azz = getAutoReconnect();
    if (azz == null || azz.btr() == null)
      return; 
    class_412.method_36877((class_437)new class_442(), this.field_22787, azz.btr(), azz.mwv(), false, null);
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\dev\krypton\mixin\DisconnectedScreenMixin.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */