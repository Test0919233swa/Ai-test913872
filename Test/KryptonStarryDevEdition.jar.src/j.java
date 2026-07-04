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
/*    */ 
/*    */ 
/*    */ 
/*    */ public abstract class j
/*    */ {
/*    */   public abstract mcq createAudioDevice() throws ob;
/*    */   
/*    */   protected mcq instantiate(ClassLoader loader, String name) throws ClassNotFoundException, IllegalAccessException, InstantiationException {
/* 70 */     mcq dev = null;
/*    */     
/* 72 */     Class<?> cls = null;
/* 73 */     if (loader == null) {
/*    */       
/* 75 */       cls = Class.forName(name);
/*    */     }
/*    */     else {
/*    */       
/* 79 */       cls = loader.loadClass(name);
/*    */     } 
/*    */     
/* 82 */     Object o = cls.newInstance();
/* 83 */     dev = (mcq)o;
/*    */     
/* 85 */     return dev;
/*    */   }
/*    */ }


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\j.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */