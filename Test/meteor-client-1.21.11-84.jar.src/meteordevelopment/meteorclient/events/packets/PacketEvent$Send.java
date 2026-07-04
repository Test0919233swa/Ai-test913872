/*    */ package meteordevelopment.meteorclient.events.packets;
/*    */ 
/*    */ import meteordevelopment.meteorclient.events.Cancellable;
/*    */ import net.minecraft.class_2535;
/*    */ import net.minecraft.class_2596;
/*    */ 
/*    */ public class Send extends Cancellable {
/*    */   public class_2596<?> packet;
/*    */   
/*    */   public class_2535 connection;
/*    */   
/*    */   public Send(class_2596<?> packet, class_2535 connection) {
/* 29 */     setCancelled(false);
/* 30 */     this.packet = packet;
/* 31 */     this.connection = connection;
/*    */   }
/*    */   
/*    */   public void sendSilently(class_2596<?> packet) {
/* 41 */     this.connection.method_52906(packet, null, true);
/*    */   }
/*    */ }


/* Location:              C:\Users\neonr\Downloads\meteor-client-1.21.11-84.jar!\meteordevelopment\meteorclient\events\packets\PacketEvent$Send.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */