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
/*    */ 
/*    */ public class vk
/*    */   extends ob
/*    */   implements fd
/*    */ {
/* 43 */   private int tt = 256;
/*    */ 
/*    */   
/*    */   public vk(String msg, Throwable t) {
/* 47 */     super(msg, t);
/*    */   }
/*    */ 
/*    */   
/*    */   public vk(int errorcode, Throwable t) {
/* 52 */     this(bjd(errorcode), t);
/* 53 */     this.tt = errorcode;
/*    */   }
/*    */ 
/*    */   
/*    */   public int zjy() {
/* 58 */     return this.tt;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static String bjd(int errorcode) {
/* 67 */     return "Bitstream errorcode " + Integer.toHexString(errorcode);
/*    */   }
/*    */ }


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\vk.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */