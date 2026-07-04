package dev.krypton.mixin;

import net.minecraft.class_6122;
import net.minecraft.class_6795;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_6795.class})
public interface HeightRangePlacementModifierAccessor {
  @Accessor("field_35726")
  class_6122 getHeight();
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\dev\krypton\mixin\HeightRangePlacementModifierAccessor.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */