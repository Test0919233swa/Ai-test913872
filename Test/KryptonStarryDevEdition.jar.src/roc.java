/*     */ import java.io.InputStream;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class roc
/*     */ {
/*     */   private we hdc;
/*     */   private uc nzg;
/*     */   private mcq kxq;
/*     */   private boolean rmq = false;
/*     */   private boolean ot = false;
/*  49 */   private int rt = 0;
/*     */ 
/*     */ 
/*     */   
/*     */   private r sdt;
/*     */ 
/*     */ 
/*     */   
/*     */   public roc(InputStream stream) throws ob {
/*  58 */     this(stream, null);
/*     */   }
/*     */ 
/*     */   
/*     */   public roc(InputStream stream, mcq device) throws ob {
/*  63 */     this.hdc = new we(stream);
/*     */     
/*  65 */     if (device != null) { this.kxq = device; }
/*  66 */     else { this.kxq = ws.igh().createAudioDevice(); }
/*  67 */      this.kxq.open(this.nzg = new uc());
/*     */   }
/*     */ 
/*     */   
/*     */   public void es() throws ob {
/*  72 */     uvxd(2147483647);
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
/*     */   public boolean uvxd(int frames) throws ob {
/*  84 */     boolean ret = true;
/*     */ 
/*     */     
/*  87 */     if (this.sdt != null) this.sdt.wmb(pbvg(bt.lhr));
/*     */     
/*  89 */     while (frames-- > 0 && ret)
/*     */     {
/*  91 */       ret = hfw();
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  97 */     mcq out = this.kxq;
/*  98 */     if (out != null) {
/*     */ 
/*     */       
/* 101 */       out.flush();
/*     */       
/* 103 */       synchronized (this) {
/*     */         
/* 105 */         this.ot = !this.rmq;
/* 106 */         faj();
/*     */       } 
/*     */ 
/*     */       
/* 110 */       if (this.sdt != null) this.sdt.hm(okl(out, bt.mqt));
/*     */     
/*     */     } 
/* 113 */     return ret;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public synchronized void faj() {
/* 122 */     mcq out = this.kxq;
/* 123 */     if (out != null) {
/*     */       
/* 125 */       this.rmq = true;
/* 126 */       this.kxq = null;
/*     */ 
/*     */       
/* 129 */       out.close();
/* 130 */       this.rt = out.getPosition();
/*     */       
/*     */       try {
/* 133 */         this.hdc.ble();
/*     */       }
/* 135 */       catch (vk ex) {}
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
/*     */   
/*     */   protected boolean hfw() throws ob {
/*     */     try {
/* 149 */       mcq out = this.kxq;
/* 150 */       if (out == null) return false;
/*     */       
/* 152 */       zb h = this.hdc.lno();
/* 153 */       if (h == null) return false;
/*     */ 
/*     */       
/* 156 */       ma output = (ma)this.nzg.vey(h, this.hdc);
/*     */       
/* 158 */       synchronized (this) {
/*     */         
/* 160 */         out = this.kxq;
/* 161 */         if (out != null)
/*     */         {
/* 163 */           out.write(output.shu(), 0, output.pxu());
/*     */         }
/*     */       } 
/*     */       
/* 167 */       this.hdc.web();
/*     */     }
/* 169 */     catch (RuntimeException ex) {
/*     */       
/* 171 */       throw new ob("Exception decoding audio frame", ex);
/*     */     } 
/* 173 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean iwn() throws ob {
/* 182 */     zb h = this.hdc.lno();
/* 183 */     if (h == null) return false; 
/* 184 */     this.hdc.web();
/* 185 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean mmu(int start, int end) throws ob {
/* 196 */     boolean ret = true;
/* 197 */     int offset = start;
/* 198 */     for (; offset-- > 0 && ret; ret = iwn());
/* 199 */     return uvxd(end - start);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private bt pbvg(int id) {
/* 207 */     return okl(this.kxq, id);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private bt okl(mcq dev, int id) {
/* 215 */     return new bt(this, id, dev.getPosition());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void ibm(r listener) {
/* 223 */     this.sdt = listener;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public r sgx() {
/* 231 */     return this.sdt;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void oeq() {
/* 239 */     this.sdt.hm(pbvg(bt.mqt));
/* 240 */     faj();
/*     */   }
/*     */ }


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\roc.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */