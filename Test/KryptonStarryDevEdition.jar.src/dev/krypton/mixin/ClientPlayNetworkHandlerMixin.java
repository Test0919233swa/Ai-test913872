package dev.krypton.mixin;

import bll;
import cy;
import de;
import ih;
import mdl;
import net.minecraft.class_1937;
import net.minecraft.class_2604;
import net.minecraft.class_2663;
import net.minecraft.class_2672;
import net.minecraft.class_2678;
import net.minecraft.class_310;
import net.minecraft.class_5900;
import net.minecraft.class_634;
import od;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import rz;

@Mixin({class_634.class})
public abstract class ClientPlayNetworkHandlerMixin {
  @Inject(method = {"method_11128"}, at = {@At("TAIL")})
  private void onChunkData(class_2672 paramclass_2672, CallbackInfo paramCallbackInfo) {
    mdl.ae((bll)new rz(paramclass_2672));
  }
  
  @Inject(method = {"method_11112"}, at = {@At("HEAD")}, cancellable = true)
  private void onEntitySpawn(class_2604 paramclass_2604, CallbackInfo paramCallbackInfo) {
    cy cy = new cy(paramclass_2604);
    mdl.ae((bll)cy);
    if (cy.ay())
      paramCallbackInfo.cancel(); 
  }
  
  @Inject(method = {"method_11099"}, at = {@At("TAIL")})
  private void onTeam(class_5900 paramclass_5900, CallbackInfo paramCallbackInfo) {
    mdl.ae((bll)new de(paramclass_5900));
  }
  
  @Inject(method = {"method_11120"}, at = {@At("HEAD")})
  private void onJoin(class_2678 paramclass_2678, CallbackInfo paramCallbackInfo) {
    mdl.ae((bll)new ih());
  }
  
  @Inject(method = {"method_11148"}, at = {@At("HEAD")})
  private void onEntityStatus(class_2663 paramclass_2663, CallbackInfo paramCallbackInfo) {
    class_310 class_310 = class_310.method_1551();
    if (class_310.field_1724 == null || class_310.field_1687 == null)
      return; 
    if (paramclass_2663.method_11469((class_1937)class_310.field_1687) == class_310.field_1724 && paramclass_2663.method_11470() == 35)
      mdl.ae((bll)new od()); 
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\dev\krypton\mixin\ClientPlayNetworkHandlerMixin.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */