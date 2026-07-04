/*     */ package meteordevelopment.meteorclient.systems.modules.render;
/*     */ 
/*     */ import meteordevelopment.meteorclient.MeteorClient;
/*     */ import net.minecraft.class_1937;
/*     */ import net.minecraft.class_2246;
/*     */ import net.minecraft.class_2680;
/*     */ import net.minecraft.class_2791;
/*     */ import net.minecraft.class_2806;
/*     */ import net.minecraft.class_2826;
/*     */ 
/*     */ class Context {
/* 308 */   private final class_1937 world = (class_1937)MeteorClient.mc.field_1687;
/*     */   
/*     */   private class_2791 lastChunk;
/*     */   
/*     */   public class_2680 get(int x, int y, int z) {
/*     */     class_2791 chunk;
/* 312 */     if (this.world.method_31601(y))
/* 312 */       return class_2246.field_10243.method_9564(); 
/* 314 */     int cx = x >> 4;
/* 315 */     int cz = z >> 4;
/* 319 */     if (this.lastChunk != null && (this.lastChunk.method_12004()).field_9181 == cx && (this.lastChunk.method_12004()).field_9180 == cz) {
/* 319 */       chunk = this.lastChunk;
/*     */     } else {
/* 320 */       chunk = this.world.method_8402(cx, cz, class_2806.field_12803, false);
/*     */     } 
/* 322 */     if (chunk == null)
/* 322 */       return class_2246.field_10243.method_9564(); 
/* 324 */     class_2826 section = chunk.method_12006()[chunk.method_31602(y)];
/* 325 */     if (section == null)
/* 325 */       return class_2246.field_10243.method_9564(); 
/* 327 */     this.lastChunk = chunk;
/* 328 */     return section.method_12254(x & 0xF, y & 0xF, z & 0xF);
/*     */   }
/*     */ }


/* Location:              C:\Users\neonr\Downloads\meteor-client-1.21.11-84.jar!\meteordevelopment\meteorclient\systems\modules\render\TunnelESP$Context.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */