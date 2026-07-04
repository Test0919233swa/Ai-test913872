package dev.krypton.mixin;

import bll;
import da;
import mdl;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_636;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_636.class})
public class ClientPlayerInteractionManagerMixin {
  @Inject(method = {"method_2910"}, at = {@At("HEAD")})
  private void onAttackBlock(class_2338 paramclass_2338, class_2350 paramclass_2350, CallbackInfoReturnable<Boolean> paramCallbackInfoReturnable) {
    mdl.ae((bll)new da(paramclass_2338, paramclass_2350));
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\dev\krypton\mixin\ClientPlayerInteractionManagerMixin.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */