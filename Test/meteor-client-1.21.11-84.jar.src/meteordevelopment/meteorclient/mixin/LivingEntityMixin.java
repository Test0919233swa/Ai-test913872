/*     */ package meteordevelopment.meteorclient.mixin;
/*     */ 
/*     */ import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
/*     */ import com.llamalad7.mixinextras.injector.ModifyReturnValue;
/*     */ import meteordevelopment.meteorclient.MeteorClient;
/*     */ import meteordevelopment.meteorclient.events.entity.player.CanWalkOnFluidEvent;
/*     */ import meteordevelopment.meteorclient.systems.modules.Modules;
/*     */ import meteordevelopment.meteorclient.systems.modules.movement.HighJump;
/*     */ import meteordevelopment.meteorclient.systems.modules.movement.Sprint;
/*     */ import meteordevelopment.meteorclient.systems.modules.movement.elytrafly.ElytraFlightModes;
/*     */ import meteordevelopment.meteorclient.systems.modules.movement.elytrafly.ElytraFly;
/*     */ import meteordevelopment.meteorclient.systems.modules.movement.elytrafly.modes.Bounce;
/*     */ import meteordevelopment.meteorclient.systems.modules.player.NoStatusEffects;
/*     */ import meteordevelopment.meteorclient.systems.modules.player.OffhandCrash;
/*     */ import meteordevelopment.meteorclient.systems.modules.render.HandView;
/*     */ import meteordevelopment.meteorclient.systems.modules.render.NoRender;
/*     */ import net.minecraft.class_1268;
/*     */ import net.minecraft.class_1291;
/*     */ import net.minecraft.class_1297;
/*     */ import net.minecraft.class_1299;
/*     */ import net.minecraft.class_1304;
/*     */ import net.minecraft.class_1309;
/*     */ import net.minecraft.class_1799;
/*     */ import net.minecraft.class_1937;
/*     */ import net.minecraft.class_3610;
/*     */ import net.minecraft.class_6880;
/*     */ import net.minecraft.class_9334;
/*     */ import org.spongepowered.asm.mixin.Mixin;
/*     */ import org.spongepowered.asm.mixin.Unique;
/*     */ import org.spongepowered.asm.mixin.injection.At;
/*     */ import org.spongepowered.asm.mixin.injection.Constant;
/*     */ import org.spongepowered.asm.mixin.injection.Inject;
/*     */ import org.spongepowered.asm.mixin.injection.ModifyConstant;
/*     */ import org.spongepowered.asm.mixin.injection.ModifyVariable;
/*     */ import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
/*     */ import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
/*     */ 
/*     */ @Mixin({class_1309.class})
/*     */ public abstract class LivingEntityMixin extends class_1297 {
/*     */   @Unique
/*     */   private boolean previousElytra;
/*     */   
/*     */   public LivingEntityMixin(class_1299<?> type, class_1937 world) {
/*  44 */     super(type, world);
/* 101 */     this.previousElytra = false;
/*     */   }
/*     */   
/*     */   @ModifyReturnValue(method = {"method_26319"}, at = {@At("RETURN")})
/*     */   private boolean onCanWalkOnFluid(boolean original, class_3610 fluidState) {
/*     */     if (this != MeteorClient.mc.field_1724)
/*     */       return original; 
/*     */     CanWalkOnFluidEvent event = (CanWalkOnFluidEvent)MeteorClient.EVENT_BUS.post(CanWalkOnFluidEvent.get(fluidState));
/*     */     return event.walkOnFluid;
/*     */   }
/*     */   
/*     */   @Inject(method = {"method_6037"}, at = {@At("HEAD")}, cancellable = true)
/*     */   private void spawnItemParticles(class_1799 stack, int count, CallbackInfo info) {
/*     */     NoRender noRender = (NoRender)Modules.get().get(NoRender.class);
/*     */     if (noRender.noEatParticles() && stack.method_57353().method_57832(class_9334.field_50075))
/*     */       info.cancel(); 
/*     */   }
/*     */   
/*     */   @Inject(method = {"method_6116"}, at = {@At("HEAD")}, cancellable = true)
/*     */   private void onEquipStack(class_1304 slot, class_1799 oldStack, class_1799 newStack, CallbackInfo info) {
/*     */     if (this != MeteorClient.mc.field_1724)
/*     */       return; 
/*     */     if (((OffhandCrash)Modules.get().get(OffhandCrash.class)).isAntiCrash())
/*     */       info.cancel(); 
/*     */   }
/*     */   
/*     */   @ModifyVariable(method = {"method_23667(Lnet/minecraft/class_1268;Z)V"}, at = @At("HEAD"), argsOnly = true)
/*     */   private class_1268 setHand(class_1268 hand) {
/*     */     if (this != MeteorClient.mc.field_1724)
/*     */       return hand; 
/*     */     HandView handView = (HandView)Modules.get().get(HandView.class);
/*     */     if (handView.isActive()) {
/*     */       if (handView.swingMode.get() == HandView.SwingMode.None)
/*     */         return hand; 
/*     */       return (handView.swingMode.get() == HandView.SwingMode.Offhand) ? class_1268.field_5810 : class_1268.field_5808;
/*     */     } 
/*     */     return hand;
/*     */   }
/*     */   
/*     */   @ModifyExpressionValue(method = {"method_6028"}, at = {@At(value = "INVOKE", target = "Lnet/minecraft/class_12126;comp_4976()I")})
/*     */   private int getHandSwingDuration(int original) {
/*     */     if (this != MeteorClient.mc.field_1724)
/*     */       return original; 
/*     */     return (((HandView)Modules.get().get(HandView.class)).isActive() && MeteorClient.mc.field_1690.method_31044().method_31034()) ? ((Integer)((HandView)Modules.get().get(HandView.class)).swingSpeed.get()).intValue() : original;
/*     */   }
/*     */   
/*     */   @ModifyReturnValue(method = {"method_6128"}, at = {@At("RETURN")})
/*     */   private boolean isGlidingHook(boolean original) {
/*     */     if (this != MeteorClient.mc.field_1724)
/*     */       return original; 
/*     */     if (((ElytraFly)Modules.get().get(ElytraFly.class)).canPacketEfly())
/*     */       return true; 
/*     */     return original;
/*     */   }
/*     */   
/*     */   @Inject(method = {"method_6128"}, at = {@At("TAIL")}, cancellable = true)
/*     */   public void recastOnLand(CallbackInfoReturnable<Boolean> cir) {
/* 106 */     boolean elytra = ((Boolean)cir.getReturnValue()).booleanValue();
/* 107 */     ElytraFly elytraFly = (ElytraFly)Modules.get().get(ElytraFly.class);
/* 108 */     if (this.previousElytra && !elytra && elytraFly.isActive() && elytraFly.flightMode.get() == ElytraFlightModes.Bounce)
/* 109 */       cir.setReturnValue(Boolean.valueOf(Bounce.recastElytra(MeteorClient.mc.field_1724))); 
/* 111 */     this.previousElytra = elytra;
/*     */   }
/*     */   
/*     */   @ModifyReturnValue(method = {"method_6059"}, at = {@At("RETURN")})
/*     */   private boolean hasStatusEffect(boolean original, class_6880<class_1291> effect) {
/* 116 */     if (effect == null || effect.comp_349() == null)
/* 116 */       return original; 
/* 117 */     if (((NoStatusEffects)Modules.get().get(NoStatusEffects.class)).shouldBlock((class_1291)effect.comp_349()))
/* 117 */       return false; 
/* 119 */     return original;
/*     */   }
/*     */   
/*     */   @ModifyExpressionValue(method = {"method_6043"}, at = {@At(value = "INVOKE", target = "Lnet/minecraft/class_1309;method_36454()F")})
/*     */   private float modifyGetYaw(float original) {
/* 124 */     if (this != MeteorClient.mc.field_1724)
/* 124 */       return original; 
/* 125 */     if (!((Sprint)Modules.get().get(Sprint.class)).rageSprint())
/* 125 */       return original; 
/* 127 */     float forward = Math.signum(MeteorClient.mc.field_1724.field_6250);
/* 128 */     float strafe = 90.0F * Math.signum(MeteorClient.mc.field_1724.field_6212);
/* 129 */     if (forward != 0.0F)
/* 129 */       strafe *= forward * 0.5F; 
/* 131 */     original -= strafe;
/* 132 */     if (forward < 0.0F)
/* 132 */       original -= 180.0F; 
/* 134 */     return original;
/*     */   }
/*     */   
/*     */   @ModifyConstant(method = {"method_6043"}, constant = {@Constant(floatValue = 1.0E-5F)})
/*     */   private float modifyJumpConstant(float original) {
/* 139 */     if (this != MeteorClient.mc.field_1724)
/* 139 */       return original; 
/* 140 */     if (!Modules.get().isActive(HighJump.class))
/* 140 */       return original; 
/* 141 */     return -1.0F;
/*     */   }
/*     */   
/*     */   @ModifyExpressionValue(method = {"method_6043"}, at = {@At(value = "INVOKE", target = "Lnet/minecraft/class_1309;method_5624()Z")})
/*     */   private boolean modifyIsSprinting(boolean original) {
/* 146 */     if (this != MeteorClient.mc.field_1724)
/* 146 */       return original; 
/* 147 */     if (!((Sprint)Modules.get().get(Sprint.class)).rageSprint())
/* 147 */       return original; 
/* 150 */     return (original && (Math.abs(MeteorClient.mc.field_1724.field_6250) > 1.0E-5F || Math.abs(MeteorClient.mc.field_1724.field_6212) > 1.0E-5F));
/*     */   }
/*     */ }


/* Location:              C:\Users\neonr\Downloads\meteor-client-1.21.11-84.jar!\meteordevelopment\meteorclient\mixin\LivingEntityMixin.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */