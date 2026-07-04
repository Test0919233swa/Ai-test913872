/*     */ import java.io.BufferedInputStream;
/*     */ import java.io.ByteArrayInputStream;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.io.PushbackInputStream;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class we
/*     */   implements fd
/*     */ {
/*  59 */   static byte yv = 0;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  65 */   static byte py = 1;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static final int uje = 433;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  76 */   private final int[] lrz = new int[433];
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private int hbl;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  86 */   private byte[] fe = new byte[1732];
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private int wbr;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private int gnc;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private int yry;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 107 */   private int kb = 0;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean bck;
/*     */ 
/*     */ 
/*     */   
/* 116 */   private final int[] ybc = new int[] { 0, 1, 3, 7, 15, 31, 63, 127, 255, 511, 1023, 2047, 4095, 8191, 16383, 32767, 65535, 131071 };
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private final PushbackInputStream oly;
/*     */ 
/*     */ 
/*     */   
/* 125 */   private final zb zvf = new zb();
/*     */   
/* 127 */   private final byte[] rp = new byte[4];
/*     */   
/* 129 */   private qk[] mbq = new qk[1];
/*     */   
/* 131 */   private byte[] xm = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean ge = true;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public we(InputStream in) {
/* 144 */     if (in == null) throw new NullPointerException("in"); 
/* 145 */     in = new BufferedInputStream(in);
/* 146 */     ifj(in);
/* 147 */     this.ge = true;
/*     */     
/* 149 */     this.oly = new PushbackInputStream(in, 1732);
/*     */     
/* 151 */     web();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int xs() {
/* 162 */     return this.kb;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void ifj(InputStream in) {
/* 172 */     int size = -1;
/*     */ 
/*     */ 
/*     */     
/* 176 */     try { in.mark(10);
/* 177 */       size = tud(in);
/* 178 */       this.kb = size; }
/*     */     
/* 180 */     catch (IOException e)
/*     */     
/*     */     { 
/*     */       try {
/*     */ 
/*     */ 
/*     */         
/* 187 */         in.reset();
/*     */       }
/* 189 */       catch (IOException iOException) {} } finally { try { in.reset(); } catch (IOException e) {} }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 195 */       if (size > 0)
/*     */       {
/* 197 */         this.xm = new byte[size];
/* 198 */         in.read(this.xm, 0, this.xm.length);
/*     */       }
/*     */     
/* 201 */     } catch (IOException e) {}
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
/*     */   private int tud(InputStream in) throws IOException {
/* 214 */     byte[] id3header = new byte[4];
/* 215 */     int size = -10;
/* 216 */     in.read(id3header, 0, 3);
/*     */     
/* 218 */     if (id3header[0] == 73 && id3header[1] == 68 && id3header[2] == 51) {
/*     */       
/* 220 */       in.read(id3header, 0, 3);
/* 221 */       int majorVersion = id3header[0];
/* 222 */       int revision = id3header[1];
/* 223 */       in.read(id3header, 0, 4);
/* 224 */       size = (id3header[0] << 21) + (id3header[1] << 14) + (id3header[2] << 7) + id3header[3];
/*     */     } 
/* 226 */     return size + 10;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public InputStream qt() {
/* 235 */     if (this.xm == null) return null;
/*     */ 
/*     */     
/* 238 */     ByteArrayInputStream bain = new ByteArrayInputStream(this.xm);
/* 239 */     return bain;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void ble() throws vk {
/*     */     try {
/* 251 */       this.oly.close();
/*     */     }
/* 253 */     catch (IOException ex) {
/*     */       
/* 255 */       throw ku(258, ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public zb lno() throws vk {
/* 266 */     zb result = null;
/*     */     
/*     */     try {
/* 269 */       result = ivg();
/*     */       
/* 271 */       if (this.ge == true)
/*     */       {
/* 273 */         result.wtu(this.fe);
/* 274 */         this.ge = false;
/*     */       }
/*     */     
/* 277 */     } catch (vk ex) {
/*     */       
/* 279 */       if (ex.zjy() == 261) {
/*     */         
/*     */         try
/*     */         {
/*     */ 
/*     */           
/* 285 */           web();
/* 286 */           result = ivg();
/*     */         }
/* 288 */         catch (vk e)
/*     */         {
/* 290 */           if (e.zjy() != 260)
/*     */           {
/*     */             
/* 293 */             throw ku(e.zjy(), e);
/*     */           }
/*     */         }
/*     */       
/* 297 */       } else if (ex.zjy() != 260) {
/*     */ 
/*     */         
/* 300 */         throw ku(ex.zjy(), ex);
/*     */       } 
/*     */     } 
/* 303 */     return result;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private zb ivg() throws vk {
/* 313 */     if (this.hbl == -1)
/*     */     {
/* 315 */       npk();
/*     */     }
/* 317 */     return this.zvf;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void npk() throws vk {
/* 328 */     this.zvf.fcv(this, this.mbq);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void bh() throws vk {
/* 338 */     if (this.wbr == -1 && this.gnc == -1 && this.hbl > 0) {
/*     */       
/*     */       try {
/*     */         
/* 342 */         this.oly.unread(this.fe, 0, this.hbl);
/*     */       }
/* 344 */       catch (IOException ex) {
/*     */         
/* 346 */         throw gqb(258);
/*     */       } 
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void web() {
/* 356 */     this.hbl = -1;
/* 357 */     this.wbr = -1;
/* 358 */     this.gnc = -1;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean wrq(int syncmode) throws vk {
/* 367 */     int read = uz(this.rp, 0, 4);
/* 368 */     int headerstring = this.rp[0] << 24 & 0xFF000000 | this.rp[1] << 16 & 0xFF0000 | this.rp[2] << 8 & 0xFF00 | this.rp[3] << 0 & 0xFF;
/*     */ 
/*     */     
/*     */     try {
/* 372 */       this.oly.unread(this.rp, 0, read);
/*     */     }
/* 374 */     catch (IOException ex) {}
/*     */ 
/*     */ 
/*     */     
/* 378 */     boolean sync = false;
/* 379 */     switch (read) {
/*     */       
/*     */       case 0:
/* 382 */         sync = true;
/*     */         break;
/*     */       case 4:
/* 385 */         sync = wch(headerstring, syncmode, this.yry);
/*     */         break;
/*     */     } 
/*     */     
/* 389 */     return sync;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int xdh(int n) {
/* 398 */     return um(n);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int ck(int n) {
/* 404 */     return um(n);
/*     */   }
/*     */ 
/*     */   
/*     */   protected vk gqb(int errorcode) {
/* 409 */     return new vk(errorcode, null);
/*     */   }
/*     */   
/*     */   protected vk ku(int errorcode, Throwable throwable) {
/* 413 */     return new vk(errorcode, throwable);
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
/*     */   int xry(byte syncmode) throws vk {
/*     */     boolean sync;
/* 428 */     int bytesRead = uz(this.rp, 0, 3);
/*     */     
/* 430 */     if (bytesRead != 3) throw ku(260, null);
/*     */     
/* 432 */     int headerstring = this.rp[0] << 16 & 0xFF0000 | this.rp[1] << 8 & 0xFF00 | this.rp[2] << 0 & 0xFF;
/*     */ 
/*     */     
/*     */     do {
/* 436 */       headerstring <<= 8;
/*     */       
/* 438 */       if (uz(this.rp, 3, 1) != 1) {
/* 439 */         throw ku(260, null);
/*     */       }
/* 441 */       headerstring |= this.rp[3] & 0xFF;
/*     */       
/* 443 */       sync = wch(headerstring, syncmode, this.yry);
/*     */     }
/* 445 */     while (!sync);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 450 */     return headerstring;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean wch(int headerstring, int syncmode, int word) {
/* 455 */     boolean sync = false;
/*     */     
/* 457 */     if (syncmode == yv) {
/*     */ 
/*     */       
/* 460 */       sync = ((headerstring & 0xFFE00000) == -2097152);
/*     */     }
/*     */     else {
/*     */       
/* 464 */       sync = ((headerstring & 0xFFF80C00) == word && (((headerstring & 0xC0) == 192)) == this.bck);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 469 */     if (sync) {
/* 470 */       sync = ((headerstring >>> 10 & 0x3) != 3);
/*     */     }
/* 472 */     if (sync) {
/* 473 */       sync = ((headerstring >>> 17 & 0x3) != 0);
/*     */     }
/* 475 */     if (sync) {
/* 476 */       sync = ((headerstring >>> 19 & 0x3) != 1);
/*     */     }
/* 478 */     return sync;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   int lx(int bytesize) throws vk {
/* 487 */     int numread = 0;
/* 488 */     numread = gtc(this.fe, 0, bytesize);
/* 489 */     this.hbl = bytesize;
/* 490 */     this.wbr = -1;
/* 491 */     this.gnc = -1;
/* 492 */     return numread;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void mtb() throws vk {
/* 501 */     int b = 0;
/* 502 */     byte[] byteread = this.fe;
/* 503 */     int bytesize = this.hbl;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     int k;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 515 */     for (k = 0; k < bytesize; k += 4) {
/*     */       
/* 517 */       int convert = 0;
/* 518 */       byte b0 = 0;
/* 519 */       byte b1 = 0;
/* 520 */       byte b2 = 0;
/* 521 */       byte b3 = 0;
/* 522 */       b0 = byteread[k];
/* 523 */       if (k + 1 < bytesize) b1 = byteread[k + 1]; 
/* 524 */       if (k + 2 < bytesize) b2 = byteread[k + 2]; 
/* 525 */       if (k + 3 < bytesize) b3 = byteread[k + 3]; 
/* 526 */       this.lrz[b++] = b0 << 24 & 0xFF000000 | b1 << 16 & 0xFF0000 | b2 << 8 & 0xFF00 | b3 & 0xFF;
/*     */     } 
/* 528 */     this.wbr = 0;
/* 529 */     this.gnc = 0;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int um(int number_of_bits) {
/* 539 */     int returnvalue = 0;
/* 540 */     int sum = this.gnc + number_of_bits;
/*     */ 
/*     */ 
/*     */     
/* 544 */     if (this.wbr < 0) this.wbr = 0;
/*     */ 
/*     */     
/* 547 */     if (sum <= 32) {
/*     */ 
/*     */       
/* 550 */       returnvalue = this.lrz[this.wbr] >>> 32 - sum & this.ybc[number_of_bits];
/*     */       
/* 552 */       if ((this.gnc += number_of_bits) == 32) {
/*     */         
/* 554 */         this.gnc = 0;
/* 555 */         this.wbr++;
/*     */       } 
/* 557 */       return returnvalue;
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 564 */     int Right = this.lrz[this.wbr] & 0xFFFF;
/* 565 */     this.wbr++;
/* 566 */     int Left = this.lrz[this.wbr] & 0xFFFF0000;
/* 567 */     returnvalue = Right << 16 & 0xFFFF0000 | Left >>> 16 & 0xFFFF;
/*     */     
/* 569 */     returnvalue >>>= 48 - sum;
/* 570 */     returnvalue &= this.ybc[number_of_bits];
/* 571 */     this.gnc = sum - 32;
/* 572 */     return returnvalue;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void cw(int syncword0) {
/* 581 */     this.yry = syncword0 & 0xFFFFFF3F;
/* 582 */     this.bck = ((syncword0 & 0xC0) == 192);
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
/*     */   private int gtc(byte[] b, int offs, int len) throws vk {
/* 600 */     int nRead = 0;
/*     */     
/*     */     try {
/* 603 */       while (len > 0)
/*     */       {
/* 605 */         int bytesread = this.oly.read(b, offs, len);
/* 606 */         if (bytesread == -1) {
/*     */           
/* 608 */           while (len-- > 0)
/*     */           {
/* 610 */             b[offs++] = 0;
/*     */           }
/*     */           
/*     */           break;
/*     */         } 
/* 615 */         nRead += bytesread;
/* 616 */         offs += bytesread;
/* 617 */         len -= bytesread;
/*     */       }
/*     */     
/* 620 */     } catch (IOException ex) {
/*     */       
/* 622 */       throw ku(258, ex);
/*     */     } 
/* 624 */     return nRead;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private int uz(byte[] b, int offs, int len) throws vk {
/* 634 */     int totalBytesRead = 0;
/*     */     
/*     */     try {
/* 637 */       while (len > 0)
/*     */       {
/* 639 */         int bytesread = this.oly.read(b, offs, len);
/* 640 */         if (bytesread == -1) {
/*     */           break;
/*     */         }
/*     */         
/* 644 */         totalBytesRead += bytesread;
/* 645 */         offs += bytesread;
/* 646 */         len -= bytesread;
/*     */       }
/*     */     
/* 649 */     } catch (IOException ex) {
/*     */       
/* 651 */       throw ku(258, ex);
/*     */     } 
/* 653 */     return totalBytesRead;
/*     */   }
/*     */ }


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\we.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */