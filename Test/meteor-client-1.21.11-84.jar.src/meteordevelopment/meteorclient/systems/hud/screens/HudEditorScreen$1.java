/*     */ package meteordevelopment.meteorclient.systems.hud.screens;
/*     */ 
/*     */ import java.util.Iterator;
/*     */ import meteordevelopment.meteorclient.systems.hud.HudElement;
/*     */ import meteordevelopment.meteorclient.utils.other.Snapper;
/*     */ 
/*     */ class null implements Iterator<Snapper.Element> {
/* 211 */   private final Iterator<HudElement> it = HudEditorScreen.this.hud.iterator();
/*     */   
/*     */   public boolean hasNext() {
/* 215 */     return this.it.hasNext();
/*     */   }
/*     */   
/*     */   public Snapper.Element next() {
/* 220 */     return (Snapper.Element)this.it.next();
/*     */   }
/*     */ }


/* Location:              C:\Users\neonr\Downloads\meteor-client-1.21.11-84.jar!\meteordevelopment\meteorclient\systems\hud\screens\HudEditorScreen$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */