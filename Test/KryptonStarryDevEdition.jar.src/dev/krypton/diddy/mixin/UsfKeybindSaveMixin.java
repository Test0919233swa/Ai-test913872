/*    */ package dev.krypton.diddy.mixin;
/*    */ 
/*    */ import dev.krypton.diddy.DiddyEntrypoint;
/*    */ import org.spongepowered.asm.mixin.Mixin;
/*    */ import org.spongepowered.asm.mixin.injection.At;
/*    */ import org.spongepowered.asm.mixin.injection.Inject;
/*    */ import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
/*    */ 
/*    */ @Mixin(targets = {"usf"}, priority = 2000)
/*    */ public abstract class UsfKeybindSaveMixin {
/*    */   @Inject(method = {"mw"}, at = {@At("TAIL")}, require = 0)
/*    */   private void krypton$saveConfigAfterKeybindChanged(int paramInt, CallbackInfo paramCallbackInfo) {
/* 13 */     DiddyEntrypoint.saveConfig();
/*    */   }
/*    */ }


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\dev\krypton\diddy\mixin\UsfKeybindSaveMixin.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */