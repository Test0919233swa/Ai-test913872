/*     */ package meteordevelopment.meteorclient.gui.widgets.input;
/*     */ 
/*     */ import meteordevelopment.meteorclient.gui.widgets.pressable.WPressable;
/*     */ 
/*     */ public abstract class WDropdownValue extends WPressable {
/*     */   protected T value;
/*     */   
/*     */   protected void onPressed(int button) {
/* 201 */     boolean isNew = !WDropdown.this.value.equals(this.value);
/* 203 */     WDropdown.this.value = this.value;
/* 204 */     WDropdown.this.expanded = false;
/* 206 */     if (isNew && WDropdown.this.action != null)
/* 206 */       WDropdown.this.action.run(); 
/*     */   }
/*     */ }


/* Location:              C:\Users\neonr\Downloads\meteor-client-1.21.11-84.jar!\meteordevelopment\meteorclient\gui\widgets\input\WDropdown$WDropdownValue.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */