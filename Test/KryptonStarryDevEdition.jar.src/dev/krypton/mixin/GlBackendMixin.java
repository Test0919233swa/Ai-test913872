package dev.krypton.mixin;

import com.mojang.blaze3d.systems.RenderPass;
import net.minecraft.class_10865;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import qbc;

@Mixin({class_10865.class})
public abstract class GlBackendMixin implements qbc {
  @Unique
  private int x;
  
  @Unique
  private int y;
  
  @Unique
  private int width;
  
  @Unique
  private int height;
  
  @Unique
  private boolean set;
  
  public void ola(int paramInt1, int paramInt2, int paramInt3, int paramInt4) {
    if (this.set)
      throw new IllegalStateException("Currently there can only be one global scissor pushed"); 
    this.x = paramInt1;
    this.y = paramInt2;
    this.width = paramInt3;
    this.height = paramInt4;
    this.set = true;
  }
  
  public void ni() {
    if (!this.set)
      throw new IllegalStateException("No scissor pushed"); 
    this.set = false;
  }
  
  @Deprecated
  public void lv(RenderPass paramRenderPass) {
    if (this.set)
      paramRenderPass.enableScissor(this.x, this.y, this.width, this.height); 
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\dev\krypton\mixin\GlBackendMixin.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */