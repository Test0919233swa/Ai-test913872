/*     */ import java.lang.reflect.Method;
/*     */ import net.minecraft.class_2960;
/*     */ 
/*     */ public class fa {
/*   5 */   public static final MethodHandle[] xmo = new MethodHandle[0];
/*     */   
/*     */   public static Object wwv;
/*     */   public static Object lr;
/*     */   public static Object euq;
/*     */   public static Object weg;
/*     */   public static Object bu;
/*     */   public static volatile long ila;
/*     */   public static int fl;
/*     */   public Object av;
/*     */   public Object qn;
/*     */   public Object ql;
/*     */   public Object bs;
/*     */   public Object dx;
/*     */   public Object obw;
/*     */   public boolean cau;
/*     */   public Object eag;
/*     */   public Object os;
/*     */   public volatile boolean eck;
/*     */   public volatile boolean te;
/*     */   public Object zjl;
/*     */   private final xw config;
/*     */   
/*     */   public fa() {
/*  29 */     this.config = new xw();
/*  30 */     euq = this;
/*  31 */     this.qn = this.config;
/*  32 */     if (this.bs == null) {
/*  33 */       this.bs = new nc();
/*     */     }
/*  35 */     if (this.av == null) {
/*  36 */       this.av = new mdl();
/*     */     }
/*     */   }
/*     */   
/*     */   public static class_2960 ou(String paramString) {
/*     */     try {
/*  42 */       Class<?> clazz = Class.forName("net.minecraft.class_2960");
/*  43 */       String str = (paramString == null) ? "" : paramString;
/*  44 */       for (Method method : clazz.getDeclaredMethods()) {
/*  45 */         if (Modifier.isStatic(method.getModifiers()) && method.getReturnType() == clazz) {
/*     */ 
/*     */           
/*  48 */           Class[] arrayOfClass = method.getParameterTypes();
/*  49 */           method.setAccessible(true);
/*  50 */           if (arrayOfClass.length == 1 && arrayOfClass[0] == String.class) {
/*     */             try {
/*  52 */               return (class_2960)method.invoke(null, new Object[] { str });
/*  53 */             } catch (ReflectiveOperationException|RuntimeException reflectiveOperationException) {}
/*     */           }
/*     */           
/*  56 */           if (arrayOfClass.length == 2 && arrayOfClass[0] == String.class && arrayOfClass[1] == String.class) {
/*  57 */             String str1 = "krypton";
/*  58 */             String str2 = str;
/*  59 */             int i = str.indexOf(':');
/*  60 */             if (i >= 0) {
/*  61 */               str1 = str.substring(0, i);
/*  62 */               str2 = str.substring(i + 1);
/*     */             } 
/*     */             try {
/*  65 */               return (class_2960)method.invoke(null, new Object[] { str1, str2 });
/*  66 */             } catch (ReflectiveOperationException|RuntimeException reflectiveOperationException) {}
/*     */           } 
/*     */         } 
/*     */       } 
/*  70 */       for (Constructor<class_2960> constructor : clazz.getDeclaredConstructors()) {
/*  71 */         Class[] arrayOfClass = constructor.getParameterTypes();
/*  72 */         constructor.setAccessible(true);
/*  73 */         if (arrayOfClass.length == 2 && arrayOfClass[0] == String.class && arrayOfClass[1] == String.class) {
/*  74 */           String str1 = "krypton";
/*  75 */           String str2 = str;
/*  76 */           int i = str.indexOf(':');
/*  77 */           if (i >= 0) {
/*  78 */             str1 = str.substring(0, i);
/*  79 */             str2 = str.substring(i + 1);
/*     */           } 
/*  81 */           return constructor.newInstance(new Object[] { str1, str2 });
/*     */         } 
/*     */       } 
/*  84 */     } catch (ReflectiveOperationException|LinkageError reflectiveOperationException) {}
/*     */     
/*  86 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public void ee() {}
/*     */ 
/*     */   
/*     */   public void ouo() {}
/*     */   
/*     */   public xw ru(long paramLong) {
/*  96 */     return this.config;
/*     */   }
/*     */   
/*     */   public nc xp() {
/* 100 */     if (!(this.bs instanceof nc)) {
/* 101 */       this.bs = new nc();
/*     */     }
/* 103 */     return (nc)this.bs;
/*     */   }
/*     */   
/*     */   public kln jio(int paramInt) {
/* 107 */     return null;
/*     */   }
/*     */   
/*     */   public mdl lc() {
/* 111 */     if (!(this.av instanceof mdl)) {
/* 112 */       this.av = new mdl();
/*     */     }
/* 114 */     return (mdl)this.av;
/*     */   }
/*     */   
/*     */   public vp wl(long paramLong) {
/* 118 */     if (!(this.eag instanceof vp)) {
/*     */       try {
/* 120 */         Class<?> clazz = Class.forName("dev.krypton.diddy.DiddyEntrypoint");
/* 121 */         this.eag = clazz.getMethod("createClickGuiScreen", new Class[0]).invoke(null, new Object[0]);
/* 122 */       } catch (ReflectiveOperationException|LinkageError reflectiveOperationException) {
/* 123 */         reflectiveOperationException.printStackTrace();
/*     */       } 
/*     */     }
/* 126 */     return (vp)this.eag;
/*     */   }
/*     */   
/*     */   public static void vf(Throwable paramThrowable) {
/* 130 */     if (paramThrowable != null) {
/* 131 */       paramThrowable.printStackTrace();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void kb(String paramString) {}
/*     */ 
/*     */   
/*     */   public void iia(String paramString1, String paramString2) {}
/*     */ 
/*     */   
/*     */   public void yp(String paramString) {}
/*     */ 
/*     */   
/*     */   public void tt(String paramString, boolean paramBoolean) {}
/*     */ 
/*     */   
/*     */   public void mh() {}
/*     */ 
/*     */   
/*     */   public void ncf(List paramList) {}
/*     */ 
/*     */   
/*     */   public void vi(int paramInt, List paramList) {}
/*     */ 
/*     */   
/*     */   public void pw(String paramString) {}
/*     */ 
/*     */   
/*     */   public void qfm() {}
/*     */ 
/*     */   
/*     */   public void yk() {}
/*     */ 
/*     */   
/*     */   public void vna(int paramInt) {}
/*     */ 
/*     */   
/*     */   public static void yb(String paramString1, String paramString2) {}
/*     */   
/*     */   public static Thread mv(Runnable paramRunnable) {
/* 172 */     Thread thread = new Thread(paramRunnable, "Krypton-diddy");
/* 173 */     thread.setDaemon(true);
/* 174 */     thread.start();
/* 175 */     return thread;
/*     */   }
/*     */ 
/*     */   
/*     */   public static void pij(int paramInt) {}
/*     */ 
/*     */   
/*     */   public void __jnt__init__4077092992793081454__() {}
/*     */ 
/*     */   
/*     */   public static void guard() {}
/*     */   
/*     */   public List modules() {
/* 188 */     return xp().kx();
/*     */   }
/*     */ }


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\fa.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */