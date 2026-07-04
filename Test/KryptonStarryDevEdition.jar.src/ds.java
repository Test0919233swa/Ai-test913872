/*     */ import javax.sound.sampled.AudioFormat;
/*     */ import javax.sound.sampled.AudioSystem;
/*     */ import javax.sound.sampled.DataLine;
/*     */ import javax.sound.sampled.Line;
/*     */ import javax.sound.sampled.LineUnavailableException;
/*     */ import javax.sound.sampled.SourceDataLine;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ds
/*     */   extends ye
/*     */ {
/*  46 */   private SourceDataLine ei = null;
/*     */   
/*  48 */   private AudioFormat mpi = null;
/*     */   
/*  50 */   private byte[] joo = new byte[4096];
/*     */ 
/*     */   
/*     */   protected void cva(AudioFormat fmt0) {
/*  54 */     this.mpi = fmt0;
/*     */   }
/*     */ 
/*     */   
/*     */   protected AudioFormat vmb() {
/*  59 */     if (this.mpi == null) {
/*     */       
/*  61 */       uc decoder = getDecoder();
/*  62 */       this.mpi = new AudioFormat(decoder.adi(), 16, decoder.kp(), true, false);
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  68 */     return this.mpi;
/*     */   }
/*     */ 
/*     */   
/*     */   protected DataLine.Info mmp() {
/*  73 */     AudioFormat fmt = vmb();
/*     */     
/*  75 */     DataLine.Info info = new DataLine.Info(SourceDataLine.class, fmt);
/*  76 */     return info;
/*     */   }
/*     */ 
/*     */   
/*     */   public void lkf(AudioFormat fmt) throws ob {
/*  81 */     if (!isOpen()) {
/*     */       
/*  83 */       cva(fmt);
/*  84 */       openImpl();
/*  85 */       setOpen(true);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void openImpl() throws ob {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void tru() throws ob {
/*  98 */     Throwable t = null;
/*     */     
/*     */     try {
/* 101 */       Line line = AudioSystem.getLine(mmp());
/* 102 */       if (line instanceof SourceDataLine)
/*     */       {
/* 104 */         this.ei = (SourceDataLine)line;
/*     */         
/* 106 */         this.ei.open(this.mpi);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 113 */         this.ei.start();
/*     */       }
/*     */     
/* 116 */     } catch (RuntimeException ex) {
/*     */       
/* 118 */       t = ex;
/*     */     }
/* 120 */     catch (LinkageError ex) {
/*     */       
/* 122 */       t = ex;
/*     */     }
/* 124 */     catch (LineUnavailableException ex) {
/*     */       
/* 126 */       t = ex;
/*     */     } 
/* 128 */     if (this.ei == null) throw new ob("cannot obtain source audio line", t);
/*     */   
/*     */   }
/*     */   
/*     */   public int pul(AudioFormat fmt, int time) {
/* 133 */     return (int)((time * fmt.getSampleRate() * fmt.getChannels() * fmt.getSampleSizeInBits()) / 8000.0D);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void closeImpl() {
/* 138 */     if (this.ei != null)
/*     */     {
/* 140 */       this.ei.close();
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void writeImpl(short[] samples, int offs, int len) throws ob {
/* 147 */     if (this.ei == null) {
/* 148 */       tru();
/*     */     }
/* 150 */     byte[] b = pmqa(samples, offs, len);
/* 151 */     this.ei.write(b, 0, len * 2);
/*     */   }
/*     */ 
/*     */   
/*     */   protected byte[] gqr(int length) {
/* 156 */     if (this.joo.length < length)
/*     */     {
/* 158 */       this.joo = new byte[length + 1024];
/*     */     }
/* 160 */     return this.joo;
/*     */   }
/*     */ 
/*     */   
/*     */   protected byte[] pmqa(short[] samples, int offs, int len) {
/* 165 */     byte[] b = gqr(len * 2);
/* 166 */     int idx = 0;
/*     */     
/* 168 */     while (len-- > 0) {
/*     */       
/* 170 */       short s = samples[offs++];
/* 171 */       b[idx++] = (byte)s;
/* 172 */       b[idx++] = (byte)(s >>> 8);
/*     */     } 
/* 174 */     return b;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void flushImpl() {
/* 179 */     if (this.ei != null)
/*     */     {
/* 181 */       this.ei.drain();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public int getPosition() {
/* 187 */     int pos = 0;
/* 188 */     if (this.ei != null)
/*     */     {
/* 190 */       pos = (int)(this.ei.getMicrosecondPosition() / 1000L);
/*     */     }
/* 192 */     return pos;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void ujt() throws ob {
/*     */     try {
/* 203 */       lkf(new AudioFormat(22050.0F, 16, 1, true, false));
/* 204 */       short[] data = new short[2205];
/* 205 */       write(data, 0, data.length);
/* 206 */       flush();
/* 207 */       close();
/*     */     }
/* 209 */     catch (RuntimeException ex) {
/*     */       
/* 211 */       throw new ob("Device test failed: " + ex);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\ds.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */