/*     */ package meteordevelopment.meteorclient.gui.widgets.input;
/*     */ 
/*     */ import java.util.List;
/*     */ import meteordevelopment.meteorclient.gui.renderer.GuiRenderer;
/*     */ import meteordevelopment.meteorclient.utils.render.color.Color;
/*     */ 
/*     */ public interface Renderer {
/*     */   void render(GuiRenderer paramGuiRenderer, double paramDouble1, double paramDouble2, String paramString, Color paramColor);
/*     */   
/*     */   default List<String> getCompletions(String text, int position) {
/* 758 */     return null;
/*     */   }
/*     */ }


/* Location:              C:\Users\neonr\Downloads\meteor-client-1.21.11-84.jar!\meteordevelopment\meteorclient\gui\widgets\input\WTextBox$Renderer.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */