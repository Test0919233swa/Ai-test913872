/*    */ import java.io.IOException;
/*    */ import java.io.InputStream;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class vc
/*    */   implements hw
/*    */ {
/*    */   private final InputStream gda;
/*    */   
/*    */   public vc(InputStream in) {
/* 41 */     if (in == null) {
/* 42 */       throw new NullPointerException("in");
/*    */     }
/* 44 */     this.gda = in;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public int read(byte[] b, int offs, int len) throws IOException {
/* 50 */     int read = this.gda.read(b, offs, len);
/* 51 */     return read;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean willReadBlock() {
/* 56 */     return true;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean isSeekable() {
/* 63 */     return false;
/*    */   }
/*    */ 
/*    */   
/*    */   public long tell() {
/* 68 */     return -1L;
/*    */   }
/*    */ 
/*    */   
/*    */   public long seek(long to) {
/* 73 */     return -1L;
/*    */   }
/*    */ 
/*    */   
/*    */   public long length() {
/* 78 */     return -1L;
/*    */   }
/*    */ }


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\vc.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */