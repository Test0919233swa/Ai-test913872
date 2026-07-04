package dev.krypton.mixin;

import net.minecraft.class_1917;
import net.minecraft.class_1952;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_1917.class})
public interface MobSpawnerLogicAccessor {
  @Accessor("field_9155")
  class_1952 getSpawnEntry();
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\dev\krypton\mixin\MobSpawnerLogicAccessor.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */