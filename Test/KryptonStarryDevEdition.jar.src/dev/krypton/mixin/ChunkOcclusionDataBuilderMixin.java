package dev.krypton.mixin;

import bll;
import mdl;
import net.minecraft.class_2338;
import net.minecraft.class_852;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import yp;

@Mixin({class_852.class})
public abstract class ChunkOcclusionDataBuilderMixin {
  @Inject(method = {"method_3682"}, at = {@At("HEAD")}, cancellable = true)
  private void onMarkClosed(class_2338 paramclass_2338, CallbackInfo paramCallbackInfo) {
    yp yp = new yp();
    mdl.ae((bll)yp);
    if (yp.ay())
      paramCallbackInfo.cancel(); 
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\dev\krypton\mixin\ChunkOcclusionDataBuilderMixin.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */