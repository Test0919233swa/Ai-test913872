/*    */ package meteordevelopment.meteorclient.mixin;
/*    */ 
/*    */ import meteordevelopment.meteorclient.systems.modules.Modules;
/*    */ import meteordevelopment.meteorclient.systems.modules.player.PotionSaver;
/*    */ import meteordevelopment.meteorclient.utils.Utils;
/*    */ import net.minecraft.class_1291;
/*    */ import net.minecraft.class_1293;
/*    */ import org.spongepowered.asm.mixin.Mixin;
/*    */ import org.spongepowered.asm.mixin.injection.At;
/*    */ import org.spongepowered.asm.mixin.injection.Inject;
/*    */ import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
/*    */ 
/*    */ @Mixin({class_1293.class})
/*    */ public abstract class StatusEffectInstanceMixin {
/*    */   @Inject(method = {"method_5588"}, at = {@At("HEAD")}, cancellable = true)
/*    */   private void tick(CallbackInfo info) {
/* 21 */     if (!Utils.canUpdate())
/*    */       return; 
/* 23 */     if (((PotionSaver)Modules.get().get(PotionSaver.class)).shouldFreeze((class_1291)((class_1293)this).method_5579().comp_349()))
/* 24 */       info.cancel(); 
/*    */   }
/*    */ }


/* Location:              C:\Users\neonr\Downloads\meteor-client-1.21.11-84.jar!\meteordevelopment\meteorclient\mixin\StatusEffectInstanceMixin.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */