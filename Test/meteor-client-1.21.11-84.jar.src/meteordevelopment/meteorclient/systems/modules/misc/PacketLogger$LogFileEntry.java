/*     */ package meteordevelopment.meteorclient.systems.modules.misc;
/*     */ 
/*     */ import java.nio.file.Path;
/*     */ 
/*     */ final class LogFileEntry extends Record {
/*     */   private final Path path;
/*     */   
/*     */   private final long size;
/*     */   
/*     */   private final long lastModified;
/*     */   
/*     */   private LogFileEntry(Path path, long size, long lastModified) {
/* 288 */     this.path = path;
/* 288 */     this.size = size;
/* 288 */     this.lastModified = lastModified;
/*     */   }
/*     */   
/*     */   public final String toString() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lmeteordevelopment/meteorclient/systems/modules/misc/PacketLogger$LogFileEntry;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #288	-> 0
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lmeteordevelopment/meteorclient/systems/modules/misc/PacketLogger$LogFileEntry;
/*     */   }
/*     */   
/*     */   public final int hashCode() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lmeteordevelopment/meteorclient/systems/modules/misc/PacketLogger$LogFileEntry;)I
/*     */     //   6: ireturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #288	-> 0
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lmeteordevelopment/meteorclient/systems/modules/misc/PacketLogger$LogFileEntry;
/*     */   }
/*     */   
/*     */   public final boolean equals(Object o) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lmeteordevelopment/meteorclient/systems/modules/misc/PacketLogger$LogFileEntry;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #288	-> 0
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lmeteordevelopment/meteorclient/systems/modules/misc/PacketLogger$LogFileEntry;
/*     */     //   0	8	1	o	Ljava/lang/Object;
/*     */   }
/*     */   
/*     */   public Path path() {
/* 288 */     return this.path;
/*     */   }
/*     */   
/*     */   public long size() {
/* 288 */     return this.size;
/*     */   }
/*     */   
/*     */   public long lastModified() {
/* 288 */     return this.lastModified;
/*     */   }
/*     */ }


/* Location:              C:\Users\neonr\Downloads\meteor-client-1.21.11-84.jar!\meteordevelopment\meteorclient\systems\modules\misc\PacketLogger$LogFileEntry.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */