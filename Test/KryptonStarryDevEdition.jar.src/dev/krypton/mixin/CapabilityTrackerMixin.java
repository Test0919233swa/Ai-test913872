package dev.krypton.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import tw;

@Mixin(targets = {"com/mojang/blaze3d/opengl/GlStateManager$class_1018"})
public abstract class CapabilityTrackerMixin implements tw {
  @Shadow
  private boolean field_5051;
  
  @Shadow
  public abstract void method_4470(boolean paramBoolean);
  
  public boolean ei() {
    return this.field_5051;
  }
  
  public void gx(boolean paramBoolean) {
    method_4470(paramBoolean);
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\dev\krypton\mixin\CapabilityTrackerMixin.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */