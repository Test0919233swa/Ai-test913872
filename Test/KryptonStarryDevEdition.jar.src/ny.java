/*     */ import java.io.BufferedInputStream;
/*     */ import java.io.FileInputStream;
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
/*     */ public class ny
/*     */ {
/*  42 */   private String nw = null;
/*     */   
/*     */   private boolean uzk = false;
/*     */   
/*     */   public static void main(String[] args) {
/*  47 */     int retval = 0;
/*     */     
/*     */     try {
/*  50 */       ny player = dlv(args);
/*  51 */       if (player != null) {
/*  52 */         player.tc();
/*     */       }
/*  54 */     } catch (Exception ex) {
/*     */       
/*  56 */       System.err.println(ex);
/*  57 */       ex.printStackTrace(System.err);
/*  58 */       retval = 1;
/*     */     } 
/*  60 */     System.exit(retval);
/*     */   }
/*     */ 
/*     */   
/*     */   public static ny dlv(String[] args) {
/*  65 */     ny player = new ny();
/*  66 */     if (!player.nww(args))
/*  67 */       player = null; 
/*  68 */     return player;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private ny() {}
/*     */ 
/*     */   
/*     */   public ny(String filename) {
/*  77 */     eur(filename);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void eur(String filename) {
/*  82 */     this.nw = filename;
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean nww(String[] args) {
/*  87 */     boolean parsed = false;
/*  88 */     if (args.length == 1) {
/*     */       
/*  90 */       eur(args[0]);
/*  91 */       parsed = true;
/*  92 */       this.uzk = false;
/*     */     }
/*  94 */     else if (args.length == 2) {
/*     */       
/*  96 */       if (!args[0].equals("-url"))
/*     */       {
/*  98 */         mlu();
/*     */       }
/*     */       else
/*     */       {
/* 102 */         eur(args[1]);
/* 103 */         parsed = true;
/* 104 */         this.uzk = true;
/*     */       }
/*     */     
/*     */     } else {
/*     */       
/* 109 */       mlu();
/*     */     } 
/* 111 */     return parsed;
/*     */   }
/*     */ 
/*     */   
/*     */   public void mlu() {
/* 116 */     System.out.println("Usage: jlp [-url] <filename>");
/* 117 */     System.out.println("");
/* 118 */     System.out.println(" e.g. : java javazoom.jl.player.jlp localfile.mp3");
/* 119 */     System.out.println("        java javazoom.jl.player.jlp -url http://www.server.com/remotefile.mp3");
/* 120 */     System.out.println("        java javazoom.jl.player.jlp -url http://www.shoutcastserver.com:8000");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void tc() throws ob {
/*     */     try {
/* 128 */       System.out.println("playing " + this.nw + "...");
/* 129 */       InputStream in = null;
/* 130 */       if (this.uzk == true) { in = tkh(); }
/* 131 */       else { in = hv(); }
/* 132 */        mcq dev = wj();
/* 133 */       wd player = new wd(in, dev);
/* 134 */       player.xho();
/*     */     }
/* 136 */     catch (IOException ex) {
/*     */       
/* 138 */       throw new ob("Problem playing file " + this.nw, ex);
/*     */     }
/* 140 */     catch (Exception ex) {
/*     */       
/* 142 */       throw new ob("Problem playing file " + this.nw, ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected InputStream tkh() throws Exception {
/* 153 */     URL url = new URL(this.nw);
/* 154 */     InputStream fin = url.openStream();
/* 155 */     BufferedInputStream bin = new BufferedInputStream(fin);
/* 156 */     return bin;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected InputStream hv() throws IOException {
/* 165 */     FileInputStream fin = new FileInputStream(this.nw);
/* 166 */     BufferedInputStream bin = new BufferedInputStream(fin);
/* 167 */     return bin;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected mcq wj() throws ob {
/* 173 */     return ws.igh().createAudioDevice();
/*     */   }
/*     */ }


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\ny.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */