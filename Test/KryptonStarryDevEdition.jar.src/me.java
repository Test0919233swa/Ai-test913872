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
/*     */ public final class me
/*     */ {
/*     */   public static final float jyw = -InfinityF;
/*  46 */   public static final me tuh = new me();
/*     */   
/*     */   private static final int dlmm = 32;
/*     */   
/*  50 */   private final float[] dlu = new float[32];
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public me() {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public me(float[] settings) {
/*  66 */     ld(settings);
/*     */   }
/*     */ 
/*     */   
/*     */   public me(jf eq) {
/*  71 */     ur(eq);
/*     */   }
/*     */ 
/*     */   
/*     */   public void ld(float[] eq) {
/*  76 */     rgk();
/*  77 */     int max = (eq.length > 32) ? 32 : eq.length;
/*     */     
/*  79 */     for (int i = 0; i < max; i++)
/*     */     {
/*  81 */       this.dlu[i] = kdhl(eq[i]);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void ur(jf eq) {
/*  87 */     rgk();
/*  88 */     int max = 32;
/*     */     
/*  90 */     for (int i = 0; i < max; i++)
/*     */     {
/*  92 */       this.dlu[i] = kdhl(eq.tng(i));
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void bah(me eq) {
/* 102 */     if (eq != this)
/*     */     {
/* 104 */       ld(eq.dlu);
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
/*     */   public void rgk() {
/* 116 */     for (int i = 0; i < 32; i++)
/*     */     {
/* 118 */       this.dlu[i] = 0.0F;
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int lak() {
/* 128 */     return this.dlu.length;
/*     */   }
/*     */ 
/*     */   
/*     */   public float utg(int band, float neweq) {
/* 133 */     float eq = 0.0F;
/*     */     
/* 135 */     if (band >= 0 && band < 32) {
/*     */       
/* 137 */       eq = this.dlu[band];
/* 138 */       this.dlu[band] = kdhl(neweq);
/*     */     } 
/*     */     
/* 141 */     return eq;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float bcw(int band) {
/* 151 */     float eq = 0.0F;
/*     */     
/* 153 */     if (band >= 0 && band < 32)
/*     */     {
/* 155 */       eq = this.dlu[band];
/*     */     }
/*     */     
/* 158 */     return eq;
/*     */   }
/*     */ 
/*     */   
/*     */   private float kdhl(float eq) {
/* 163 */     if (eq == Float.NEGATIVE_INFINITY)
/* 164 */       return eq; 
/* 165 */     if (eq > 1.0F)
/* 166 */       return 1.0F; 
/* 167 */     if (eq < -1.0F) {
/* 168 */       return -1.0F;
/*     */     }
/* 170 */     return eq;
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
/*     */   float[] eer() {
/* 184 */     float[] factors = new float[32];
/* 185 */     for (int i = 0, maxCount = 32; i < maxCount; i++)
/*     */     {
/* 187 */       factors[i] = mcfp(this.dlu[i]);
/*     */     }
/*     */     
/* 190 */     return factors;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   float mcfp(float eq) {
/* 201 */     if (eq == Float.NEGATIVE_INFINITY) {
/* 202 */       return 0.0F;
/*     */     }
/* 204 */     float f = (float)Math.pow(2.0D, eq);
/* 205 */     return f;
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
/*     */   public static abstract class jf
/*     */   {
/*     */     public float tng(int band) {
/* 222 */       return 0.0F;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\me.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */