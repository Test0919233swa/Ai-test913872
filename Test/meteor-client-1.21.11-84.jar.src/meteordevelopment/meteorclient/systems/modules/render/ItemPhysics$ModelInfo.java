/*     */ package meteordevelopment.meteorclient.systems.modules.render;
/*     */ 
/*     */ final class ModelInfo extends Record {
/*     */   private final boolean flat;
/*     */   
/*     */   private final float offsetY;
/*     */   
/*     */   private final float offsetZ;
/*     */   
/*     */   ModelInfo(boolean flat, float offsetY, float offsetZ) {
/* 190 */     this.flat = flat;
/* 190 */     this.offsetY = offsetY;
/* 190 */     this.offsetZ = offsetZ;
/*     */   }
/*     */   
/*     */   public final String toString() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lmeteordevelopment/meteorclient/systems/modules/render/ItemPhysics$ModelInfo;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #190	-> 0
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lmeteordevelopment/meteorclient/systems/modules/render/ItemPhysics$ModelInfo;
/*     */   }
/*     */   
/*     */   public final int hashCode() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lmeteordevelopment/meteorclient/systems/modules/render/ItemPhysics$ModelInfo;)I
/*     */     //   6: ireturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #190	-> 0
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lmeteordevelopment/meteorclient/systems/modules/render/ItemPhysics$ModelInfo;
/*     */   }
/*     */   
/*     */   public final boolean equals(Object o) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lmeteordevelopment/meteorclient/systems/modules/render/ItemPhysics$ModelInfo;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #190	-> 0
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lmeteordevelopment/meteorclient/systems/modules/render/ItemPhysics$ModelInfo;
/*     */     //   0	8	1	o	Ljava/lang/Object;
/*     */   }
/*     */   
/*     */   public boolean flat() {
/* 190 */     return this.flat;
/*     */   }
/*     */   
/*     */   public float offsetY() {
/* 190 */     return this.offsetY;
/*     */   }
/*     */   
/*     */   public float offsetZ() {
/* 190 */     return this.offsetZ;
/*     */   }
/*     */ }


/* Location:              C:\Users\neonr\Downloads\meteor-client-1.21.11-84.jar!\meteordevelopment\meteorclient\systems\modules\render\ItemPhysics$ModelInfo.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */