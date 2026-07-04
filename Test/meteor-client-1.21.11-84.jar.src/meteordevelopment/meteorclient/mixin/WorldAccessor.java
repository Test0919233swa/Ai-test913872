package meteordevelopment.meteorclient.mixin;

import net.minecraft.class_1297;
import net.minecraft.class_1937;
import net.minecraft.class_5577;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin({class_1937.class})
public interface WorldAccessor {
  @Invoker("method_31592")
  class_5577<class_1297> meteor$getEntityLookup();
}


/* Location:              C:\Users\neonr\Downloads\meteor-client-1.21.11-84.jar!\meteordevelopment\meteorclient\mixin\WorldAccessor.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */