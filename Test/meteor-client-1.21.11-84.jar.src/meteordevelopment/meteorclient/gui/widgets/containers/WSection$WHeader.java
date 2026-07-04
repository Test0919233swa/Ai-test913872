/*     */ package meteordevelopment.meteorclient.gui.widgets.containers;
/*     */ 
/*     */ import net.minecraft.class_11909;
/*     */ 
/*     */ public abstract class WHeader extends WHorizontalList {
/*     */   protected String title;
/*     */   
/*     */   public WHeader(String title) {
/* 123 */     this.title = title;
/*     */   }
/*     */   
/*     */   public boolean onMouseClicked(class_11909 click, boolean doubled) {
/* 128 */     if (this.mouseOver && click.method_74245() == 0 && !doubled) {
/* 129 */       onClick();
/* 130 */       return true;
/*     */     } 
/* 133 */     return false;
/*     */   }
/*     */   
/*     */   protected void onClick() {
/* 137 */     WSection.this.setExpanded(!WSection.this.expanded);
/* 139 */     if (WSection.this.action != null)
/* 139 */       WSection.this.action.run(); 
/*     */   }
/*     */ }


/* Location:              C:\Users\neonr\Downloads\meteor-client-1.21.11-84.jar!\meteordevelopment\meteorclient\gui\widgets\containers\WSection$WHeader.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */