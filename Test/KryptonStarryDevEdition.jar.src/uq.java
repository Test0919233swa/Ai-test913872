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
/*     */ 
/*     */ 
/*     */ final class uq
/*     */ {
/*     */   private static final int bxb = 32768;
/*     */   private static final int mjc = 32767;
/*     */   private int krs;
/*     */   private int gfg;
/*     */   private int lfg;
/*  59 */   private final int[] ory = new int[32768];
/*     */   
/*     */   private int ikk;
/*     */ 
/*     */   
/*     */   uq() {
/*  65 */     this.krs = 0;
/*  66 */     this.gfg = 0;
/*  67 */     this.lfg = 0;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int ugx() {
/*  76 */     return this.gfg;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int bz(int N) {
/*  85 */     this.gfg += N;
/*     */     
/*  87 */     int val = 0;
/*     */     
/*  89 */     int pos = this.lfg;
/*  90 */     if (pos + N < 32768) {
/*     */       
/*  92 */       while (N-- > 0)
/*     */       {
/*  94 */         val <<= 1;
/*  95 */         val |= (this.ory[pos++] != 0) ? 1 : 0;
/*     */       }
/*     */     
/*     */     } else {
/*     */       
/* 100 */       while (N-- > 0) {
/*     */         
/* 102 */         val <<= 1;
/* 103 */         val |= (this.ory[pos] != 0) ? 1 : 0;
/* 104 */         pos = pos + 1 & 0x7FFF;
/*     */       } 
/*     */     } 
/* 107 */     this.lfg = pos;
/* 108 */     return val;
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
/*     */   public int bkn() {
/* 140 */     this.gfg++;
/* 141 */     int val = this.ory[this.lfg];
/* 142 */     this.lfg = this.lfg + 1 & 0x7FFF;
/* 143 */     return val;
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
/*     */   public void gzm(int val) {
/* 184 */     int ofs = this.krs;
/* 185 */     this.ory[ofs++] = val & 0x80;
/* 186 */     this.ory[ofs++] = val & 0x40;
/* 187 */     this.ory[ofs++] = val & 0x20;
/* 188 */     this.ory[ofs++] = val & 0x10;
/* 189 */     this.ory[ofs++] = val & 0x8;
/* 190 */     this.ory[ofs++] = val & 0x4;
/* 191 */     this.ory[ofs++] = val & 0x2;
/* 192 */     this.ory[ofs++] = val & 0x1;
/*     */     
/* 194 */     if (ofs == 32768) {
/* 195 */       this.krs = 0;
/*     */     } else {
/* 197 */       this.krs = ofs;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void xqs(int N) {
/* 206 */     this.gfg -= N;
/* 207 */     this.lfg -= N;
/* 208 */     if (this.lfg < 0) {
/* 209 */       this.lfg += 32768;
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void pm(int N) {
/* 217 */     int bits = N << 3;
/* 218 */     this.gfg -= bits;
/* 219 */     this.lfg -= bits;
/* 220 */     if (this.lfg < 0)
/* 221 */       this.lfg += 32768; 
/*     */   }
/*     */ }


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar\\uq.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */