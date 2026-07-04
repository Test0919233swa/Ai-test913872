/*    */ package dev.krypton.diddy.mixin;
/*    */ 
/*    */ import org.spongepowered.asm.mixin.Mixin;
/*    */ import org.spongepowered.asm.mixin.injection.At;
/*    */ import org.spongepowered.asm.mixin.injection.Inject;
/*    */ import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
/*    */ 
/*    */ @Mixin(targets = {"vp"}, priority = 2000)
/*    */ public abstract class VpInputMixin {
/*    */   @Inject(method = {"method_25421"}, at = {@At("HEAD")}, cancellable = true)
/*    */   private void krypton$doNotPauseGame(CallbackInfoReturnable<Boolean> paramCallbackInfoReturnable) {
/* 12 */     paramCallbackInfoReturnable.setReturnValue(Boolean.valueOf(false));
/*    */   }
/*    */ }


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\dev\krypton\diddy\mixin\VpInputMixin.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */