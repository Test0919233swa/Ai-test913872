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
/*    */ class jp
/*    */ {
/* 37 */   public short lx = 0;
/* 38 */   public short ujs = 0;
/* 39 */   public int inx = 0;
/* 40 */   public int kf = 0;
/* 41 */   public short ply = 0;
/* 42 */   public short zk = 0;
/*    */ 
/*    */   
/*    */   public jp(hyu paramhyu) {
/* 46 */     this.lx = 1;
/* 47 */     lmw(44100, (short)16, (short)1);
/*    */   }
/*    */ 
/*    */   
/*    */   public void lmw(int NewSamplingRate, short NewBitsPerSample, short NewNumChannels) {
/* 52 */     this.inx = NewSamplingRate;
/* 53 */     this.ujs = NewNumChannels;
/* 54 */     this.zk = NewBitsPerSample;
/* 55 */     this.kf = this.ujs * this.inx * this.zk / 8;
/* 56 */     this.ply = (short)(this.ujs * this.zk / 8);
/*    */   }
/*    */ }


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\jp.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */