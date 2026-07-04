package dev.krypton.mixin;

import net.minecraft.class_304;
import net.minecraft.class_3675;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_304.class})
public interface KeyBindingAccessor {
  @Accessor("field_1655")
  class_3675.class_306 getBoundKey();
  
  @Accessor("field_1661")
  int getTimesPressed();
  
  @Accessor("field_1661")
  void setTimesPressed(int paramInt);
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\dev\krypton\mixin\KeyBindingAccessor.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */