package dev.krypton.mixin;

import net.minecraft.class_6799;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_6799.class})
public interface RarityFilterPlacementModifierAccessor {
  @Accessor("field_35753")
  int getChance();
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\dev\krypton\mixin\RarityFilterPlacementModifierAccessor.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */