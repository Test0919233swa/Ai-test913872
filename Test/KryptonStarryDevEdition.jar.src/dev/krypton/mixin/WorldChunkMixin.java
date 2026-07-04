package dev.krypton.mixin;

import bll;
import mdl;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_2818;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import sgr;

@Mixin({class_2818.class})
public class WorldChunkMixin {
  @Shadow
  @Final
  class_1937 field_12858;
  
  @Inject(method = {"method_12010"}, at = {@At("TAIL")})
  private void onSetBlockState(class_2338 paramclass_2338, class_2680 paramclass_2680, int paramInt, CallbackInfoReturnable<class_2680> paramCallbackInfoReturnable) {
    if (this.field_12858.method_8608())
      mdl.ae((bll)new sgr(paramclass_2338, (class_2680)paramCallbackInfoReturnable.getReturnValue(), paramclass_2680)); 
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\dev\krypton\mixin\WorldChunkMixin.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */