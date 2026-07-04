package dev.krypton.mixin;

import net.minecraft.class_3558;
import net.minecraft.class_3560;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_3558.class})
public interface ChunkLightProviderAccessor {
  @Accessor("field_15793")
  class_3560 getLightStorage();
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\dev\krypton\mixin\ChunkLightProviderAccessor.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */