/*     */ import java.io.BufferedInputStream;
/*     */ import java.io.File;
/*     */ import java.io.FileInputStream;
/*     */ import java.io.IOException;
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
/*     */ public class tk
/*     */ {
/*     */   public static void main(String[] args) {
/*  38 */     tk test = new tk();
/*  39 */     if (args.length != 1) {
/*     */       
/*  41 */       test.nfb();
/*  42 */       System.exit(0);
/*     */     } else {
/*     */ 
/*     */       
/*     */       try {
/*     */         
/*  48 */         test.pvu(args[0]);
/*     */       }
/*  50 */       catch (Exception ex) {
/*     */         
/*  52 */         System.err.println(ex.getMessage());
/*  53 */         System.exit(0);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void pvu(String filename) throws ob, IOException {
/*  60 */     xvh lst = new xvh(this);
/*  61 */     nnk(new File(filename), lst);
/*     */   }
/*     */ 
/*     */   
/*     */   public void nfb() {
/*  66 */     System.out.println("Usage: jla <filename>");
/*  67 */     System.out.println("");
/*  68 */     System.out.println(" e.g. : java javazoom.jl.player.advanced.jlap localfile.mp3");
/*     */   }
/*     */ 
/*     */   
/*     */   public static roc nnk(File mp3, r listener) throws IOException, ob {
/*  73 */     return hxx(mp3, 0, 2147483647, listener);
/*     */   }
/*     */ 
/*     */   
/*     */   public static roc hxx(File mp3, int start, int end, r listener) throws IOException, ob {
/*  78 */     return cr(new BufferedInputStream(new FileInputStream(mp3)), start, end, listener);
/*     */   }
/*     */ 
/*     */   
/*     */   public static roc cr(InputStream is, int start, int end, r listener) throws ob {
/*  83 */     roc player = new roc(is);
/*  84 */     player.ibm(listener);
/*     */     
/*  86 */     (new tfp(player, start, end)).start();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 100 */     return player;
/*     */   }
/*     */   
/*     */   public class xvh extends r {
/*     */     public xvh(tk this$0) {}
/*     */     
/*     */     public void wmb(bt evt) {
/* 107 */       System.out.println("Play started from frame " + evt.qcj());
/*     */     }
/*     */ 
/*     */     
/*     */     public void hm(bt evt) {
/* 112 */       System.out.println("Play completed at frame " + evt.qcj());
/* 113 */       System.exit(0);
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\tk.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */