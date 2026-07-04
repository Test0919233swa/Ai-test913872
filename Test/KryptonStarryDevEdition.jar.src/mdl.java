/*     */ import java.lang.invoke.MethodHandle;
/*     */ import java.lang.reflect.Method;
/*     */ import java.util.HashMap;
/*     */ import java.util.List;
/*     */ 
/*     */ public class mdl {
/*   7 */   public static final MethodHandle[] ufc = new MethodHandle[0];
/*   8 */   public Map uah = new HashMap<>();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void ae(bll parambll) {
/*  14 */     Object object = fa.euq;
/*  15 */     if (object instanceof fa) { fa fa = (fa)object;
/*  16 */       fa.lc().ktj(parambll); }
/*     */   
/*     */   }
/*     */ 
/*     */   
/*     */   public void ncrs(Object paramObject) {}
/*     */ 
/*     */   
/*     */   public void tnu(Object paramObject, Method paramMethod, bd parambd) {}
/*     */ 
/*     */   
/*     */   public void nps(Object paramObject) {}
/*     */   
/*     */   public void ff() {
/*  30 */     this.uah.clear();
/*     */   }
/*     */   public void ktj(bll parambll) {
/*     */     fa fa;
/*  34 */     if (parambll != null) { Object object = fa.euq; if (object instanceof fa) { fa = (fa)object; } else { return; }
/*     */        }
/*     */     else { return; }
/*  37 */      if (parambll instanceof ek && shouldSuppressKeybinds()) {
/*     */       return;
/*     */     }
/*  40 */     nc nc = fa.xp();
/*  41 */     if (parambll instanceof ek) { ek ek = (ek)parambll;
/*  42 */       nc.sr(ek);
/*  43 */       if (ek.ay()) {
/*     */         return;
/*     */       }
/*  46 */       if (isMovementKey(ek.ubd.comp_4795())) {
/*     */         return;
/*     */       } }
/*     */     
/*  50 */     List list = nc.kx();
/*  51 */     for (usf usf : list) {
/*  52 */       if (usf instanceof usf) { usf usf1 = usf;
/*     */ 
/*     */         
/*  55 */         if (!nc.moduleEnabled(usf1)) {
/*     */           continue;
/*     */         }
/*  58 */         dispatch(usf1, parambll); }
/*     */     
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void guard() {}
/*     */   
/*     */   private static void dispatch(Object paramObject1, Object paramObject2) {
/*  66 */     Method[] arrayOfMethod = paramObject1.getClass().getMethods();
/*  67 */     for (Method method : arrayOfMethod) {
/*  68 */       Class[] arrayOfClass = method.getParameterTypes();
/*  69 */       if (arrayOfClass.length == 1 && arrayOfClass[0].isAssignableFrom(paramObject2.getClass())) {
/*     */         
/*     */         try {
/*     */           
/*  73 */           method.setAccessible(true);
/*  74 */           method.invoke(paramObject1, new Object[] { paramObject2 });
/*  75 */         } catch (Throwable throwable) {}
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   private static boolean isMovementKey(int paramInt) {
/*  81 */     return (paramInt == 32 || paramInt == 65 || paramInt == 68 || paramInt == 83 || paramInt == 87 || paramInt == 263 || paramInt == 264 || paramInt == 265 || paramInt == 262 || paramInt == 340 || paramInt == 341 || paramInt == 344 || paramInt == 345);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static boolean shouldSuppressKeybinds() {
/*     */     try {
/*  98 */       return Boolean.TRUE.equals(Class.forName("dev.krypton.diddy.DiddyEntrypoint")
/*  99 */           .getMethod("shouldSuppressKeybinds", new Class[0])
/* 100 */           .invoke(null, new Object[0]));
/* 101 */     } catch (Throwable throwable) {
/* 102 */       return false;
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\mdl.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */