/*     */ import java.applet.Applet;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.net.URL;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class cx
/*     */   extends Applet
/*     */   implements Runnable
/*     */ {
/*     */   public static final String eu = "audioURL";
/*  45 */   private wd hsj = null;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  50 */   private Thread jak = null;
/*     */   
/*  52 */   private String fvc = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected mcq zi() throws ob {
/*  64 */     return ws.igh().createAudioDevice();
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
/*     */   protected InputStream dzw() {
/*  76 */     InputStream in = null;
/*     */ 
/*     */     
/*     */     try {
/*  80 */       URL url = trq();
/*  81 */       if (url != null) {
/*  82 */         in = url.openStream();
/*     */       }
/*  84 */     } catch (IOException ex) {
/*     */       
/*  86 */       System.err.println(ex);
/*     */     } 
/*  88 */     return in;
/*     */   }
/*     */ 
/*     */   
/*     */   protected String dq() {
/*  93 */     String urlString = this.fvc;
/*  94 */     if (urlString == null)
/*     */     {
/*  96 */       urlString = getParameter("audioURL");
/*     */     }
/*  98 */     return urlString;
/*     */   }
/*     */ 
/*     */   
/*     */   protected URL trq() {
/* 103 */     String urlString = dq();
/* 104 */     URL url = null;
/* 105 */     if (urlString != null) {
/*     */       
/*     */       try {
/*     */         
/* 109 */         url = new URL(getDocumentBase(), urlString);
/*     */       }
/* 111 */       catch (Exception ex) {
/*     */         
/* 113 */         System.err.println(ex);
/*     */       } 
/*     */     }
/* 116 */     return url;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void cn(String name) {
/* 124 */     this.fvc = name;
/*     */   }
/*     */ 
/*     */   
/*     */   public String ue() {
/* 129 */     return this.fvc;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void xa() throws ob {
/* 138 */     if (this.hsj != null) {
/*     */       
/* 140 */       this.hsj.tjv();
/* 141 */       this.hsj = null;
/* 142 */       this.jak = null;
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
/*     */   protected void pj(InputStream in, mcq dev) throws ob {
/* 159 */     xa();
/*     */     
/* 161 */     if (in != null && dev != null) {
/*     */       
/* 163 */       this.hsj = new wd(in, dev);
/* 164 */       this.jak = mt();
/* 165 */       this.jak.start();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected Thread mt() {
/* 175 */     return new Thread(this, "Audio player thread");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void init() {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void start() {
/* 191 */     String name = dq();
/*     */     
/*     */     try {
/* 194 */       InputStream in = dzw();
/* 195 */       mcq dev = zi();
/* 196 */       pj(in, dev);
/*     */     }
/* 198 */     catch (ob ex) {
/*     */       
/* 200 */       synchronized (System.err) {
/*     */         
/* 202 */         System.err.println("Unable to play " + name);
/* 203 */         ex.printStackTrace(System.err);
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
/*     */   public void stop() {
/*     */     try {
/* 216 */       xa();
/*     */     }
/* 218 */     catch (ob ex) {
/*     */       
/* 220 */       System.err.println(ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void destroy() {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void run() {
/* 234 */     if (this.hsj != null)
/*     */       
/*     */       try {
/*     */         
/* 238 */         this.hsj.xho();
/*     */       }
/* 240 */       catch (ob ex) {
/*     */         
/* 242 */         System.err.println("Problem playing audio: " + ex);
/*     */       }  
/*     */   }
/*     */ }


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\cx.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */