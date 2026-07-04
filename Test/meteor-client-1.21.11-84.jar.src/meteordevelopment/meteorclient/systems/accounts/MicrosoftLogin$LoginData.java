/*    */ package meteordevelopment.meteorclient.systems.accounts;
/*    */ 
/*    */ public class LoginData {
/*    */   public String mcToken;
/*    */   
/*    */   public String newRefreshToken;
/*    */   
/*    */   public String uuid;
/*    */   
/*    */   public String username;
/*    */   
/*    */   public LoginData() {}
/*    */   
/*    */   public LoginData(String mcToken, String newRefreshToken, String uuid, String username) {
/* 38 */     this.mcToken = mcToken;
/* 39 */     this.newRefreshToken = newRefreshToken;
/* 40 */     this.uuid = uuid;
/* 41 */     this.username = username;
/*    */   }
/*    */   
/*    */   public boolean isGood() {
/* 45 */     return (this.mcToken != null);
/*    */   }
/*    */ }


/* Location:              C:\Users\neonr\Downloads\meteor-client-1.21.11-84.jar!\meteordevelopment\meteorclient\systems\accounts\MicrosoftLogin$LoginData.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */