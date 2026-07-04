/*     */ package meteordevelopment.meteorclient.renderer.text;
/*     */ 
/*     */ final class CharData extends Record {
/*     */   private final float x0;
/*     */   
/*     */   private final float y0;
/*     */   
/*     */   private final float x1;
/*     */   
/*     */   private final float y1;
/*     */   
/*     */   private final float u0;
/*     */   
/*     */   private final float v0;
/*     */   
/*     */   private final float u1;
/*     */   
/*     */   private final float v1;
/*     */   
/*     */   private final float xAdvance;
/*     */   
/*     */   private CharData(float x0, float y0, float x1, float y1, float u0, float v0, float u1, float v1, float xAdvance) {
/* 144 */     this.x0 = x0;
/* 144 */     this.y0 = y0;
/* 144 */     this.x1 = x1;
/* 144 */     this.y1 = y1;
/* 144 */     this.u0 = u0;
/* 144 */     this.v0 = v0;
/* 144 */     this.u1 = u1;
/* 144 */     this.v1 = v1;
/* 144 */     this.xAdvance = xAdvance;
/*     */   }
/*     */   
/*     */   public final String toString() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lmeteordevelopment/meteorclient/renderer/text/Font$CharData;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #144	-> 0
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lmeteordevelopment/meteorclient/renderer/text/Font$CharData;
/*     */   }
/*     */   
/*     */   public final int hashCode() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lmeteordevelopment/meteorclient/renderer/text/Font$CharData;)I
/*     */     //   6: ireturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #144	-> 0
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lmeteordevelopment/meteorclient/renderer/text/Font$CharData;
/*     */   }
/*     */   
/*     */   public final boolean equals(Object o) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lmeteordevelopment/meteorclient/renderer/text/Font$CharData;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #144	-> 0
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lmeteordevelopment/meteorclient/renderer/text/Font$CharData;
/*     */     //   0	8	1	o	Ljava/lang/Object;
/*     */   }
/*     */   
/*     */   public float x0() {
/* 144 */     return this.x0;
/*     */   }
/*     */   
/*     */   public float y0() {
/* 144 */     return this.y0;
/*     */   }
/*     */   
/*     */   public float x1() {
/* 144 */     return this.x1;
/*     */   }
/*     */   
/*     */   public float y1() {
/* 144 */     return this.y1;
/*     */   }
/*     */   
/*     */   public float u0() {
/* 144 */     return this.u0;
/*     */   }
/*     */   
/*     */   public float v0() {
/* 144 */     return this.v0;
/*     */   }
/*     */   
/*     */   public float u1() {
/* 144 */     return this.u1;
/*     */   }
/*     */   
/*     */   public float v1() {
/* 144 */     return this.v1;
/*     */   }
/*     */   
/*     */   public float xAdvance() {
/* 144 */     return this.xAdvance;
/*     */   }
/*     */ }


/* Location:              C:\Users\neonr\Downloads\meteor-client-1.21.11-84.jar!\meteordevelopment\meteorclient\renderer\text\Font$CharData.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */