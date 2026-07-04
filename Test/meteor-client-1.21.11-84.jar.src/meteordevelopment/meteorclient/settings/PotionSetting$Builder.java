/*    */ package meteordevelopment.meteorclient.settings;
/*    */ 
/*    */ import meteordevelopment.meteorclient.utils.misc.MyPotion;
/*    */ 
/*    */ public class Builder extends EnumSetting.Builder<MyPotion> {
/*    */   public EnumSetting<MyPotion> build() {
/* 20 */     return new PotionSetting(this.name, this.description, this.defaultValue, this.onChanged, this.onModuleActivated, this.visible);
/*    */   }
/*    */ }


/* Location:              C:\Users\neonr\Downloads\meteor-client-1.21.11-84.jar!\meteordevelopment\meteorclient\settings\PotionSetting$Builder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */