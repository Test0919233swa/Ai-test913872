/*     */ package meteordevelopment.meteorclient.systems.hud;
/*     */ 
/*     */ import meteordevelopment.meteorclient.renderer.MeshBuilder;
/*     */ import meteordevelopment.meteorclient.renderer.MeteorRenderPipelines;
/*     */ import meteordevelopment.meteorclient.renderer.text.Font;
/*     */ 
/*     */ class FontHolder {
/*     */   public final Font font;
/*     */   
/*     */   public boolean visited;
/*     */   
/*     */   private MeshBuilder mesh;
/*     */   
/*     */   public FontHolder(Font font) {
/* 317 */     this.font = font;
/*     */   }
/*     */   
/*     */   public MeshBuilder getMesh() {
/* 321 */     if (this.mesh == null)
/* 321 */       this.mesh = new MeshBuilder(MeteorRenderPipelines.UI_TEXT); 
/* 322 */     if (!this.mesh.isBuilding())
/* 322 */       this.mesh.begin(); 
/* 323 */     return this.mesh;
/*     */   }
/*     */   
/*     */   public void destroy() {
/* 327 */     this.font.texture.close();
/*     */   }
/*     */ }


/* Location:              C:\Users\neonr\Downloads\meteor-client-1.21.11-84.jar!\meteordevelopment\meteorclient\systems\hud\HudRenderer$FontHolder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */