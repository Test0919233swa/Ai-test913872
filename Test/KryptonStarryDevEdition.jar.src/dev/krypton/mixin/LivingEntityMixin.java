package dev.krypton.mixin;

import fa;
import iko;
import nc;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_4048;
import net.minecraft.class_4050;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import wfu;

@Mixin({class_1309.class})
public abstract class LivingEntityMixin {
  @Inject(method = {"method_55694"}, at = {@At("HEAD")}, cancellable = true)
  private void getBaseDimensions(class_4050 paramclass_4050, CallbackInfoReturnable<class_4048> paramCallbackInfoReturnable) {
    LivingEntityMixin livingEntityMixin = this;
    if (livingEntityMixin instanceof class_1657) {
      class_1657 class_1657 = (class_1657)livingEntityMixin;
      if (class_1657.method_7340())
        return; 
      iko iko = (iko)((nc)((fa)fa.euq).bs).is(iko.class);
      if (iko.pbm())
        paramCallbackInfoReturnable.setReturnValue(class_4048.method_18384(0.6F, 1.8F).method_55685(1.62F)); 
    } 
  }
  
  @Inject(method = {"method_6028"}, at = {@At("HEAD")}, cancellable = true)
  private void modifySwingDuration(CallbackInfoReturnable<Integer> paramCallbackInfoReturnable) {
    class_1657 class_1657;
    LivingEntityMixin livingEntityMixin = this;
    if (livingEntityMixin instanceof class_1657) {
      class_1657 = (class_1657)livingEntityMixin;
    } else {
      return;
    } 
    if (!class_1657.method_7340())
      return; 
    if ((fa)fa.euq == null || (nc)((fa)fa.euq).bs == null)
      return; 
    wfu wfu = (wfu)((nc)((fa)fa.euq).bs).is(wfu.class);
    if (wfu == null || !wfu.pbm())
      return; 
    paramCallbackInfoReturnable.setReturnValue(Integer.valueOf(wfu.sh()));
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\dev\krypton\mixin\LivingEntityMixin.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */