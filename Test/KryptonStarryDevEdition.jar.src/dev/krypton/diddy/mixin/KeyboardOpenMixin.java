/*    */ package dev.krypton.diddy.mixin;
/*    */ 
/*    */ import dev.krypton.diddy.DiddyEntrypoint;
/*    */ import net.minecraft.class_11908;
/*    */ import org.spongepowered.asm.mixin.Mixin;
/*    */ import org.spongepowered.asm.mixin.injection.At;
/*    */ import org.spongepowered.asm.mixin.injection.Inject;
/*    */ import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
/*    */ 
/*    */ 
/*    */ 
/*    */ @Mixin(targets = {"net.minecraft.class_309"}, priority = 2000)
/*    */ public abstract class KeyboardOpenMixin
/*    */ {
/*    */   @Inject(method = {"method_1466"}, at = {@At("HEAD")})
/*    */   private void krypton$openClickGuiOnRightShift(long paramLong, int paramInt, class_11908 paramclass_11908, CallbackInfo paramCallbackInfo) {
/* 17 */     DiddyEntrypoint.handleKeyPress(paramLong, paramInt, paramclass_11908);
/*    */   }
/*    */ }


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\dev\krypton\diddy\mixin\KeyboardOpenMixin.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */