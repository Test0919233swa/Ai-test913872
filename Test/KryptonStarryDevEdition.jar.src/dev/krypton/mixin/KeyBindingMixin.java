package dev.krypton.mixin;

import fa;
import net.minecraft.class_1041;
import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_3675;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import qs;

@Mixin({class_304.class})
public abstract class KeyBindingMixin implements qs {
  @Shadow
  private class_3675.class_306 field_1655;
  
  public boolean yrn() {
    class_1041 class_1041 = ((class_310)fa.lr).method_22683();
    int i = this.field_1655.method_1444();
    return class_3675.method_15987(class_1041, i);
  }
  
  public void wlr() {
    method_23481(yrn());
  }
  
  @Shadow
  public abstract void method_23481(boolean paramBoolean);
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\dev\krypton\mixin\KeyBindingMixin.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */