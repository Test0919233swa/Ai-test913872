package dev.krypton.mixin;

import net.minecraft.class_2794;
import net.minecraft.class_5868;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin({class_5868.class})
public abstract class HeightContextMixin {
  @Redirect(method = {"<init>"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/class_2794;method_33730()I"))
  private int onMinY(class_2794 paramclass_2794) {
    return (paramclass_2794 == null) ? -9999999 : paramclass_2794.method_33730();
  }
  
  @Redirect(method = {"<init>"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/class_2794;method_12104()I"))
  private int onHeight(class_2794 paramclass_2794) {
    return (paramclass_2794 == null) ? 100000000 : paramclass_2794.method_12104();
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\dev\krypton\mixin\HeightContextMixin.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */