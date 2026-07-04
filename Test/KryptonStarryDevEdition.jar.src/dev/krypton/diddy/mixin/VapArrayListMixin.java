/*    */ package dev.krypton.diddy.mixin;
/*    */ 
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import org.spongepowered.asm.mixin.Mixin;
/*    */ import org.spongepowered.asm.mixin.injection.At;
/*    */ import org.spongepowered.asm.mixin.injection.Inject;
/*    */ import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
/*    */ 
/*    */ @Mixin(targets = {"vap"}, priority = 2000)
/*    */ public abstract class VapArrayListMixin {
/*    */   @Inject(method = {"sva"}, at = {@At("RETURN")}, cancellable = true)
/*    */   private void krypton$onlyShowEnabledModules(CallbackInfoReturnable<List> paramCallbackInfoReturnable) {
/* 14 */     List list = (List)paramCallbackInfoReturnable.getReturnValue();
/* 15 */     if (list == null || list.isEmpty()) {
/*    */       return;
/*    */     }
/*    */     
/* 19 */     ArrayList arrayList = new ArrayList(list.size());
/* 20 */     for (Object object : list) {
/* 21 */       if (isEnabledModule(object)) {
/* 22 */         arrayList.add(object);
/*    */       }
/*    */     } 
/* 25 */     paramCallbackInfoReturnable.setReturnValue(arrayList);
/*    */   }
/*    */   
/*    */   private static boolean isEnabledModule(Object paramObject) {
/*    */     try {
/* 30 */       ClassLoader classLoader = VapArrayListMixin.class.getClassLoader();
/* 31 */       Class<?> clazz = Class.forName("usf", true, classLoader);
/* 32 */       if (!clazz.isInstance(paramObject)) {
/* 33 */         return false;
/*    */       }
/*    */ 
/*    */       
/* 37 */       Object object = Class.forName("nc", true, classLoader).getMethod("moduleEnabled", new Class[] { clazz }).invoke(null, new Object[] { paramObject });
/* 38 */       return Boolean.TRUE.equals(object);
/* 39 */     } catch (ReflectiveOperationException|LinkageError reflectiveOperationException) {
/* 40 */       return false;
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\dev\krypton\diddy\mixin\VapArrayListMixin.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */