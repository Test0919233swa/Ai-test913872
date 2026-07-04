/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class sg
/*     */   extends qp
/*     */ {
/*     */   private short[] el;
/*     */   private short[] ld;
/*     */   private int ij;
/*     */   private hyu nnc;
/*     */   
/*     */   public sg(int number_of_channels, int freq, String FileName) {
/*  58 */     if (FileName == null) {
/*  59 */       throw new NullPointerException("FileName");
/*     */     }
/*  61 */     this.el = new short[2304];
/*  62 */     this.ld = new short[2];
/*  63 */     this.ij = number_of_channels;
/*     */     
/*  65 */     for (int i = 0; i < number_of_channels; i++) {
/*  66 */       this.ld[i] = (short)i;
/*     */     }
/*  68 */     this.nnc = new hyu();
/*     */     
/*  70 */     int rc = this.nnc.os(FileName, freq, (short)16, (short)this.ij);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void append(int channel, short value) {
/*  78 */     this.el[this.ld[channel]] = value;
/*  79 */     this.ld[channel] = (short)(this.ld[channel] + this.ij);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  85 */   short[] lae = new short[2];
/*     */ 
/*     */   
/*     */   public void write_buffer(int val) {
/*  89 */     int k = 0;
/*  90 */     int rc = 0;
/*     */     
/*  92 */     rc = this.nnc.ebf(this.el, this.ld[0]);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 105 */     for (int i = 0; i < this.ij; ) { this.ld[i] = (short)i; i++; }
/*     */   
/*     */   }
/*     */   
/*     */   public void close() {
/* 110 */     this.nnc.xi();
/*     */   }
/*     */   
/*     */   public void clear_buffer() {}
/*     */   
/*     */   public void set_stop_flag() {}
/*     */ }


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\sg.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */