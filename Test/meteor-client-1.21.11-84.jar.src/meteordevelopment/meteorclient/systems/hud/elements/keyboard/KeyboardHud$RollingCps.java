/*     */ package meteordevelopment.meteorclient.systems.hud.elements.keyboard;
/*     */ 
/*     */ import it.unimi.dsi.fastutil.longs.LongArrayList;
/*     */ import it.unimi.dsi.fastutil.longs.LongList;
/*     */ 
/*     */ class RollingCps {
/* 840 */   private final LongList clicks = (LongList)new LongArrayList();
/*     */   
/*     */   public void add() {
/* 843 */     this.clicks.add(System.currentTimeMillis());
/*     */   }
/*     */   
/*     */   public int get() {
/* 847 */     long time = System.currentTimeMillis();
/* 848 */     this.clicks.removeIf(val -> (val + 1000L < time));
/* 849 */     return this.clicks.size();
/*     */   }
/*     */ }


/* Location:              C:\Users\neonr\Downloads\meteor-client-1.21.11-84.jar!\meteordevelopment\meteorclient\systems\hud\elements\keyboard\KeyboardHud$RollingCps.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */