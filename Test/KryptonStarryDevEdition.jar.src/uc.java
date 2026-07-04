/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class uc
/*     */   implements xs
/*     */ {
/*  33 */   private static final ud gyl = new ud();
/*     */ 
/*     */ 
/*     */   
/*     */   private qp lxl;
/*     */ 
/*     */ 
/*     */   
/*     */   private b pcs;
/*     */ 
/*     */ 
/*     */   
/*     */   private b xqf;
/*     */ 
/*     */ 
/*     */   
/*     */   private qo nzt;
/*     */ 
/*     */ 
/*     */   
/*     */   private tsk kdg;
/*     */ 
/*     */ 
/*     */   
/*     */   private jy ooe;
/*     */ 
/*     */   
/*     */   private int qoj;
/*     */ 
/*     */   
/*     */   private int du;
/*     */ 
/*     */   
/*  66 */   private me mh = new me();
/*     */ 
/*     */ 
/*     */   
/*     */   private ud qxi;
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean eck;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public uc() {
/*  80 */     this(null);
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
/*     */   public uc(ud params0) {
/*  92 */     if (params0 == null) {
/*  93 */       params0 = gyl;
/*     */     }
/*  95 */     this.qxi = params0;
/*     */     
/*  97 */     me eq = this.qxi.iu();
/*  98 */     if (eq != null)
/*     */     {
/* 100 */       this.mh.bah(eq);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public static ud ofz() {
/* 106 */     return (ud)gyl.clone();
/*     */   }
/*     */ 
/*     */   
/*     */   public void wup(me eq) {
/* 111 */     if (eq == null) {
/* 112 */       eq = me.tuh;
/*     */     }
/* 114 */     this.mh.bah(eq);
/*     */     
/* 116 */     float[] factors = this.mh.eer();
/*     */     
/* 118 */     if (this.pcs != null) {
/* 119 */       this.pcs.mri(factors);
/*     */     }
/* 121 */     if (this.xqf != null) {
/* 122 */       this.xqf.mri(factors);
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
/*     */   public qp vey(zb header, we stream) throws ae {
/* 136 */     if (!this.eck)
/*     */     {
/* 138 */       dft(header);
/*     */     }
/*     */     
/* 141 */     int layer = header.bs();
/*     */     
/* 143 */     this.lxl.clear_buffer();
/*     */     
/* 145 */     lp decoder = crk(header, stream, layer);
/*     */     
/* 147 */     decoder.atf();
/*     */     
/* 149 */     this.lxl.write_buffer(1);
/*     */     
/* 151 */     return this.lxl;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void bjv(qp out) {
/* 160 */     this.lxl = out;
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
/*     */   public int adi() {
/* 173 */     return this.qoj;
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
/*     */   public int kp() {
/* 187 */     return this.du;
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
/*     */   public int ggy() {
/* 203 */     return 2304;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected ae jne(int errorcode) {
/* 209 */     return new ae(errorcode, null);
/*     */   }
/*     */ 
/*     */   
/*     */   protected ae hgio(int errorcode, Throwable throwable) {
/* 214 */     return new ae(errorcode, throwable);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected lp crk(zb header, we stream, int layer) throws ae {
/* 220 */     lp decoder = null;
/*     */ 
/*     */ 
/*     */     
/* 224 */     switch (layer) {
/*     */       
/*     */       case 3:
/* 227 */         if (this.nzt == null)
/*     */         {
/* 229 */           this.nzt = new qo(stream, header, this.pcs, this.xqf, this.lxl, 0);
/*     */         }
/*     */ 
/*     */ 
/*     */         
/* 234 */         decoder = this.nzt;
/*     */         break;
/*     */       case 2:
/* 237 */         if (this.kdg == null) {
/*     */           
/* 239 */           this.kdg = new tsk();
/* 240 */           this.kdg.create(stream, header, this.pcs, this.xqf, this.lxl, 0);
/*     */         } 
/*     */ 
/*     */         
/* 244 */         decoder = this.kdg;
/*     */         break;
/*     */       case 1:
/* 247 */         if (this.ooe == null) {
/*     */           
/* 249 */           this.ooe = new jy();
/* 250 */           this.ooe.create(stream, header, this.pcs, this.xqf, this.lxl, 0);
/*     */         } 
/*     */ 
/*     */         
/* 254 */         decoder = this.ooe;
/*     */         break;
/*     */     } 
/*     */     
/* 258 */     if (decoder == null)
/*     */     {
/* 260 */       throw hgio(513, null);
/*     */     }
/*     */     
/* 263 */     return decoder;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void dft(zb header) throws ae {
/* 271 */     float scalefactor = 32700.0F;
/*     */     
/* 273 */     int mode = header.pol();
/* 274 */     int layer = header.bs();
/* 275 */     int channels = (mode == 3) ? 1 : 2;
/*     */ 
/*     */ 
/*     */     
/* 279 */     if (this.lxl == null) {
/* 280 */       this.lxl = new ma(header.thk(), channels);
/*     */     }
/* 282 */     float[] factors = this.mh.eer();
/* 283 */     this.pcs = new b(0, scalefactor, factors);
/*     */ 
/*     */     
/* 286 */     if (channels == 2) {
/* 287 */       this.xqf = new b(1, scalefactor, factors);
/*     */     }
/* 289 */     this.du = channels;
/* 290 */     this.qoj = header.thk();
/*     */     
/* 292 */     this.eck = true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static class ud
/*     */     implements Cloneable
/*     */   {
/* 303 */     private aw vq = aw.pk;
/*     */     
/* 305 */     private me mh = new me();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public Object clone() {
/*     */       try {
/* 315 */         return super.clone();
/*     */       }
/* 317 */       catch (CloneNotSupportedException ex) {
/*     */         
/* 319 */         throw new InternalError(this + ": " + ex);
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/*     */     public void uq(aw out) {
/* 325 */       if (out == null) {
/* 326 */         throw new NullPointerException("out");
/*     */       }
/* 328 */       this.vq = out;
/*     */     }
/*     */ 
/*     */     
/*     */     public aw pk() {
/* 333 */       return this.vq;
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
/*     */     public me iu() {
/* 352 */       return this.mh;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar\\uc.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */