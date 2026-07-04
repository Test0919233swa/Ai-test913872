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
/*    */ public class eo
/*    */   extends j
/*    */ {
/*    */   private boolean uwo = false;
/*    */   private static final String wg = "javazoom.jl.player.JavaSoundAudioDevice";
/*    */   
/*    */   public synchronized mcq createAudioDevice() throws ob {
/* 40 */     if (!this.uwo) {
/*    */       
/* 42 */       hvr();
/* 43 */       this.uwo = true;
/*    */     } 
/*    */ 
/*    */     
/*    */     try {
/* 48 */       return zby();
/*    */     }
/* 50 */     catch (Exception ex) {
/*    */       
/* 52 */       throw new ob("unable to create JavaSound device: " + ex);
/*    */     }
/* 54 */     catch (LinkageError ex) {
/*    */       
/* 56 */       throw new ob("unable to create JavaSound device: " + ex);
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected ds zby() throws ob {
/* 63 */     ClassLoader loader = getClass().getClassLoader();
/*    */     
/*    */     try {
/* 66 */       ds dev = (ds)instantiate(loader, "javazoom.jl.player.JavaSoundAudioDevice");
/* 67 */       return dev;
/*    */     }
/* 69 */     catch (Exception ex) {
/*    */       
/* 71 */       throw new ob("Cannot create JavaSound device", ex);
/*    */     }
/* 73 */     catch (LinkageError ex) {
/*    */       
/* 75 */       throw new ob("Cannot create JavaSound device", ex);
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void hvr() throws ob {
/* 82 */     ds dev = zby();
/* 83 */     dev.ujt();
/*    */   }
/*    */ }


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\eo.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */