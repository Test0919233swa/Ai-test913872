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
/*    */ @Mixin(targets = {"vp"}, priority = 2000)
/*    */ public abstract class VpRenderMixin
/*    */ {
/*    */   private boolean krypton$forcingQpp;
/*    */   
/*    */   @Shadow
/*    */   public abstract void qpp(class_332 paramclass_332, int paramInt1, int paramInt2, float paramFloat);
/*    */   
/*    */   @Inject(method = {"method_25394"}, at = {@At("TAIL")})
/*    */   private void krypton$forceRealQpp(class_332 paramclass_332, int paramInt1, int paramInt2, float paramFloat, CallbackInfo paramCallbackInfo) {
/* 23 */     if (!DiddyEntrypoint.shouldForceVpRender()) {
/*    */       return;
/*    */     }
/* 26 */     if (this.krypton$forcingQpp) {
/*    */       return;
/*    */     }
/* 29 */     this.krypton$forcingQpp = true;
/*    */     try {
/* 31 */       DiddyEntrypoint.onForcedVpQpp(this);
/* 32 */       qpp(paramclass_332, paramInt1, paramInt2, paramFloat);
/* 33 */     } catch (Throwable throwable) {
/* 34 */       DiddyEntrypoint.onForcedVpQppFailure(throwable);
/*    */     } finally {
/* 36 */       this.krypton$forcingQpp = false;
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   @Inject(method = {"qpp"}, at = {@At("HEAD")})
/*    */   private void krypton$onVpQpp(class_332 paramclass_332, int paramInt1, int paramInt2, float paramFloat, CallbackInfo paramCallbackInfo) {
/* 45 */     DiddyEntrypoint.onVpQppHead(this);
/*    */   }
/*    */ }


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\dev\krypton\diddy\mixin\VpRenderMixin.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */