package dev.krypton.mixin;

import bll;
import com.mojang.authlib.GameProfile;
import mdl;
import net.minecraft.class_310;
import net.minecraft.class_638;
import net.minecraft.class_742;
import net.minecraft.class_746;
import odo;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ql;

@Mixin({class_746.class})
public class ClientPlayerEntityMixin extends class_742 {
  @Shadow
  @Final
  protected class_310 field_3937;
  
  public ClientPlayerEntityMixin(class_638 paramclass_638, GameProfile paramGameProfile) {
    super(paramclass_638, paramGameProfile);
  }
  
  @Inject(method = {"method_3136"}, at = {@At("HEAD")})
  private void onSendMovementPackets(CallbackInfo paramCallbackInfo) {
    mdl.ae((bll)new odo());
  }
  
  @Inject(method = {"method_5773"}, at = {@At("HEAD")})
  private void onPlayerTick(CallbackInfo paramCallbackInfo) {
    mdl.ae((bll)new ql());
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\dev\krypton\mixin\ClientPlayerEntityMixin.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */