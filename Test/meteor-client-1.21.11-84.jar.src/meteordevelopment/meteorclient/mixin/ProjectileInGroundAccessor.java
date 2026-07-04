package meteordevelopment.meteorclient.mixin;

import net.minecraft.class_1665;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin({class_1665.class})
public interface ProjectileInGroundAccessor {
  @Invoker("method_65059")
  boolean meteor$invokeIsInGround();
}


/* Location:              C:\Users\neonr\Downloads\meteor-client-1.21.11-84.jar!\meteordevelopment\meteorclient\mixin\ProjectileInGroundAccessor.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */