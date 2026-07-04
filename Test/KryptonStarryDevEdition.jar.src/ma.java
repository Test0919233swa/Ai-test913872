/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ma
/*     */   extends qp
/*     */ {
/*     */   private short[] el;
/*     */   private int[] lkv;
/*     */   private int ij;
/*     */   private int cv;
/*     */   
/*     */   public ma(int sample_frequency, int number_of_channels) {
/*  44 */     this.el = new short[2304];
/*  45 */     this.lkv = new int[2];
/*  46 */     this.ij = number_of_channels;
/*  47 */     this.cv = sample_frequency;
/*     */     
/*  49 */     for (int i = 0; i < number_of_channels; i++) {
/*  50 */       this.lkv[i] = (short)i;
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public int iko() {
/*  56 */     return this.ij;
/*     */   }
/*     */ 
/*     */   
/*     */   public int ig() {
/*  61 */     return this.cv;
/*     */   }
/*     */ 
/*     */   
/*     */   public short[] shu() {
/*  66 */     return this.el;
/*     */   }
/*     */ 
/*     */   
/*     */   public int pxu() {
/*  71 */     return this.lkv[0];
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void append(int channel, short value) {
/*  79 */     this.el[this.lkv[channel]] = value;
/*  80 */     this.lkv[channel] = this.lkv[channel] + this.ij;
/*     */   }
/*     */ 
/*     */   
/*     */   public void appendSamples(int channel, float[] f) {
/*  85 */     int pos = this.lkv[channel];
/*     */ 
/*     */ 
/*     */     
/*  89 */     for (int i = 0; i < 32; ) {
/*     */       
/*  91 */       float fs = f[i++];
/*  92 */       fs = (fs > 32767.0F) ? 32767.0F : ((fs < -32767.0F) ? -32767.0F : fs);
/*     */ 
/*     */       
/*  95 */       short s = (short)(int)fs;
/*  96 */       this.el[pos] = s;
/*  97 */       pos += this.ij;
/*     */     } 
/*     */     
/* 100 */     this.lkv[channel] = pos;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void write_buffer(int val) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void close() {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void clear_buffer() {
/* 123 */     for (int i = 0; i < this.ij; i++)
/* 124 */       this.lkv[i] = (short)i; 
/*     */   }
/*     */   
/*     */   public void set_stop_flag() {}
/*     */ }


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\ma.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */