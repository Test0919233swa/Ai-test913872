/*    */ package meteordevelopment.meteorclient.settings;
/*    */ 
/*    */ public class Builder<T extends IGeneric<T>> extends Setting.SettingBuilder<GenericSetting.Builder<T>, T, GenericSetting<T>> {
/*    */   public Builder() {
/* 55 */     super(null);
/*    */   }
/*    */   
/*    */   public GenericSetting<T> build() {
/* 60 */     return new GenericSetting<>(this.name, this.description, this.defaultValue, this.onChanged, this.onModuleActivated, this.visible);
/*    */   }
/*    */ }


/* Location:              C:\Users\neonr\Downloads\meteor-client-1.21.11-84.jar!\meteordevelopment\meteorclient\settings\GenericSetting$Builder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */