package dev.krypton.mixin;

import bll;
import ek;
import mdl;
import net.minecraft.class_11908;
import net.minecraft.class_309;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_309.class})
public class KeyboardMixin {
  @Inject(method = {"method_1466"}, at = {@At("HEAD")}, cancellable = true)
  private void onPress(long paramLong, int paramInt, class_11908 paramclass_11908, CallbackInfo paramCallbackInfo) {
    if (paramclass_11908.comp_4795() == -1)
      return; 
    ek ek = new ek(paramclass_11908, paramLong, paramInt);
    mdl.ae((bll)ek);
    if (ek.ay())
      paramCallbackInfo.cancel(); 
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\dev\krypton\mixin\KeyboardMixin.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */