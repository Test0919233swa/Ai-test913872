package dev.krypton.mixin;

import net.minecraft.class_12155;
import net.minecraft.class_12179;
import net.minecraft.class_12180;
import net.minecraft.class_1297;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_310;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_12155.class})
public class EntityHitboxDebugRendererMixin {
  @Shadow
  @Final
  class_310 field_63589;
  
  @Inject(method = {"method_75432"}, at = {@At("HEAD")})
  private void onDrawHitbox(class_1297 paramclass_1297, float paramFloat, boolean paramBoolean, CallbackInfo paramCallbackInfo) {
    class_243 class_2431 = paramclass_1297.method_30950(paramFloat);
    class_243 class_2432 = class_2431.method_1020(paramclass_1297.method_73189());
    class_238 class_238 = paramclass_1297.method_5829().method_997(class_2432);
    int i = -16711936;
    class_12180.method_75541(class_238, class_12179.method_75535(i));
    class_243 class_2433 = class_2431.method_1031(0.0D, paramclass_1297.method_5751(), 0.0D);
    class_243 class_2434 = paramclass_1297.method_5828(paramFloat);
    class_12180.method_75555(class_2433, class_2433.method_1019(class_2434.method_1021(2.0D)), -16776961);
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\dev\krypton\mixin\EntityHitboxDebugRendererMixin.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */