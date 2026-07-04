/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class hyu
/*     */   extends kwg
/*     */ {
/*     */   public static final int ftq = 2;
/*     */   private sy ldu;
/*     */   private kwg.glg ngl;
/*     */   
/*     */   class jp
/*     */   {
/*  37 */     public short lx = 0;
/*  38 */     public short ujs = 0;
/*  39 */     public int inx = 0;
/*  40 */     public int kf = 0;
/*  41 */     public short ply = 0;
/*  42 */     public short zk = 0;
/*     */ 
/*     */     
/*     */     public jp(hyu this$0) {
/*  46 */       this.lx = 1;
/*  47 */       lmw(44100, (short)16, (short)1);
/*     */     }
/*     */ 
/*     */     
/*     */     public void lmw(int NewSamplingRate, short NewBitsPerSample, short NewNumChannels) {
/*  52 */       this.inx = NewSamplingRate;
/*  53 */       this.ujs = NewNumChannels;
/*  54 */       this.zk = NewBitsPerSample;
/*  55 */       this.kf = this.ujs * this.inx * this.zk / 8;
/*  56 */       this.ply = (short)(this.ujs * this.zk / 8);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   class sy
/*     */   {
/*     */     public kwg.glg gad;
/*     */     
/*     */     public hyu.jp adx;
/*     */     
/*     */     public sy(hyu this$0) {
/*  68 */       this.gad = new kwg.glg(this$0);
/*  69 */       this.adx = new hyu.jp(this$0);
/*  70 */       this.gad.iqh = kwg.ls("fmt ");
/*  71 */       this.gad.icw = 16;
/*     */     }
/*     */ 
/*     */     
/*     */     public int vtv() {
/*  76 */       boolean ret = (this.gad.iqh == kwg.ls("fmt ") && (this.adx.ujs == 1 || this.adx.ujs == 2) && this.adx.kf == this.adx.ujs * this.adx.inx * this.adx.zk / 8 && this.adx.ply == this.adx.ujs * this.adx.zk / 8);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  86 */       if (ret == true) return 1; 
/*  87 */       return 0;
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public class ge
/*     */   {
/*  96 */     public short[] wt = new short[2];
/*     */ 
/*     */     
/*     */     public ge(hyu this$0) {}
/*     */   }
/* 101 */   private long ja = 0L;
/* 102 */   private int oap = 0;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public hyu() {
/* 110 */     this.ngl = new kwg.glg(this);
/* 111 */     this.ldu = new sy(this);
/* 112 */     this.ngl.iqh = FourCC("data");
/* 113 */     this.ngl.icw = 0;
/* 114 */     this.oap = 0;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int os(String Filename, int SamplingRate, short BitsPerSample, short NumChannels) {
/* 166 */     if (Filename == null || (BitsPerSample != 8 && BitsPerSample != 16) || NumChannels < 1 || NumChannels > 2)
/*     */     {
/*     */ 
/*     */       
/* 170 */       return 4;
/*     */     }
/*     */     
/* 173 */     this.ldu.adx.lmw(SamplingRate, BitsPerSample, NumChannels);
/*     */     
/* 175 */     int retcode = Open(Filename, 1);
/*     */     
/* 177 */     if (retcode == 0) {
/*     */       
/* 179 */       byte[] theWave = { 87, 65, 86, 69 };
/* 180 */       retcode = Write(theWave, 4);
/*     */       
/* 182 */       if (retcode == 0) {
/*     */ 
/*     */         
/* 185 */         retcode = Write(this.ldu.gad, 8);
/* 186 */         retcode = Write(this.ldu.adx.lx, 2);
/* 187 */         retcode = Write(this.ldu.adx.ujs, 2);
/* 188 */         retcode = Write(this.ldu.adx.inx, 4);
/* 189 */         retcode = Write(this.ldu.adx.kf, 4);
/* 190 */         retcode = Write(this.ldu.adx.ply, 2);
/* 191 */         retcode = Write(this.ldu.adx.zk, 2);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 217 */         if (retcode == 0) {
/*     */           
/* 219 */           this.ja = hwo();
/* 220 */           retcode = Write(this.ngl, 8);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 225 */     return retcode;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int ebf(short[] data, int numData) {
/* 323 */     int extraBytes = numData * 2;
/* 324 */     this.ngl.icw += extraBytes;
/* 325 */     return dpk(data, extraBytes);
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int xi() {
/* 472 */     int rc = 0;
/*     */     
/* 474 */     if (this.fmode == 1)
/* 475 */       rc = Backpatch(this.ja, this.ngl, 8); 
/* 476 */     if (rc == 0)
/* 477 */       rc = super.xi(); 
/* 478 */     return rc;
/*     */   }
/*     */ 
/*     */   
/*     */   public int mvy() {
/* 483 */     return this.ldu.adx.inx;
/*     */   }
/*     */   public short sdt() {
/* 486 */     return this.ldu.adx.zk;
/*     */   }
/*     */   public short pwn() {
/* 489 */     return this.ldu.adx.ujs;
/*     */   }
/*     */   public int aun() {
/* 492 */     return this.oap;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int tn(String Filename, hyu OtherWave) {
/* 500 */     return os(Filename, OtherWave.mvy(), OtherWave.sdt(), OtherWave.pwn());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public long hwo() {
/* 511 */     return super.hwo();
/*     */   }
/*     */ }


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\hyu.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */