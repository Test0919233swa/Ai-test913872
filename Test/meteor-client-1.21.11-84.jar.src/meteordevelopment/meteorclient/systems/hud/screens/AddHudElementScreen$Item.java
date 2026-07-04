/*     */ package meteordevelopment.meteorclient.systems.hud.screens;
/*     */ 
/*     */ final class Item extends Record {
/*     */   private final String title;
/*     */   
/*     */   private final String description;
/*     */   
/*     */   private final Object object;
/*     */   
/*     */   private Item(String title, String description, Object object) {
/* 133 */     this.title = title;
/* 133 */     this.description = description;
/* 133 */     this.object = object;
/*     */   }
/*     */   
/*     */   public final String toString() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lmeteordevelopment/meteorclient/systems/hud/screens/AddHudElementScreen$Item;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #133	-> 0
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lmeteordevelopment/meteorclient/systems/hud/screens/AddHudElementScreen$Item;
/*     */   }
/*     */   
/*     */   public final int hashCode() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lmeteordevelopment/meteorclient/systems/hud/screens/AddHudElementScreen$Item;)I
/*     */     //   6: ireturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #133	-> 0
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lmeteordevelopment/meteorclient/systems/hud/screens/AddHudElementScreen$Item;
/*     */   }
/*     */   
/*     */   public final boolean equals(Object o) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lmeteordevelopment/meteorclient/systems/hud/screens/AddHudElementScreen$Item;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #133	-> 0
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lmeteordevelopment/meteorclient/systems/hud/screens/AddHudElementScreen$Item;
/*     */     //   0	8	1	o	Ljava/lang/Object;
/*     */   }
/*     */   
/*     */   public String title() {
/* 133 */     return this.title;
/*     */   }
/*     */   
/*     */   public String description() {
/* 133 */     return this.description;
/*     */   }
/*     */   
/*     */   public Object object() {
/* 133 */     return this.object;
/*     */   }
/*     */ }


/* Location:              C:\Users\neonr\Downloads\meteor-client-1.21.11-84.jar!\meteordevelopment\meteorclient\systems\hud\screens\AddHudElementScreen$Item.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */