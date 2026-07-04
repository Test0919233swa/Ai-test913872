/*    */ package meteordevelopment.meteorclient.settings;
/*    */ 
/*    */ import net.minecraft.class_2338;
/*    */ 
/*    */ public class Builder extends Setting.SettingBuilder<BlockPosSetting.Builder, class_2338, BlockPosSetting> {
/*    */   public Builder() {
/* 56 */     super(new class_2338(0, 0, 0));
/*    */   }
/*    */   
/*    */   public BlockPosSetting build() {
/* 61 */     return new BlockPosSetting(this.name, this.description, this.defaultValue, this.onChanged, this.onModuleActivated, this.visible);
/*    */   }
/*    */ }


/* Location:              C:\Users\neonr\Downloads\meteor-client-1.21.11-84.jar!\meteordevelopment\meteorclient\settings\BlockPosSetting$Builder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */