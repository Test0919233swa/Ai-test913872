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
/*     */ public class aw
/*     */ {
/*     */   public static final int yr = 0;
/*     */   public static final int j = 1;
/*     */   public static final int tp = 2;
/*     */   public static final int pi = 3;
/*  56 */   public static final aw jy = new aw(1);
/*  57 */   public static final aw xn = new aw(2);
/*  58 */   public static final aw pk = new aw(0);
/*  59 */   public static final aw l = new aw(3);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private int du;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static aw w(int code) {
/*  75 */     switch (code) {
/*     */       
/*     */       case 1:
/*  78 */         return jy;
/*     */       case 2:
/*  80 */         return xn;
/*     */       case 0:
/*  82 */         return pk;
/*     */       case 3:
/*  84 */         return l;
/*     */     } 
/*  86 */     throw new IllegalArgumentException("Invalid channel code: " + code);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private aw(int channels) {
/*  92 */     this.du = channels;
/*     */     
/*  94 */     if (channels < 0 || channels > 3) {
/*  95 */       throw new IllegalArgumentException("channels");
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int bp() {
/* 107 */     return this.du;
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
/*     */   public int af() {
/* 120 */     int count = (this.du == 0) ? 2 : 1;
/* 121 */     return count;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object o) {
/* 127 */     boolean equals = false;
/*     */     
/* 129 */     if (o instanceof aw) {
/*     */       
/* 131 */       aw oc = (aw)o;
/* 132 */       equals = (oc.du == this.du);
/*     */     } 
/*     */     
/* 135 */     return equals;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 140 */     return this.du;
/*     */   }
/*     */ }


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\aw.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */