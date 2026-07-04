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
/*     */ 
/*     */ 
/*     */ 
/*     */ public class wd
/*     */ {
/*  47 */   private int bxf = 0;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private we hdc;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private uc nzg;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private mcq kxq;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean rmq = false;
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean ot = false;
/*     */ 
/*     */ 
/*     */   
/*  75 */   private int rt = 0;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public wd(InputStream stream) throws ob {
/*  82 */     this(stream, null);
/*     */   }
/*     */ 
/*     */   
/*     */   public wd(InputStream stream, mcq device) throws ob {
/*  87 */     this.hdc = new we(stream);
/*  88 */     this.nzg = new uc();
/*     */     
/*  90 */     if (device != null) {
/*     */       
/*  92 */       this.kxq = device;
/*     */     }
/*     */     else {
/*     */       
/*  96 */       ws r = ws.igh();
/*  97 */       this.kxq = r.createAudioDevice();
/*     */     } 
/*  99 */     this.kxq.open(this.nzg);
/*     */   }
/*     */ 
/*     */   
/*     */   public void xho() throws ob {
/* 104 */     xo(2147483647);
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
/*     */   public boolean xo(int frames) throws ob {
/* 116 */     boolean ret = true;
/*     */     
/* 118 */     while (frames-- > 0 && ret)
/*     */     {
/* 120 */       ret = cun();
/*     */     }
/*     */     
/* 123 */     if (!ret) {
/*     */ 
/*     */       
/* 126 */       mcq out = this.kxq;
/* 127 */       if (out != null) {
/*     */         
/* 129 */         out.flush();
/* 130 */         synchronized (this) {
/*     */           
/* 132 */           this.ot = !this.rmq;
/* 133 */           tjv();
/*     */         } 
/*     */       } 
/*     */     } 
/* 137 */     return ret;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public synchronized void tjv() {
/* 146 */     mcq out = this.kxq;
/* 147 */     if (out != null) {
/*     */       
/* 149 */       this.rmq = true;
/* 150 */       this.kxq = null;
/*     */ 
/*     */       
/* 153 */       out.close();
/* 154 */       this.rt = out.getPosition();
/*     */       
/*     */       try {
/* 157 */         this.hdc.ble();
/*     */       }
/* 159 */       catch (vk ex) {}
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
/*     */   
/*     */   public synchronized boolean hbf() {
/* 173 */     return this.ot;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int qb() {
/* 184 */     int position = this.rt;
/*     */     
/* 186 */     mcq out = this.kxq;
/* 187 */     if (out != null)
/*     */     {
/* 189 */       position = out.getPosition();
/*     */     }
/* 191 */     return position;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean cun() throws ob {
/*     */     try {
/* 203 */       mcq out = this.kxq;
/* 204 */       if (out == null) {
/* 205 */         return false;
/*     */       }
/* 207 */       zb h = this.hdc.lno();
/*     */       
/* 209 */       if (h == null) {
/* 210 */         return false;
/*     */       }
/*     */       
/* 213 */       ma output = (ma)this.nzg.vey(h, this.hdc);
/*     */       
/* 215 */       synchronized (this) {
/*     */         
/* 217 */         out = this.kxq;
/* 218 */         if (out != null)
/*     */         {
/* 220 */           out.write(output.shu(), 0, output.pxu());
/*     */         }
/*     */       } 
/*     */       
/* 224 */       this.hdc.web();
/*     */     }
/* 226 */     catch (RuntimeException ex) {
/*     */       
/* 228 */       throw new ob("Exception decoding audio frame", ex);
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 247 */     return true;
/*     */   }
/*     */ }


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\wd.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */