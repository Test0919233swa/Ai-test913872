package dev.krypton.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import fa;
import mh;
import nc;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_4076;
import net.minecraft.class_862;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Mixin({class_862.class})
public abstract class ChunkBorderDebugRendererMixin {
  @Shadow
  @Final
  private class_310 field_4516;
  
  @ModifyExpressionValue(method = {"method_23109"}, at = {@At(value = "INVOKE", target = "Lnet/minecraft/class_4076;method_18682(Lnet/minecraft/class_2338;)Lnet/minecraft/class_4076;")})
  private class_4076 render$getChunkPos(class_4076 paramclass_4076) {
    mh mh = (mh)((nc)((fa)fa.euq).bs).is(mh.class);
    if (!mh.pbm())
      return paramclass_4076; 
    float f = this.field_4516.method_61966().method_60637(true);
    return class_4076.method_18676(class_4076.method_18675(class_3532.method_15357(mh.lh(f))), class_4076.method_18675(class_3532.method_15357(mh.tx(f))), class_4076.method_18675(class_3532.method_15357(mh.osc(f))));
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\dev\krypton\mixin\ChunkBorderDebugRendererMixin.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */