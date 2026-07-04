/*    */ package meteordevelopment.meteorclient.mixin;
/*    */ 
/*    */ import meteordevelopment.meteorclient.MeteorClient;
/*    */ import meteordevelopment.meteorclient.utils.misc.FakeClientPlayer;
/*    */ import net.minecraft.class_640;
/*    */ import net.minecraft.class_742;
/*    */ import org.spongepowered.asm.mixin.Mixin;
/*    */ import org.spongepowered.asm.mixin.injection.At;
/*    */ import org.spongepowered.asm.mixin.injection.Inject;
/*    */ import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
/*    */ 
/*    */ @Mixin({class_742.class})
/*    */ public abstract class AbstractClientPlayerEntityMixin {
/*    */   @Inject(method = {"method_3123"}, at = {@At("HEAD")}, cancellable = true)
/*    */   private void onGetPlayerListEntry(CallbackInfoReturnable<class_640> info) {
/* 24 */     if (MeteorClient.mc.method_1562() == null)
/* 24 */       info.setReturnValue(FakeClientPlayer.getPlayerListEntry()); 
/*    */   }
/*    */ }


/* Location:              C:\Users\neonr\Downloads\meteor-client-1.21.11-84.jar!\meteordevelopment\meteorclient\mixin\AbstractClientPlayerEntityMixin.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */