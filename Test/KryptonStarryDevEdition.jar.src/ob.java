/*    */ import java.io.PrintStream;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ob
/*    */   extends Exception
/*    */ {
/*    */   private Throwable buk;
/*    */   
/*    */   public ob() {}
/*    */   
/*    */   public ob(String msg) {
/* 47 */     super(msg);
/*    */   }
/*    */ 
/*    */   
/*    */   public ob(String msg, Throwable t) {
/* 52 */     super(msg);
/* 53 */     this.buk = t;
/*    */   }
/*    */ 
/*    */   
/*    */   public Throwable getException() {
/* 58 */     return this.buk;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void printStackTrace() {
/* 64 */     printStackTrace(System.err);
/*    */   }
/*    */ 
/*    */   
/*    */   public void printStackTrace(PrintStream ps) {
/* 69 */     if (this.buk == null) {
/*    */       
/* 71 */       super.printStackTrace(ps);
/*    */     }
/*    */     else {
/*    */       
/* 75 */       this.buk.printStackTrace();
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\ob.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */