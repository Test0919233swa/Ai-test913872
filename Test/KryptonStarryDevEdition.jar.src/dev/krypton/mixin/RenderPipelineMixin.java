package dev.krypton.mixin;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import jm;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin({RenderPipeline.class})
public abstract class RenderPipelineMixin implements jm {
  @Unique
  private boolean lineSmooth;
  
  public void obu(boolean paramBoolean) {
    this.lineSmooth = paramBoolean;
  }
  
  public boolean up() {
    return this.lineSmooth;
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\dev\krypton\mixin\RenderPipelineMixin.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */