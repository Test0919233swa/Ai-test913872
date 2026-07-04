/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class zb
/*     */ {
/*  39 */   public static final int[][] okg = new int[][] { { 22050, 24000, 16000, 1 }, { 44100, 48000, 32000, 1 }, { 11025, 12000, 8000, 1 } };
/*     */   
/*     */   public static final int lkl = 0;
/*     */   
/*     */   public static final int ibe = 2;
/*     */   
/*     */   public static final int zrc = 1;
/*     */   
/*     */   public static final int icq = 0;
/*     */   
/*     */   public static final int rv = 1;
/*     */   
/*     */   public static final int bz = 2;
/*     */   
/*     */   public static final int peh = 3;
/*     */   
/*     */   public static final int rew = 0;
/*     */   
/*     */   public static final int wej = 1;
/*     */   public static final int uj = 2;
/*     */   private int twf;
/*     */   private int qy;
/*     */   private int vdf;
/*     */   private int pht;
/*     */   private int klj;
/*     */   private int avu;
/*     */   private int mc;
/*     */   private int gpj;
/*     */   private int ljy;
/*     */   private int ahs;
/*     */   private boolean ivv;
/*     */   private boolean ehm;
/*  71 */   private double[] kx = new double[] { -1.0D, 384.0D, 1152.0D, 1152.0D };
/*     */   
/*     */   private boolean yj;
/*     */   private int iug;
/*     */   private int vwt;
/*     */   private int kq;
/*     */   private byte[] agp;
/*  78 */   private byte uia = we.yv;
/*     */   
/*     */   private qk srtj;
/*     */   
/*     */   public short xij;
/*     */   public int hbl;
/*     */   public int tvp;
/*  85 */   private int ib = -1;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/*  92 */     StringBuffer buffer = new StringBuffer(200);
/*  93 */     buffer.append("Layer ");
/*  94 */     buffer.append(wwm());
/*  95 */     buffer.append(" frame ");
/*  96 */     buffer.append(sff());
/*  97 */     buffer.append(' ');
/*  98 */     buffer.append(dte());
/*  99 */     if (!eko())
/* 100 */       buffer.append(" no"); 
/* 101 */     buffer.append(" checksums");
/* 102 */     buffer.append(' ');
/* 103 */     buffer.append(lf());
/* 104 */     buffer.append(',');
/* 105 */     buffer.append(' ');
/* 106 */     buffer.append(ioe());
/*     */     
/* 108 */     String s = buffer.toString();
/* 109 */     return s;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void fcv(we stream, qk[] crcp) throws vk {
/* 119 */     boolean sync = false;
/*     */     
/*     */     while (true) {
/* 122 */       int headerstring = stream.xry(this.uia);
/* 123 */       this.ib = headerstring;
/* 124 */       if (this.uia == we.yv) {
/*     */         
/* 126 */         this.avu = headerstring >>> 19 & 0x1;
/* 127 */         if ((headerstring >>> 20 & 0x1) == 0)
/* 128 */           if (this.avu == 0) {
/* 129 */             this.avu = 2;
/*     */           } else {
/* 131 */             throw stream.gqb(256);
/* 132 */           }   if ((this.gpj = headerstring >>> 10 & 0x3) == 3)
/*     */         {
/* 134 */           throw stream.gqb(256);
/*     */         }
/*     */       } 
/* 137 */       this.twf = 4 - (headerstring >>> 17) & 0x3;
/* 138 */       this.qy = headerstring >>> 16 & 0x1;
/* 139 */       this.vdf = headerstring >>> 12 & 0xF;
/* 140 */       this.pht = headerstring >>> 9 & 0x1;
/* 141 */       this.mc = headerstring >>> 6 & 0x3;
/* 142 */       this.klj = headerstring >>> 4 & 0x3;
/* 143 */       if (this.mc == 1) {
/* 144 */         this.ahs = (this.klj << 2) + 4;
/*     */       } else {
/* 146 */         this.ahs = 0;
/* 147 */       }  if ((headerstring >>> 3 & 0x1) == 1)
/* 148 */         this.ivv = true; 
/* 149 */       if ((headerstring >>> 2 & 0x1) == 1) {
/* 150 */         this.ehm = true;
/*     */       }
/* 152 */       if (this.twf == 1) {
/* 153 */         this.ljy = 32;
/*     */       } else {
/*     */         
/* 156 */         int channel_bitrate = this.vdf;
/*     */         
/* 158 */         if (this.mc != 3)
/* 159 */           if (channel_bitrate == 4) {
/* 160 */             channel_bitrate = 1;
/*     */           } else {
/* 162 */             channel_bitrate -= 4;
/* 163 */           }   if (channel_bitrate == 1 || channel_bitrate == 2) {
/* 164 */           if (this.gpj == 2)
/* 165 */           { this.ljy = 12; }
/*     */           else
/* 167 */           { this.ljy = 8; } 
/* 168 */         } else if (this.gpj == 1 || (channel_bitrate >= 3 && channel_bitrate <= 5)) {
/* 169 */           this.ljy = 27;
/*     */         } else {
/* 171 */           this.ljy = 30;
/*     */         } 
/* 173 */       }  if (this.ahs > this.ljy) {
/* 174 */         this.ahs = this.ljy;
/*     */       }
/* 176 */       fe();
/*     */       
/* 178 */       int framesizeloaded = stream.lx(this.hbl);
/* 179 */       if (this.hbl >= 0 && framesizeloaded != this.hbl)
/*     */       {
/*     */ 
/*     */         
/* 183 */         throw stream.gqb(261);
/*     */       }
/* 185 */       if (stream.wrq(this.uia)) {
/*     */         
/* 187 */         if (this.uia == we.yv) {
/*     */           
/* 189 */           this.uia = we.py;
/* 190 */           stream.cw(headerstring & 0xFFF80CC0);
/*     */         } 
/* 192 */         sync = true;
/*     */       }
/*     */       else {
/*     */         
/* 196 */         stream.bh();
/*     */       } 
/*     */       
/* 199 */       if (sync) {
/* 200 */         stream.mtb();
/* 201 */         if (this.qy == 0) {
/*     */ 
/*     */           
/* 204 */           this.xij = (short)stream.um(16);
/* 205 */           if (this.srtj == null)
/* 206 */             this.srtj = new qk(); 
/* 207 */           this.srtj.bdd(headerstring, 16);
/* 208 */           crcp[0] = this.srtj;
/*     */         } else {
/*     */           
/* 211 */           crcp[0] = null;
/* 212 */         }  if (this.gpj == 0);
/*     */         return;
/*     */       } 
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void wtu(byte[] firstframe) throws vk {
/* 244 */     String xing = "Xing";
/* 245 */     byte[] tmp = new byte[4];
/* 246 */     int offset = 0;
/*     */     
/* 248 */     if (this.avu == 1)
/*     */     
/* 250 */     { if (this.mc == 3) { offset = 17; }
/* 251 */       else { offset = 32; }
/*     */       
/*     */        }
/*     */     
/* 255 */     else if (this.mc == 3) { offset = 9; }
/* 256 */     else { offset = 17; }
/*     */ 
/*     */     
/*     */     try {
/* 260 */       System.arraycopy(firstframe, offset, tmp, 0, 4);
/*     */       
/* 262 */       if (xing.equals(new String(tmp)))
/*     */       {
/*     */         
/* 265 */         this.yj = true;
/* 266 */         this.iug = -1;
/* 267 */         this.kq = -1;
/* 268 */         this.vwt = -1;
/* 269 */         this.agp = new byte[100];
/*     */         
/* 271 */         int length = 4;
/*     */         
/* 273 */         byte[] flags = new byte[4];
/* 274 */         System.arraycopy(firstframe, offset + length, flags, 0, flags.length);
/* 275 */         length += flags.length;
/*     */         
/* 277 */         if ((flags[3] & 0x1) != 0) {
/*     */           
/* 279 */           System.arraycopy(firstframe, offset + length, tmp, 0, tmp.length);
/* 280 */           this.iug = tmp[0] << 24 & 0xFF000000 | tmp[1] << 16 & 0xFF0000 | tmp[2] << 8 & 0xFF00 | tmp[3] & 0xFF;
/* 281 */           length += 4;
/*     */         } 
/*     */         
/* 284 */         if ((flags[3] & 0x2) != 0) {
/*     */           
/* 286 */           System.arraycopy(firstframe, offset + length, tmp, 0, tmp.length);
/* 287 */           this.kq = tmp[0] << 24 & 0xFF000000 | tmp[1] << 16 & 0xFF0000 | tmp[2] << 8 & 0xFF00 | tmp[3] & 0xFF;
/* 288 */           length += 4;
/*     */         } 
/*     */         
/* 291 */         if ((flags[3] & 0x4) != 0) {
/*     */           
/* 293 */           System.arraycopy(firstframe, offset + length, this.agp, 0, this.agp.length);
/* 294 */           length += this.agp.length;
/*     */         } 
/*     */         
/* 297 */         if ((flags[3] & 0x8) != 0)
/*     */         {
/* 299 */           System.arraycopy(firstframe, offset + length, tmp, 0, tmp.length);
/* 300 */           this.vwt = tmp[0] << 24 & 0xFF000000 | tmp[1] << 16 & 0xFF0000 | tmp[2] << 8 & 0xFF00 | tmp[3] & 0xFF;
/* 301 */           length += 4;
/*     */         }
/*     */       
/*     */       }
/*     */     
/* 306 */     } catch (ArrayIndexOutOfBoundsException e) {
/*     */       
/* 308 */       throw new vk("XingVBRHeader Corrupted", e);
/*     */     } 
/*     */ 
/*     */     
/* 312 */     String vbri = "VBRI";
/* 313 */     offset = 32;
/*     */     
/*     */     try {
/* 316 */       System.arraycopy(firstframe, offset, tmp, 0, 4);
/*     */       
/* 318 */       if (vbri.equals(new String(tmp)))
/*     */       {
/*     */         
/* 321 */         this.yj = true;
/* 322 */         this.iug = -1;
/* 323 */         this.kq = -1;
/* 324 */         this.vwt = -1;
/* 325 */         this.agp = new byte[100];
/*     */         
/* 327 */         int length = 10;
/* 328 */         System.arraycopy(firstframe, offset + length, tmp, 0, tmp.length);
/* 329 */         this.kq = tmp[0] << 24 & 0xFF000000 | tmp[1] << 16 & 0xFF0000 | tmp[2] << 8 & 0xFF00 | tmp[3] & 0xFF;
/* 330 */         length += 4;
/*     */         
/* 332 */         System.arraycopy(firstframe, offset + length, tmp, 0, tmp.length);
/* 333 */         this.iug = tmp[0] << 24 & 0xFF000000 | tmp[1] << 16 & 0xFF0000 | tmp[2] << 8 & 0xFF00 | tmp[3] & 0xFF;
/* 334 */         length += 4;
/*     */       
/*     */       }
/*     */ 
/*     */     
/*     */     }
/* 340 */     catch (ArrayIndexOutOfBoundsException e) {
/*     */       
/* 342 */       throw new vk("VBRIVBRHeader Corrupted", e);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int yvq() {
/* 350 */     return this.avu;
/*     */   }
/*     */ 
/*     */   
/*     */   public int bs() {
/* 355 */     return this.twf;
/*     */   }
/*     */ 
/*     */   
/*     */   public int gae() {
/* 360 */     return this.vdf;
/*     */   }
/*     */ 
/*     */   
/*     */   public int kuq() {
/* 365 */     return this.gpj;
/*     */   }
/*     */ 
/*     */   
/*     */   public int thk() {
/* 370 */     return okg[this.avu][this.gpj];
/*     */   }
/*     */ 
/*     */   
/*     */   public int pol() {
/* 375 */     return this.mc;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean eko() {
/* 382 */     if (this.qy == 0) return true; 
/* 383 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean aez() {
/* 389 */     return this.ivv;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean mbk() {
/* 394 */     return this.ehm;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean yf() {
/* 400 */     return this.yj;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int rdo() {
/* 406 */     return this.vwt;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public byte[] zev() {
/* 412 */     return this.agp;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean vsr() {
/* 418 */     return (this.xij == this.srtj.uwt());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean di() {
/* 426 */     if (this.pht == 0) return false; 
/* 427 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int it() {
/* 433 */     return this.tvp;
/*     */   }
/*     */ 
/*     */   
/*     */   public int lmx() {
/* 438 */     return this.klj;
/*     */   }
/*     */   
/* 441 */   public static final int[][][] ezq = new int[][][] { { { 0, 32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000, 176000, 192000, 224000, 256000, 0 }, { 0, 8000, 16000, 24000, 32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000, 0 }, { 0, 8000, 16000, 24000, 32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000, 0 } }, { { 0, 32000, 64000, 96000, 128000, 160000, 192000, 224000, 256000, 288000, 320000, 352000, 384000, 416000, 448000, 0 }, { 0, 32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000, 384000, 0 }, { 0, 32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000, 0 } }, { { 0, 32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000, 176000, 192000, 224000, 256000, 0 }, { 0, 8000, 16000, 24000, 32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000, 0 }, { 0, 8000, 16000, 24000, 32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000, 0 } } };
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int fe() {
/* 473 */     if (this.twf == 1) {
/*     */       
/* 475 */       this.hbl = 12 * ezq[this.avu][0][this.vdf] / okg[this.avu][this.gpj];
/*     */       
/* 477 */       if (this.pht != 0) this.hbl++; 
/* 478 */       this.hbl <<= 2;
/* 479 */       this.tvp = 0;
/*     */     }
/*     */     else {
/*     */       
/* 483 */       this.hbl = 144 * ezq[this.avu][this.twf - 1][this.vdf] / okg[this.avu][this.gpj];
/*     */       
/* 485 */       if (this.avu == 0 || this.avu == 2) this.hbl >>= 1; 
/* 486 */       if (this.pht != 0) this.hbl++;
/*     */       
/* 488 */       if (this.twf == 3) {
/*     */         
/* 490 */         if (this.avu == 1)
/*     */         {
/* 492 */           this.tvp = this.hbl - ((this.mc == 3) ? 17 : 32) - ((this.qy != 0) ? 0 : 2) - 4;
/*     */         
/*     */         }
/*     */         else
/*     */         {
/*     */           
/* 498 */           this.tvp = this.hbl - ((this.mc == 3) ? 9 : 17) - ((this.qy != 0) ? 0 : 2) - 4;
/*     */         
/*     */         }
/*     */       
/*     */       }
/*     */       else {
/*     */         
/* 505 */         this.tvp = 0;
/*     */       } 
/*     */     } 
/* 508 */     this.hbl -= 4;
/* 509 */     return this.hbl;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int qh(int streamsize) {
/* 519 */     if (this.yj == true) return this.iug;
/*     */ 
/*     */     
/* 522 */     if (this.hbl + 4 - this.pht == 0) return 0; 
/* 523 */     return streamsize / (this.hbl + 4 - this.pht);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int rur(int streamsize) {
/* 534 */     if (this.yj == true) return this.iug;
/*     */ 
/*     */     
/* 537 */     if (this.hbl + 5 - this.pht == 0) return 0; 
/* 538 */     return streamsize / (this.hbl + 5 - this.pht);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float jpg() {
/* 549 */     if (this.yj == true) {
/*     */       
/* 551 */       double tpf = this.kx[bs()] / thk();
/* 552 */       if (this.avu == 0 || this.avu == 2) tpf /= 2.0D; 
/* 553 */       return (float)(tpf * 1000.0D);
/*     */     } 
/*     */ 
/*     */     
/* 557 */     float[][] ms_per_frame_array = { { 8.707483F, 8.0F, 12.0F }, { 26.12245F, 24.0F, 36.0F }, { 26.12245F, 24.0F, 36.0F } };
/*     */ 
/*     */     
/* 560 */     return ms_per_frame_array[this.twf - 1][this.gpj];
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float iw(int streamsize) {
/* 571 */     return qh(streamsize) * jpg();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int sy() {
/* 579 */     return this.ib;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String wwm() {
/* 588 */     switch (this.twf) {
/*     */       
/*     */       case 1:
/* 591 */         return "I";
/*     */       case 2:
/* 593 */         return "II";
/*     */       case 3:
/* 595 */         return "III";
/*     */     } 
/* 597 */     return null;
/*     */   }
/*     */ 
/*     */   
/* 601 */   public static final String[][][] fv = new String[][][] { { { "free format", "32 kbit/s", "48 kbit/s", "56 kbit/s", "64 kbit/s", "80 kbit/s", "96 kbit/s", "112 kbit/s", "128 kbit/s", "144 kbit/s", "160 kbit/s", "176 kbit/s", "192 kbit/s", "224 kbit/s", "256 kbit/s", "forbidden" }, { "free format", "8 kbit/s", "16 kbit/s", "24 kbit/s", "32 kbit/s", "40 kbit/s", "48 kbit/s", "56 kbit/s", "64 kbit/s", "80 kbit/s", "96 kbit/s", "112 kbit/s", "128 kbit/s", "144 kbit/s", "160 kbit/s", "forbidden" }, { "free format", "8 kbit/s", "16 kbit/s", "24 kbit/s", "32 kbit/s", "40 kbit/s", "48 kbit/s", "56 kbit/s", "64 kbit/s", "80 kbit/s", "96 kbit/s", "112 kbit/s", "128 kbit/s", "144 kbit/s", "160 kbit/s", "forbidden" } }, { { "free format", "32 kbit/s", "64 kbit/s", "96 kbit/s", "128 kbit/s", "160 kbit/s", "192 kbit/s", "224 kbit/s", "256 kbit/s", "288 kbit/s", "320 kbit/s", "352 kbit/s", "384 kbit/s", "416 kbit/s", "448 kbit/s", "forbidden" }, { "free format", "32 kbit/s", "48 kbit/s", "56 kbit/s", "64 kbit/s", "80 kbit/s", "96 kbit/s", "112 kbit/s", "128 kbit/s", "160 kbit/s", "192 kbit/s", "224 kbit/s", "256 kbit/s", "320 kbit/s", "384 kbit/s", "forbidden" }, { "free format", "32 kbit/s", "40 kbit/s", "48 kbit/s", "56 kbit/s", "64 kbit/s", "80 kbit/s", "96 kbit/s", "112 kbit/s", "128 kbit/s", "160 kbit/s", "192 kbit/s", "224 kbit/s", "256 kbit/s", "320 kbit/s", "forbidden" } }, { { "free format", "32 kbit/s", "48 kbit/s", "56 kbit/s", "64 kbit/s", "80 kbit/s", "96 kbit/s", "112 kbit/s", "128 kbit/s", "144 kbit/s", "160 kbit/s", "176 kbit/s", "192 kbit/s", "224 kbit/s", "256 kbit/s", "forbidden" }, { "free format", "8 kbit/s", "16 kbit/s", "24 kbit/s", "32 kbit/s", "40 kbit/s", "48 kbit/s", "56 kbit/s", "64 kbit/s", "80 kbit/s", "96 kbit/s", "112 kbit/s", "128 kbit/s", "144 kbit/s", "160 kbit/s", "forbidden" }, { "free format", "8 kbit/s", "16 kbit/s", "24 kbit/s", "32 kbit/s", "40 kbit/s", "48 kbit/s", "56 kbit/s", "64 kbit/s", "80 kbit/s", "96 kbit/s", "112 kbit/s", "128 kbit/s", "144 kbit/s", "160 kbit/s", "forbidden" } } };
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String ioe() {
/* 648 */     if (this.yj == true)
/*     */     {
/* 650 */       return Integer.toString(wsr() / 1000) + " kb/s";
/*     */     }
/* 652 */     return fv[this.avu][this.twf - 1][this.vdf];
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int wsr() {
/* 661 */     if (this.yj == true)
/*     */     {
/* 663 */       return (int)((this.kq * 8) / jpg() * this.iug) * 1000;
/*     */     }
/* 665 */     return ezq[this.avu][this.twf - 1][this.vdf];
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int dlh() {
/* 675 */     return ezq[this.avu][this.twf - 1][this.vdf];
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String lf() {
/* 684 */     switch (this.gpj) {
/*     */       
/*     */       case 2:
/* 687 */         if (this.avu == 1)
/* 688 */           return "32 kHz"; 
/* 689 */         if (this.avu == 0) {
/* 690 */           return "16 kHz";
/*     */         }
/* 692 */         return "8 kHz";
/*     */       case 0:
/* 694 */         if (this.avu == 1)
/* 695 */           return "44.1 kHz"; 
/* 696 */         if (this.avu == 0) {
/* 697 */           return "22.05 kHz";
/*     */         }
/* 699 */         return "11.025 kHz";
/*     */       case 1:
/* 701 */         if (this.avu == 1)
/* 702 */           return "48 kHz"; 
/* 703 */         if (this.avu == 0) {
/* 704 */           return "24 kHz";
/*     */         }
/* 706 */         return "12 kHz";
/*     */     } 
/* 708 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String sff() {
/* 716 */     switch (this.mc) {
/*     */       
/*     */       case 0:
/* 719 */         return "Stereo";
/*     */       case 1:
/* 721 */         return "Joint stereo";
/*     */       case 2:
/* 723 */         return "Dual channel";
/*     */       case 3:
/* 725 */         return "Single channel";
/*     */     } 
/* 727 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String dte() {
/* 736 */     switch (this.avu) {
/*     */       
/*     */       case 1:
/* 739 */         return "MPEG-1";
/*     */       case 0:
/* 741 */         return "MPEG-2 LSF";
/*     */       case 2:
/* 743 */         return "MPEG-2.5 LSF";
/*     */     } 
/* 745 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int oxx() {
/* 752 */     return this.ljy;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int hcr() {
/* 761 */     return this.ahs;
/*     */   }
/*     */ }


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\zb.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */