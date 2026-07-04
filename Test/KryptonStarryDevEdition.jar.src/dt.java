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
/*     */ class dt
/*     */   extends jy.fr
/*     */ {
/* 192 */   public static final float[] table_factor = new float[] { 0.0F, 0.6666667F, 0.2857143F, 0.13333334F, 0.06451613F, 0.031746034F, 0.015748031F, 0.007843138F, 0.0039138943F, 0.0019550342F, 9.770396E-4F, 4.884005E-4F, 2.4417043E-4F, 1.2207776E-4F, 6.103702E-5F };
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 201 */   public static final float[] table_offset = new float[] { 0.0F, -0.6666667F, -0.8571429F, -0.9333334F, -0.9677419F, -0.98412704F, -0.992126F, -0.9960785F, -0.99804306F, -0.9990225F, -0.9995115F, -0.99975586F, -0.9998779F, -0.99993896F, -0.9999695F };
/*     */ 
/*     */   
/*     */   protected int subbandnumber;
/*     */ 
/*     */   
/*     */   protected int samplenumber;
/*     */   
/*     */   protected int allocation;
/*     */   
/*     */   protected float scalefactor;
/*     */   
/*     */   protected int samplelength;
/*     */   
/*     */   protected float sample;
/*     */   
/*     */   protected float factor;
/*     */   
/*     */   protected float offset;
/*     */ 
/*     */   
/*     */   public dt(int subbandnumber) {
/* 223 */     this.subbandnumber = subbandnumber;
/* 224 */     this.samplenumber = 0;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void read_allocation(we stream, zb header, qk crc) throws ae {
/* 232 */     if ((this.allocation = stream.um(4)) == 15)
/*     */     {
/*     */       
/* 235 */       throw new ae(514, null);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 240 */     if (crc != null) crc.bdd(this.allocation, 4); 
/* 241 */     if (this.allocation != 0) {
/*     */       
/* 243 */       this.samplelength = this.allocation + 1;
/* 244 */       this.factor = table_factor[this.allocation];
/* 245 */       this.offset = table_offset[this.allocation];
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void read_scalefactor(we stream, zb header) {
/* 254 */     if (this.allocation != 0) this.scalefactor = scalefactors[stream.um(6)];
/*     */   
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean read_sampledata(we stream) {
/* 262 */     if (this.allocation != 0)
/*     */     {
/* 264 */       this.sample = stream.um(this.samplelength);
/*     */     }
/* 266 */     if (++this.samplenumber == 12) {
/*     */       
/* 268 */       this.samplenumber = 0;
/* 269 */       return true;
/*     */     } 
/* 271 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean put_next_sample(int channels, b filter1, b filter2) {
/* 279 */     if (this.allocation != 0 && channels != 2) {
/*     */       
/* 281 */       float scaled_sample = (this.sample * this.factor + this.offset) * this.scalefactor;
/* 282 */       filter1.yu(scaled_sample, this.subbandnumber);
/*     */     } 
/* 284 */     return true;
/*     */   }
/*     */ }


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\dt.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */