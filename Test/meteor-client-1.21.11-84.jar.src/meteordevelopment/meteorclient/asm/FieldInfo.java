/*    */ package meteordevelopment.meteorclient.asm;
/*    */ 
/*    */ import net.fabricmc.loader.api.FabricLoader;
/*    */ import net.fabricmc.loader.api.MappingResolver;
/*    */ import org.objectweb.asm.tree.FieldInsnNode;
/*    */ 
/*    */ public class FieldInfo {
/*    */   private String owner;
/*    */   
/*    */   private String name;
/*    */   
/*    */   private String descriptor;
/*    */   
/*    */   public FieldInfo(String owner, String name, Descriptor descriptor, boolean map) {
/* 16 */     if (map) {
/* 17 */       MappingResolver mappings = FabricLoader.getInstance().getMappingResolver();
/* 18 */       String ownerDot = owner.replace('/', '.');
/* 20 */       if (owner != null)
/* 20 */         this.owner = mappings.mapClassName("intermediary", ownerDot).replace('.', '/'); 
/* 21 */       if (name != null && descriptor != null)
/* 21 */         this.name = mappings.mapFieldName("intermediary", ownerDot, name, descriptor.toString(false, false)); 
/*    */     } else {
/* 24 */       this.owner = owner;
/* 25 */       this.name = name;
/*    */     } 
/* 28 */     if (descriptor != null)
/* 28 */       this.descriptor = descriptor.toString(false, map); 
/*    */   }
/*    */   
/*    */   public boolean equals(FieldInsnNode insn) {
/* 32 */     return ((this.owner == null || insn.owner.equals(this.owner)) && (this.name == null || insn.name.equals(this.name)) && (this.descriptor == null || insn.desc.equals(this.descriptor)));
/*    */   }
/*    */ }


/* Location:              C:\Users\neonr\Downloads\meteor-client-1.21.11-84.jar!\meteordevelopment\meteorclient\asm\FieldInfo.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */