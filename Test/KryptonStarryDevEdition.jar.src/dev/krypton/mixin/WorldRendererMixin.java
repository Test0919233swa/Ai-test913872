package dev.krypton.mixin;

import fa;
import mh;
import nc;
import net.minecraft.class_761;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin({class_761.class})
public abstract class WorldRendererMixin {
  @ModifyArg(method = {"method_22710"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/class_761;method_74752(Lnet/minecraft/class_4184;Lnet/minecraft/class_4604;Z)V"), index = 2)
  private boolean renderSetupTerrainModifyArg(boolean paramBoolean) {
    return (((mh)((nc)((fa)fa.euq).bs).is(mh.class)).pbm() || paramBoolean);
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\dev\krypton\mixin\WorldRendererMixin.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */