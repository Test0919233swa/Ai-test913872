package dev.krypton.mixin;

import ax;
import fa;
import net.minecraft.class_2960;
import net.minecraft.class_759;
import net.minecraft.class_8685;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin({class_759.class})
public class HeldItemRendererMixin {
  @ModifyVariable(method = {"method_3216"}, at = @At("STORE"), ordinal = 0)
  private class_2960 modifyArmTexture(class_2960 paramclass_2960) {
    return getOverrideSkinTexture(paramclass_2960);
  }
  
  @ModifyVariable(method = {"method_3219"}, at = @At("STORE"), ordinal = 0)
  private class_2960 modifyArmHoldingItemTexture(class_2960 paramclass_2960) {
    return getOverrideSkinTexture(paramclass_2960);
  }
  
  private class_2960 getOverrideSkinTexture(class_2960 paramclass_2960) {
    ax ax = (ax)((fa)fa.euq).xp().is(ax.class);
    if (ax != null && ax.pbm() && ax.ml()) {
      class_8685 class_8685 = ax.ty();
      if (class_8685 != null)
        return class_8685.comp_1626().comp_3627(); 
    } 
    return paramclass_2960;
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\dev\krypton\mixin\HeldItemRendererMixin.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */