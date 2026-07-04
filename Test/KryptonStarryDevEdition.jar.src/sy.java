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
/*    */ class sy
/*    */ {
/*    */   public kwg.glg gad;
/*    */   public hyu.jp adx;
/*    */   
/*    */   public sy(hyu paramhyu) {
/* 68 */     this.gad = new kwg.glg(paramhyu);
/* 69 */     this.adx = new hyu.jp(paramhyu);
/* 70 */     this.gad.iqh = kwg.ls("fmt ");
/* 71 */     this.gad.icw = 16;
/*    */   }
/*    */ 
/*    */   
/*    */   public int vtv() {
/* 76 */     boolean ret = (this.gad.iqh == kwg.ls("fmt ") && (this.adx.ujs == 1 || this.adx.ujs == 2) && this.adx.kf == this.adx.ujs * this.adx.inx * this.adx.zk / 8 && this.adx.ply == this.adx.ujs * this.adx.zk / 8);
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 86 */     if (ret == true) return 1; 
/* 87 */     return 0;
/*    */   }
/*    */ }


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\sy.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */