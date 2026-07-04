/*     */ package meteordevelopment.meteorclient.commands.commands;
/*     */ 
/*     */ import meteordevelopment.meteorclient.MeteorClient;
/*     */ import meteordevelopment.meteorclient.systems.macros.Macro;
/*     */ 
/*     */ class ScheduledMacro {
/*     */   public int delay;
/*     */   
/*     */   public Macro macro;
/*     */   
/*     */   public ScheduledMacro(int tickDelay, Macro scheduledMacro) {
/* 120 */     this.delay = tickDelay;
/* 121 */     this.macro = scheduledMacro;
/*     */   }
/*     */   
/*     */   public void tick() {
/* 125 */     this.delay--;
/*     */   }
/*     */   
/*     */   public boolean run() {
/* 129 */     if (this.delay > 0)
/* 129 */       return false; 
/* 131 */     runMacro();
/* 132 */     return true;
/*     */   }
/*     */   
/*     */   private void runMacro() {
/* 136 */     if (MeteorClient.mc.field_1724 == null)
/*     */       return; 
/* 138 */     this.macro.onAction();
/*     */   }
/*     */ }


/* Location:              C:\Users\neonr\Downloads\meteor-client-1.21.11-84.jar!\meteordevelopment\meteorclient\commands\commands\ScheduledMacro.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */