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
/*    */ public class ae
/*    */   extends ob
/*    */   implements xs
/*    */ {
/* 32 */   private int tt = 512;
/*    */ 
/*    */   
/*    */   public ae(String msg, Throwable t) {
/* 36 */     super(msg, t);
/*    */   }
/*    */ 
/*    */   
/*    */   public ae(int errorcode, Throwable t) {
/* 41 */     this(utq(errorcode), t);
/* 42 */     this.tt = errorcode;
/*    */   }
/*    */ 
/*    */   
/*    */   public int wa() {
/* 47 */     return this.tt;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static String utq(int errorcode) {
/* 56 */     return "Decoder errorcode " + Integer.toHexString(errorcode);
/*    */   }
/*    */ }


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\ae.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */