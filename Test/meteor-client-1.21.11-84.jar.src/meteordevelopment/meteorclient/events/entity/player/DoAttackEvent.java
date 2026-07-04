/*    */ package meteordevelopment.meteorclient.events.entity.player;
/*    */ 
/*    */ import meteordevelopment.meteorclient.events.Cancellable;
/*    */ 
/*    */ public class DoAttackEvent extends Cancellable {
/* 11 */   private static final DoAttackEvent INSTANCE = new DoAttackEvent();
/*    */   
/*    */   public static DoAttackEvent get() {
/* 14 */     return INSTANCE;
/*    */   }
/*    */ }


/* Location:              C:\Users\neonr\Downloads\meteor-client-1.21.11-84.jar!\meteordevelopment\meteorclient\events\entity\player\DoAttackEvent.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */