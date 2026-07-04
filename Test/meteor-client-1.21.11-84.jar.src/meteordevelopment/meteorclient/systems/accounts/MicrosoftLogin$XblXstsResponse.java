package meteordevelopment.meteorclient.systems.accounts;

class XblXstsResponse {
  public String Token;
  
  public DisplayClaims DisplayClaims;
  
  private static class DisplayClaims {
    private Claim[] xui;
    
    private static class Claim {
      private String uhs;
    }
  }
}


/* Location:              C:\Users\neonr\Downloads\meteor-client-1.21.11-84.jar!\meteordevelopment\meteorclient\systems\accounts\MicrosoftLogin$XblXstsResponse.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */