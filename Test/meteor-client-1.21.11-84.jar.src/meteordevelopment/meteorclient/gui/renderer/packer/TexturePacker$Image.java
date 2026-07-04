/*     */ package meteordevelopment.meteorclient.gui.renderer.packer;
/*     */ 
/*     */ import java.nio.ByteBuffer;
/*     */ import org.lwjgl.stb.STBImage;
/*     */ 
/*     */ class Image {
/*     */   public final ByteBuffer buffer;
/*     */   
/*     */   public final TextureRegion region;
/*     */   
/*     */   public final int width;
/*     */   
/*     */   public final int height;
/*     */   
/*     */   public int x;
/*     */   
/*     */   public int y;
/*     */   
/*     */   private final boolean stb;
/*     */   
/*     */   public Image(ByteBuffer buffer, TextureRegion region, int width, int height, boolean stb) {
/* 162 */     this.buffer = buffer;
/* 163 */     this.region = region;
/* 164 */     this.width = width;
/* 165 */     this.height = height;
/* 166 */     this.stb = stb;
/*     */   }
/*     */   
/*     */   public void free() {
/* 170 */     if (this.stb)
/* 170 */       STBImage.stbi_image_free(this.buffer); 
/*     */   }
/*     */ }


/* Location:              C:\Users\neonr\Downloads\meteor-client-1.21.11-84.jar!\meteordevelopment\meteorclient\gui\renderer\packer\TexturePacker$Image.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */