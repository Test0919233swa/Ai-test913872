/*     */ package meteordevelopment.meteorclient.gui;
/*     */ 
/*     */ import java.util.Collection;
/*     */ import java.util.Map;
/*     */ import meteordevelopment.meteorclient.gui.renderer.GuiRenderer;
/*     */ import meteordevelopment.meteorclient.gui.themes.meteor.widgets.WMeteorLabel;
/*     */ import meteordevelopment.meteorclient.settings.Setting;
/*     */ 
/*     */ class WSelectedCountLabel extends WMeteorLabel {
/*     */   private final Setting<?> setting;
/*     */   
/* 506 */   private int lastSize = -1;
/*     */   
/*     */   public WSelectedCountLabel(Setting<?> setting) {
/* 509 */     super("", false);
/* 511 */     this.setting = setting;
/*     */   }
/*     */   
/*     */   protected void onRender(GuiRenderer renderer, double mouseX, double mouseY, double delta) {
/* 516 */     int size = getSize(this.setting);
/* 518 */     if (size != this.lastSize) {
/* 519 */       set("(" + size + " selected)");
/* 520 */       this.lastSize = size;
/*     */     } 
/* 523 */     super.onRender(renderer, mouseX, mouseY, delta);
/*     */   }
/*     */   
/*     */   public static int getSize(Setting<?> setting) {
/* 527 */     Object object = setting.get();
/* 527 */     if (object instanceof Collection) {
/* 527 */       Collection<?> collection = (Collection)object;
/* 527 */       return collection.size();
/*     */     } 
/* 528 */     object = setting.get();
/* 528 */     if (object instanceof Map) {
/* 528 */       Map<?, ?> map = (Map<?, ?>)object;
/* 528 */       return map.size();
/*     */     } 
/* 530 */     return -1;
/*     */   }
/*     */ }


/* Location:              C:\Users\neonr\Downloads\meteor-client-1.21.11-84.jar!\meteordevelopment\meteorclient\gui\DefaultSettingsWidgetFactory$WSelectedCountLabel.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */