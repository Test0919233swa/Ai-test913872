/*     */ import java.io.PrintWriter;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class th
/*     */   implements ci.kz
/*     */ {
/*     */   public static final int rm = 0;
/*     */   public static final int jyv = 1;
/*     */   public static final int tw = 2;
/*     */   public static final int fst = 7;
/*     */   public static final int xsk = 10;
/*     */   private PrintWriter gsb;
/*     */   private int dpq;
/*     */   
/*     */   public static th twz(int detail) {
/* 312 */     return new th(new PrintWriter(System.out, true), detail);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public th(PrintWriter writer, int detailLevel) {
/* 318 */     this.gsb = writer;
/* 319 */     this.dpq = detailLevel;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean huu(int detail) {
/* 325 */     return (this.dpq >= detail);
/*     */   }
/*     */ 
/*     */   
/*     */   public void converterUpdate(int updateID, int param1, int param2) {
/* 330 */     if (huu(2))
/*     */     {
/* 332 */       switch (updateID) {
/*     */ 
/*     */         
/*     */         case 2:
/* 336 */           if (param2 == 0) {
/* 337 */             param2 = 1;
/*     */           }
/* 339 */           this.gsb.println();
/* 340 */           this.gsb.println("Converted " + param2 + " frames in " + param1 + " ms (" + (param1 / param2) + " ms per frame.)");
/*     */           break;
/*     */       } 
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void parsedFrame(int frameNo, zb header) {
/* 348 */     if (frameNo == 0 && huu(2)) {
/*     */       
/* 350 */       String headerString = header.toString();
/* 351 */       this.gsb.println("File is a " + headerString);
/*     */     }
/* 353 */     else if (huu(10)) {
/*     */       
/* 355 */       String headerString = header.toString();
/* 356 */       this.gsb.println("Prased frame " + frameNo + ": " + headerString);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void readFrame(int frameNo, zb header) {
/* 362 */     if (frameNo == 0 && huu(2)) {
/*     */       
/* 364 */       String headerString = header.toString();
/* 365 */       this.gsb.println("File is a " + headerString);
/*     */     }
/* 367 */     else if (huu(10)) {
/*     */       
/* 369 */       String headerString = header.toString();
/* 370 */       this.gsb.println("Read frame " + frameNo + ": " + headerString);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void decodedFrame(int frameNo, zb header, qp o) {
/* 376 */     if (huu(10)) {
/*     */       
/* 378 */       String headerString = header.toString();
/* 379 */       this.gsb.println("Decoded frame " + frameNo + ": " + headerString);
/* 380 */       this.gsb.println("Output: " + o);
/*     */     }
/* 382 */     else if (huu(2)) {
/*     */       
/* 384 */       if (frameNo == 0) {
/*     */         
/* 386 */         this.gsb.print("Converting.");
/* 387 */         this.gsb.flush();
/*     */       } 
/*     */       
/* 390 */       if (frameNo % 10 == 0) {
/*     */         
/* 392 */         this.gsb.print('.');
/* 393 */         this.gsb.flush();
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean converterException(Throwable t) {
/* 400 */     if (this.dpq > 0) {
/*     */       
/* 402 */       t.printStackTrace(this.gsb);
/* 403 */       this.gsb.flush();
/*     */     } 
/* 405 */     return false;
/*     */   }
/*     */ }


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\th.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */