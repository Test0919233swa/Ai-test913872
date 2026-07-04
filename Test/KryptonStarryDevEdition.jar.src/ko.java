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
/*     */ public class ko
/*     */ {
/*     */   public static void main(String[] args) {
/*  49 */     long start = System.currentTimeMillis();
/*  50 */     int argc = args.length + 1;
/*  51 */     String[] argv = new String[argc];
/*  52 */     argv[0] = "jlc";
/*  53 */     for (int i = 0; i < args.length; i++) {
/*  54 */       argv[i + 1] = args[i];
/*     */     }
/*  56 */     l ma = new l();
/*  57 */     if (!ma.zdd(argv)) {
/*  58 */       System.exit(1);
/*     */     }
/*  60 */     ci conv = new ci();
/*     */     
/*  62 */     int detail = ma.hew ? ma.hri : 0;
/*     */ 
/*     */ 
/*     */     
/*  66 */     ci.kz listener = new ci.th(new PrintWriter(System.out, true), detail);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/*  72 */       conv.hig(ma.uwe, ma.vw, listener);
/*     */     }
/*  74 */     catch (ob ex) {
/*     */       
/*  76 */       System.err.println("Convertion failure: " + ex);
/*     */     } 
/*     */     
/*  79 */     System.exit(0);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   static class l
/*     */   {
/*     */     public int nob;
/*     */ 
/*     */     
/*     */     public int tdh;
/*     */ 
/*     */     
/*     */     public boolean xca;
/*     */     
/*     */     public float vsi;
/*     */     
/*     */     public String vw;
/*     */     
/*     */     public String uwe;
/*     */     
/*     */     public boolean hew;
/*     */     
/* 102 */     public int hri = 3;
/*     */ 
/*     */     
/*     */     public l() {
/* 106 */       this.nob = 0;
/* 107 */       this.xca = false;
/* 108 */       this.vsi = 32768.0F;
/*     */       
/* 110 */       this.hew = false;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public boolean zdd(String[] argv) {
/* 120 */       this.uwe = null;
/*     */       
/* 122 */       qk[] crc = new qk[1];
/*     */       
/* 124 */       int argc = argv.length;
/*     */ 
/*     */       
/* 127 */       this.hew = false;
/* 128 */       this.tdh = 0;
/* 129 */       this.vw = "";
/* 130 */       if (argc < 2 || argv[1].equals("-h")) {
/* 131 */         return uhv();
/*     */       }
/* 133 */       int i = 1;
/* 134 */       while (i < argc) {
/*     */ 
/*     */         
/* 137 */         if (argv[i].charAt(0) == '-') {
/*     */           
/* 139 */           if (argv[i].startsWith("-v")) {
/*     */             
/* 141 */             this.hew = true;
/* 142 */             if (argv[i].length() > 2) {
/*     */               
/*     */               try {
/*     */                 
/* 146 */                 String level = argv[i].substring(2);
/* 147 */                 this.hri = Integer.parseInt(level);
/*     */               }
/* 149 */               catch (NumberFormatException ex) {
/*     */                 
/* 151 */                 System.err.println("Invalid verbose level. Using default.");
/*     */               } 
/*     */             }
/* 154 */             System.out.println("Verbose Activated (level " + this.hri + ")");
/*     */ 
/*     */           
/*     */           }
/* 158 */           else if (argv[i].equals("-p")) {
/*     */             
/* 160 */             if (++i == argc) {
/*     */               
/* 162 */               System.out.println("Please specify an output filename after the -p option!");
/* 163 */               System.exit(1);
/*     */             } 
/*     */             
/* 166 */             this.vw = argv[i];
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           }
/*     */           else {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 178 */             return uhv();
/*     */           } 
/*     */         } else {
/*     */           
/* 182 */           this.uwe = argv[i];
/* 183 */           System.out.println("FileName = " + argv[i]);
/* 184 */           if (this.uwe == null) return uhv(); 
/*     */         } 
/* 186 */         i++;
/*     */       } 
/* 188 */       if (this.uwe == null) {
/* 189 */         return uhv();
/*     */       }
/* 191 */       return true;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public boolean uhv() {
/* 200 */       System.out.println("JavaLayer Converter :");
/* 201 */       System.out.println("  -v[x]         verbose mode. ");
/* 202 */       System.out.println("                default = 2");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 209 */       System.out.println("  -p name    output as a PCM wave file");
/* 210 */       System.out.println("");
/* 211 */       System.out.println("  More info on http://www.javazoom.net");
/*     */       
/* 213 */       return false;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\ko.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */