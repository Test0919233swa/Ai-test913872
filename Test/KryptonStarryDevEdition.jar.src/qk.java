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
/*    */ public final class qk
/*    */ {
/* 32 */   private static short vti = -32763;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/* 40 */   private short swsf = -1;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void bdd(int bitstring, int length) {
/* 48 */     int bitmask = 1 << length - 1;
/*    */     do {
/* 50 */       if (((((this.swsf & 0x8000) == 0) ? 1 : 0) ^ (((bitstring & bitmask) == 0) ? 1 : 0)) != 0)
/*    */       
/* 52 */       { this.swsf = (short)(this.swsf << 1);
/* 53 */         this.swsf = (short)(this.swsf ^ vti); }
/*    */       else
/*    */       
/* 56 */       { this.swsf = (short)(this.swsf << 1); } 
/* 57 */     } while ((bitmask >>>= 1) != 0);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public short uwt() {
/* 66 */     short sum = this.swsf;
/* 67 */     this.swsf = -1;
/* 68 */     return sum;
/*    */   }
/*    */ }


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\qk.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */