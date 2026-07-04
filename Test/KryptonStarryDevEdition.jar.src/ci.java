/*     */ import java.io.BufferedInputStream;
/*     */ import java.io.File;
/*     */ import java.io.FileInputStream;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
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
/*     */ public class ci
/*     */ {
/*     */   public synchronized void kuv(String sourceName, String destName) throws ob {
/*  59 */     tq(sourceName, destName, null, null);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public synchronized void hig(String sourceName, String destName, kz progressListener) throws ob {
/*  66 */     tq(sourceName, destName, progressListener, null);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void tq(String sourceName, String destName, kz progressListener, uc.ud decoderParams) throws ob {
/*  74 */     if (destName.length() == 0)
/*  75 */       destName = null; 
/*     */     try {
/*  77 */       InputStream in = khh(sourceName);
/*  78 */       zkh(in, destName, progressListener, decoderParams);
/*  79 */       in.close();
/*  80 */     } catch (IOException ioe) {
/*  81 */       throw new ob(ioe.getLocalizedMessage(), ioe);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public synchronized void zkh(InputStream sourceStream, String destName, kz progressListener, uc.ud decoderParams) throws ob {
/*  89 */     if (progressListener == null) {
/*  90 */       progressListener = th.twz(0);
/*     */     }
/*     */     try {
/*  93 */       if (!(sourceStream instanceof BufferedInputStream))
/*  94 */         sourceStream = new BufferedInputStream(sourceStream); 
/*  95 */       int frameCount = -1;
/*  96 */       if (sourceStream.markSupported()) {
/*  97 */         sourceStream.mark(-1);
/*  98 */         frameCount = amg(sourceStream);
/*  99 */         sourceStream.reset();
/*     */       } 
/* 101 */       progressListener.converterUpdate(1, frameCount, 0);
/*     */ 
/*     */       
/* 104 */       qp output = null;
/* 105 */       uc decoder = new uc(decoderParams);
/* 106 */       we stream = new we(sourceStream);
/*     */       
/* 108 */       if (frameCount == -1) {
/* 109 */         frameCount = Integer.MAX_VALUE;
/*     */       }
/* 111 */       int frame = 0;
/* 112 */       long startTime = System.currentTimeMillis();
/*     */ 
/*     */       
/*     */       try {
/* 116 */         for (; frame < frameCount; frame++)
/*     */         {
/*     */           try
/*     */           {
/* 120 */             zb header = stream.lno();
/* 121 */             if (header == null) {
/*     */               break;
/*     */             }
/* 124 */             progressListener.readFrame(frame, header);
/*     */             
/* 126 */             if (output == null) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */               
/* 132 */               int channels = (header.pol() == 3) ? 1 : 2;
/* 133 */               int freq = header.thk();
/* 134 */               output = new sg(channels, freq, destName);
/* 135 */               decoder.bjv(output);
/*     */             } 
/*     */             
/* 138 */             qp decoderOutput = decoder.vey(header, stream);
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 143 */             if (decoderOutput != output) {
/* 144 */               throw new InternalError("Output buffers are different.");
/*     */             }
/*     */             
/* 147 */             progressListener.decodedFrame(frame, header, output);
/*     */             
/* 149 */             stream.web();
/*     */           
/*     */           }
/* 152 */           catch (Exception ex)
/*     */           {
/* 154 */             boolean stop = !progressListener.converterException(ex);
/*     */             
/* 156 */             if (stop)
/*     */             {
/* 158 */               throw new ob(ex.getLocalizedMessage(), ex);
/*     */             }
/*     */           }
/*     */         
/*     */         }
/*     */       
/*     */       }
/*     */       finally {
/*     */         
/* 167 */         if (output != null) {
/* 168 */           output.close();
/*     */         }
/*     */       } 
/* 171 */       int time = (int)(System.currentTimeMillis() - startTime);
/* 172 */       progressListener.converterUpdate(2, time, frame);
/*     */     
/*     */     }
/* 175 */     catch (IOException ex) {
/*     */       
/* 177 */       throw new ob(ex.getLocalizedMessage(), ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected int amg(InputStream in) {
/* 184 */     return -1;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected InputStream khh(String fileName) throws IOException {
/* 192 */     File file = new File(fileName);
/* 193 */     InputStream fileIn = new FileInputStream(file);
/* 194 */     BufferedInputStream bufIn = new BufferedInputStream(fileIn);
/*     */     
/* 196 */     return bufIn;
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
/*     */   public static class th
/*     */     implements kz
/*     */   {
/*     */     public static final int rm = 0;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public static final int jyv = 1;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public static final int tw = 2;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public static final int fst = 7;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public static final int xsk = 10;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     private PrintWriter gsb;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     private int dpq;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public static th twz(int detail) {
/* 312 */       return new th(new PrintWriter(System.out, true), detail);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public th(PrintWriter writer, int detailLevel) {
/* 318 */       this.gsb = writer;
/* 319 */       this.dpq = detailLevel;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public boolean huu(int detail) {
/* 325 */       return (this.dpq >= detail);
/*     */     }
/*     */ 
/*     */     
/*     */     public void converterUpdate(int updateID, int param1, int param2) {
/* 330 */       if (huu(2))
/*     */       {
/* 332 */         switch (updateID) {
/*     */ 
/*     */           
/*     */           case 2:
/* 336 */             if (param2 == 0) {
/* 337 */               param2 = 1;
/*     */             }
/* 339 */             this.gsb.println();
/* 340 */             this.gsb.println("Converted " + param2 + " frames in " + param1 + " ms (" + (param1 / param2) + " ms per frame.)");
/*     */             break;
/*     */         } 
/*     */       }
/*     */     }
/*     */ 
/*     */     
/*     */     public void parsedFrame(int frameNo, zb header) {
/* 348 */       if (frameNo == 0 && huu(2)) {
/*     */         
/* 350 */         String headerString = header.toString();
/* 351 */         this.gsb.println("File is a " + headerString);
/*     */       }
/* 353 */       else if (huu(10)) {
/*     */         
/* 355 */         String headerString = header.toString();
/* 356 */         this.gsb.println("Prased frame " + frameNo + ": " + headerString);
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/*     */     public void readFrame(int frameNo, zb header) {
/* 362 */       if (frameNo == 0 && huu(2)) {
/*     */         
/* 364 */         String headerString = header.toString();
/* 365 */         this.gsb.println("File is a " + headerString);
/*     */       }
/* 367 */       else if (huu(10)) {
/*     */         
/* 369 */         String headerString = header.toString();
/* 370 */         this.gsb.println("Read frame " + frameNo + ": " + headerString);
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/*     */     public void decodedFrame(int frameNo, zb header, qp o) {
/* 376 */       if (huu(10)) {
/*     */         
/* 378 */         String headerString = header.toString();
/* 379 */         this.gsb.println("Decoded frame " + frameNo + ": " + headerString);
/* 380 */         this.gsb.println("Output: " + o);
/*     */       }
/* 382 */       else if (huu(2)) {
/*     */         
/* 384 */         if (frameNo == 0) {
/*     */           
/* 386 */           this.gsb.print("Converting.");
/* 387 */           this.gsb.flush();
/*     */         } 
/*     */         
/* 390 */         if (frameNo % 10 == 0) {
/*     */           
/* 392 */           this.gsb.print('.');
/* 393 */           this.gsb.flush();
/*     */         } 
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean converterException(Throwable t) {
/* 400 */       if (this.dpq > 0) {
/*     */         
/* 402 */         t.printStackTrace(this.gsb);
/* 403 */         this.gsb.flush();
/*     */       } 
/* 405 */       return false;
/*     */     }
/*     */   }
/*     */   
/*     */   public static interface kz {
/*     */     public static final int UPDATE_FRAME_COUNT = 1;
/*     */     public static final int UPDATE_CONVERT_COMPLETE = 2;
/*     */     
/*     */     void converterUpdate(int param1Int1, int param1Int2, int param1Int3);
/*     */     
/*     */     void parsedFrame(int param1Int, zb param1zb);
/*     */     
/*     */     void readFrame(int param1Int, zb param1zb);
/*     */     
/*     */     void decodedFrame(int param1Int, zb param1zb, qp param1qp);
/*     */     
/*     */     boolean converterException(Throwable param1Throwable);
/*     */   }
/*     */ }


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\ci.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */