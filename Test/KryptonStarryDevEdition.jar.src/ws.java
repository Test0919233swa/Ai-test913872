/*     */ import java.util.Enumeration;
/*     */ import java.util.Hashtable;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ws
/*     */   extends j
/*     */ {
/*  40 */   private static ws bwi = null;
/*     */ 
/*     */   
/*     */   public static synchronized ws igh() {
/*  44 */     if (bwi == null) {
/*     */       
/*  46 */       bwi = new ws();
/*  47 */       bwi.rpl();
/*     */     } 
/*  49 */     return bwi;
/*     */   }
/*     */ 
/*     */   
/*  53 */   protected Hashtable rrj = new Hashtable<Object, Object>();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void vtcw(j factory) {
/*  61 */     this.rrj.put(factory.getClass(), factory);
/*     */   }
/*     */ 
/*     */   
/*     */   public void olk(Class cls) {
/*  66 */     this.rrj.remove(cls);
/*     */   }
/*     */ 
/*     */   
/*     */   public void mcr(j factory) {
/*  71 */     this.rrj.remove(factory.getClass());
/*     */   }
/*     */ 
/*     */   
/*     */   public mcq createAudioDevice() throws ob {
/*  76 */     mcq device = null;
/*  77 */     j[] factories = aqn();
/*     */     
/*  79 */     if (factories == null) {
/*  80 */       throw new ob(this + ": no factories registered");
/*     */     }
/*  82 */     ob lastEx = null;
/*  83 */     for (int i = 0; device == null && i < factories.length; i++) {
/*     */ 
/*     */       
/*     */       try {
/*  87 */         device = factories[i].createAudioDevice();
/*     */       }
/*  89 */       catch (ob ex) {
/*     */         
/*  91 */         lastEx = ex;
/*     */       } 
/*     */     } 
/*     */     
/*  95 */     if (device == null && lastEx != null)
/*     */     {
/*  97 */       throw new ob("Cannot create AudioDevice", lastEx);
/*     */     }
/*     */     
/* 100 */     return device;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected j[] aqn() {
/* 106 */     j[] fa = null;
/* 107 */     synchronized (this.rrj) {
/*     */       
/* 109 */       int size = this.rrj.size();
/* 110 */       if (size != 0) {
/*     */         
/* 112 */         fa = new j[size];
/* 113 */         int idx = 0;
/* 114 */         Enumeration<j> e = this.rrj.elements();
/* 115 */         while (e.hasMoreElements()) {
/*     */           
/* 117 */           j factory = e.nextElement();
/* 118 */           fa[idx++] = factory;
/*     */         } 
/*     */       } 
/*     */     } 
/* 122 */     return fa;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void rpl() {
/* 127 */     vtcw(new eo());
/*     */   }
/*     */ }


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\ws.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */