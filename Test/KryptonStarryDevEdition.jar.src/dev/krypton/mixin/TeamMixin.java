package dev.krypton.mixin;

import fa;
import nc;
import net.minecraft.class_2561;
import net.minecraft.class_268;
import net.minecraft.class_270;
import net.minecraft.class_5250;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import xax;

@Mixin({class_268.class})
public class TeamMixin {
  @Inject(method = {"method_1142(Lnet/minecraft/class_270;Lnet/minecraft/class_2561;)Lnet/minecraft/class_5250;"}, at = {@At("RETURN")}, cancellable = true)
  private static void onDecorateName(class_270 paramclass_270, class_2561 paramclass_2561, CallbackInfoReturnable<class_5250> paramCallbackInfoReturnable) {
    xax xax = (xax)((nc)((fa)fa.euq).bs).is(xax.class);
    if (xax != null && xax.pbm()) {
      class_5250 class_5250 = (class_5250)paramCallbackInfoReturnable.getReturnValue();
      class_2561 class_25611 = xax.ln((class_2561)class_5250);
      if (class_25611 != class_5250)
        paramCallbackInfoReturnable.setReturnValue(class_25611); 
    } 
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\dev\krypton\mixin\TeamMixin.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */