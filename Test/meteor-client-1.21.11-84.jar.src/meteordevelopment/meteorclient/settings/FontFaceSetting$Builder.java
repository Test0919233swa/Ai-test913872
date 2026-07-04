/*    */ package meteordevelopment.meteorclient.settings;
/*    */ 
/*    */ import meteordevelopment.meteorclient.renderer.Fonts;
/*    */ import meteordevelopment.meteorclient.renderer.text.FontFace;
/*    */ 
/*    */ public class Builder extends Setting.SettingBuilder<FontFaceSetting.Builder, FontFace, FontFaceSetting> {
/*    */   public Builder() {
/* 92 */     super(Fonts.DEFAULT_FONT);
/*    */   }
/*    */   
/*    */   public FontFaceSetting build() {
/* 97 */     return new FontFaceSetting(this.name, this.description, this.defaultValue, this.onChanged, this.onModuleActivated, this.visible);
/*    */   }
/*    */ }


/* Location:              C:\Users\neonr\Downloads\meteor-client-1.21.11-84.jar!\meteordevelopment\meteorclient\settings\FontFaceSetting$Builder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */