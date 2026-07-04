package dev.krypton.mixin;

import fa;
import net.minecraft.class_310;
import net.minecraft.class_5223;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import zk;

@Mixin({class_5223.class})
public class TextVisitFactoryMixin {
  @ModifyArg(at = @At(value = "INVOKE", target = "Lnet/minecraft/class_5223;method_27473(Ljava/lang/String;ILnet/minecraft/class_2583;Lnet/minecraft/class_2583;Lnet/minecraft/class_5224;)Z", ordinal = 0), method = {"method_27472(Ljava/lang/String;ILnet/minecraft/class_2583;Lnet/minecraft/class_5224;)Z"}, index = 0)
  private static String adjustText(String paramString) {
    zk zk = (zk)((fa)fa.euq).xp().is(zk.class);
    if (zk == null || !zk.pbm())
      return paramString; 
    String str = ((class_310)fa.lr).method_1548().method_1676();
    return paramString.contains(str) ? paramString.replace(str, zk.bw()) : paramString;
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\dev\krypton\mixin\TextVisitFactoryMixin.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */