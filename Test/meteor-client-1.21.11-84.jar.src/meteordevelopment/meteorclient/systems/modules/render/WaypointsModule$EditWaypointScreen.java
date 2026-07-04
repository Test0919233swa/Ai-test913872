/*     */ package meteordevelopment.meteorclient.systems.modules.render;
/*     */ 
/*     */ import meteordevelopment.meteorclient.gui.GuiTheme;
/*     */ import meteordevelopment.meteorclient.gui.screens.EditSystemScreen;
/*     */ import meteordevelopment.meteorclient.settings.Settings;
/*     */ import meteordevelopment.meteorclient.systems.waypoints.Waypoint;
/*     */ import meteordevelopment.meteorclient.systems.waypoints.Waypoints;
/*     */ import meteordevelopment.meteorclient.utils.player.PlayerUtils;
/*     */ import net.minecraft.class_310;
/*     */ 
/*     */ class EditWaypointScreen extends EditSystemScreen<Waypoint> {
/*     */   public EditWaypointScreen(GuiTheme theme, Waypoint value, Runnable reload) {
/* 276 */     super(theme, value, reload);
/*     */   }
/*     */   
/*     */   public Waypoint create() {
/* 281 */     return (new Waypoint.Builder())
/* 282 */       .pos((class_310.method_1551()).field_1724.method_24515().method_10086(2))
/* 283 */       .dimension(PlayerUtils.getDimension())
/* 284 */       .build();
/*     */   }
/*     */   
/*     */   public boolean save() {
/* 289 */     if (((String)((Waypoint)this.value).name.get()).isBlank())
/* 289 */       return false; 
/* 291 */     Waypoints.get().add((Waypoint)this.value);
/* 292 */     return true;
/*     */   }
/*     */   
/*     */   public Settings getSettings() {
/* 297 */     return ((Waypoint)this.value).settings;
/*     */   }
/*     */ }


/* Location:              C:\Users\neonr\Downloads\meteor-client-1.21.11-84.jar!\meteordevelopment\meteorclient\systems\modules\render\WaypointsModule$EditWaypointScreen.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */