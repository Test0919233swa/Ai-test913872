/*    */ package dev.krypton.diddy.mixin;
/*    */ 
/*    */ import dev.krypton.diddy.DiddyEntrypoint;
/*    */ import net.minecraft.class_332;
/*    */ import org.spongepowered.asm.mixin.Mixin;
/*    */ import org.spongepowered.asm.mixin.Shadow;
/*    */ import org.spongepowered.asm.mixin.injection.At;
/*    */ import org.spongepowered.asm.mixin.injection.Inject;
/*    */ import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
/*    */ 
/*    */ 
/*    */ 
/*    */ @Mixin(targets = {"nki"}, priority = 2000)
/*    */ public abstract class NkiRenderMixin
/*    */ {
/*    */   private boolean krypton$forcingQpp;
/*    */   
/*    */   @Shadow
/*    */   public abstract void qpp(class_332 paramclass_332, int paramInt1, int paramInt2, float paramFloat);
/*    */   
/*    */   @Inject(method = {"method_25394"}, at = {@At("HEAD")})
/*    */   private void krypton$onNkiRender(class_332 paramclass_332, int paramInt1, int paramInt2, float paramFloat, CallbackInfo paramCallbackInfo) {
/* 23 */     DiddyEntrypoint.onNkiRenderHead(this);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   @Inject(method = {"method_25394"}, at = {@At("TAIL")})
/*    */   private void krypton$forceRealQpp(class_332 paramclass_332, int paramInt1, int paramInt2, float paramFloat, CallbackInfo paramCallbackInfo) {
/* 31 */     if (this.krypton$forcingQpp) {
/*    */       return;
/*    */     }
/* 34 */     this.krypton$forcingQpp = true;
/*    */     try {
/* 36 */       DiddyEntrypoint.onForcedNkiQpp(this);
/* 37 */       qpp(paramclass_332, paramInt1, paramInt2, paramFloat);
/* 38 */     } catch (Throwable throwable) {
/* 39 */       DiddyEntrypoint.onForcedNkiQppFailure(throwable);
/*    */     } finally {
/* 41 */       this.krypton$forcingQpp = false;
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   @Inject(method = {"qpp"}, at = {@At("HEAD")})
/*    */   private void krypton$onNkiQpp(class_332 paramclass_332, int paramInt1, int paramInt2, float paramFloat, CallbackInfo paramCallbackInfo) {
/* 50 */     DiddyEntrypoint.onNkiQppHead(this);
/*    */   }
/*    */ }


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\dev\krypton\diddy\mixin\NkiRenderMixin.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */