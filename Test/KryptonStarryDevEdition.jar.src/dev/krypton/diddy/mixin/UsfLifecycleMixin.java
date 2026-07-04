/*    */ package dev.krypton.diddy.mixin;
/*    */ 
/*    */ import dev.krypton.diddy.DiddyEntrypoint;
/*    */ import java.util.List;
/*    */ import java.util.function.BiConsumer;
/*    */ import org.spongepowered.asm.mixin.Mixin;
/*    */ import org.spongepowered.asm.mixin.Overwrite;
/*    */ import org.spongepowered.asm.mixin.Shadow;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ @Mixin(targets = {"usf"}, priority = 2000)
/*    */ public abstract class UsfLifecycleMixin
/*    */ {
/*    */   @Shadow
/*    */   public List ap;
/*    */   @Shadow
/*    */   public boolean gw;
/*    */   
/*    */   @Overwrite
/*    */   public void wz(boolean paramBoolean) {
/* 23 */     if (this.gw == paramBoolean) {
/*    */       return;
/*    */     }
/* 26 */     this.gw = paramBoolean;
/*    */     
/* 28 */     if (!DiddyEntrypoint.shouldSkipModuleLifecycle(this)) {
/*    */       try {
/* 30 */         if (paramBoolean) {
/* 31 */           mg();
/*    */         } else {
/* 33 */           q();
/*    */         } 
/* 35 */       } catch (Throwable throwable) {
/* 36 */         DiddyEntrypoint.fallbackModuleLifecycle(this, paramBoolean);
/*    */       } 
/*    */     }
/*    */     
/* 40 */     if (this.ap != null) {
/* 41 */       for (BiConsumer biConsumer : this.ap) {
/* 42 */         if (biConsumer instanceof BiConsumer) { BiConsumer<UsfLifecycleMixin, Boolean> biConsumer1 = biConsumer;
/*    */           try {
/* 44 */             biConsumer1.accept(this, Boolean.valueOf(paramBoolean));
/* 45 */           } catch (Throwable throwable) {} }
/*    */       
/*    */       } 
/*    */     }
/*    */     
/* 50 */     DiddyEntrypoint.saveConfig();
/*    */   }
/*    */   
/*    */   @Shadow
/*    */   public abstract void mg();
/*    */   
/*    */   @Shadow
/*    */   public abstract void q();
/*    */ }


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\dev\krypton\diddy\mixin\UsfLifecycleMixin.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */