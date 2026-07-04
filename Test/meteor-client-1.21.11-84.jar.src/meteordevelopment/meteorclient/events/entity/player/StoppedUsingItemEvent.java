/*    */ package meteordevelopment.meteorclient.events.entity.player;
/*    */ 
/*    */ import net.minecraft.class_1799;
/*    */ 
/*    */ public class StoppedUsingItemEvent {
/* 11 */   private static final StoppedUsingItemEvent INSTANCE = new StoppedUsingItemEvent();
/*    */   
/*    */   public class_1799 itemStack;
/*    */   
/*    */   public static StoppedUsingItemEvent get(class_1799 itemStack) {
/* 16 */     INSTANCE.itemStack = itemStack;
/* 17 */     return INSTANCE;
/*    */   }
/*    */ }


/* Location:              C:\Users\neonr\Downloads\meteor-client-1.21.11-84.jar!\meteordevelopment\meteorclient\events\entity\player\StoppedUsingItemEvent.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */