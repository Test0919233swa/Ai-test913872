/*     */ package meteordevelopment.meteorclient.systems.accounts;
/*     */ 
/*     */ import com.sun.net.httpserver.HttpExchange;
/*     */ import com.sun.net.httpserver.HttpServer;
/*     */ import java.io.IOException;
/*     */ import java.io.OutputStream;
/*     */ import java.net.InetSocketAddress;
/*     */ import java.nio.ByteBuffer;
/*     */ import java.nio.CharBuffer;
/*     */ import java.nio.charset.StandardCharsets;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import java.util.concurrent.Executors;
/*     */ import java.util.function.Consumer;
/*     */ import meteordevelopment.meteorclient.MeteorClient;
/*     */ import meteordevelopment.meteorclient.utils.network.Http;
/*     */ import net.minecraft.class_156;
/*     */ import net.minecraft.class_3545;
/*     */ 
/*     */ public class MicrosoftLogin {
/*     */   private static final String CLIENT_ID = "4673b348-3efa-4f6a-bbb6-34e141cdc638";
/*     */   
/*     */   private static final int PORT = 9675;
/*     */   
/*     */   private static volatile HttpServer server;
/*     */   
/*     */   private static volatile Consumer<String> callback;
/*     */   
/*     */   public static class LoginData {
/*     */     public String mcToken;
/*     */     
/*     */     public String newRefreshToken;
/*     */     
/*     */     public String uuid;
/*     */     
/*     */     public String username;
/*     */     
/*     */     public LoginData() {}
/*     */     
/*     */     public LoginData(String mcToken, String newRefreshToken, String uuid, String username) {
/*  38 */       this.mcToken = mcToken;
/*  39 */       this.newRefreshToken = newRefreshToken;
/*  40 */       this.uuid = uuid;
/*  41 */       this.username = username;
/*     */     }
/*     */     
/*     */     public boolean isGood() {
/*  45 */       return (this.mcToken != null);
/*     */     }
/*     */   }
/*     */   
/*     */   public static String getRefreshToken(Consumer<String> callback) {
/*  56 */     MicrosoftLogin.callback = callback;
/*  58 */     startServer();
/*  59 */     String url = "https://login.live.com/oauth20_authorize.srf?client_id=4673b348-3efa-4f6a-bbb6-34e141cdc638&response_type=code&redirect_uri=http://127.0.0.1:9675&scope=XboxLive.signin%20offline_access&prompt=select_account";
/*  60 */     class_156.method_668().method_670(url);
/*  62 */     return url;
/*     */   }
/*     */   
/*     */   public static LoginData login(String refreshToken) {
/*  69 */     AuthTokenResponse res = (AuthTokenResponse)Http.post("https://login.live.com/oauth20_token.srf").bodyForm("client_id=4673b348-3efa-4f6a-bbb6-34e141cdc638&refresh_token=" + refreshToken + "&grant_type=refresh_token&redirect_uri=http://127.0.0.1:9675").sendJson(AuthTokenResponse.class);
/*  71 */     if (res == null)
/*  71 */       return new LoginData(); 
/*  73 */     String accessToken = res.access_token;
/*  74 */     refreshToken = res.refresh_token;
/*  79 */     XblXstsResponse xblRes = (XblXstsResponse)Http.post("https://user.auth.xboxlive.com/user/authenticate").bodyJson("{\"Properties\":{\"AuthMethod\":\"RPS\",\"SiteName\":\"user.auth.xboxlive.com\",\"RpsTicket\":\"d=" + accessToken + "\"},\"RelyingParty\":\"http://auth.xboxlive.com\",\"TokenType\":\"JWT\"}").sendJson(XblXstsResponse.class);
/*  81 */     if (xblRes == null)
/*  81 */       return new LoginData(); 
/*  86 */     XblXstsResponse xstsRes = (XblXstsResponse)Http.post("https://xsts.auth.xboxlive.com/xsts/authorize").bodyJson("{\"Properties\":{\"SandboxId\":\"RETAIL\",\"UserTokens\":[\"" + xblRes.Token + "\"]},\"RelyingParty\":\"rp://api.minecraftservices.com/\",\"TokenType\":\"JWT\"}").sendJson(XblXstsResponse.class);
/*  88 */     if (xstsRes == null)
/*  88 */       return new LoginData(); 
/*  93 */     McResponse mcRes = (McResponse)Http.post("https://api.minecraftservices.com/authentication/login_with_xbox").bodyJson("{\"identityToken\":\"XBL3.0 x=" + (xblRes.DisplayClaims.xui[0]).uhs + ";" + xstsRes.Token + "\"}").sendJson(McResponse.class);
/*  95 */     if (mcRes == null)
/*  95 */       return new LoginData(); 
/* 100 */     GameOwnershipResponse gameOwnershipRes = (GameOwnershipResponse)Http.get("https://api.minecraftservices.com/entitlements/mcstore").bearer(mcRes.access_token).sendJson(GameOwnershipResponse.class);
/* 102 */     if (gameOwnershipRes == null || !gameOwnershipRes.hasGameOwnership())
/* 102 */       return new LoginData(); 
/* 107 */     ProfileResponse profileRes = (ProfileResponse)Http.get("https://api.minecraftservices.com/minecraft/profile").bearer(mcRes.access_token).sendJson(ProfileResponse.class);
/* 109 */     if (profileRes == null)
/* 109 */       return new LoginData(); 
/* 111 */     return new LoginData(mcRes.access_token, refreshToken, profileRes.id, profileRes.name);
/*     */   }
/*     */   
/*     */   private static void startServer() {
/* 115 */     if (server != null)
/*     */       return; 
/*     */     try {
/* 118 */       server = HttpServer.create(new InetSocketAddress("127.0.0.1", 9675), 0);
/* 120 */       server.createContext("/", MicrosoftLogin::handleRequest);
/* 121 */       server.setExecutor(Executors.newVirtualThreadPerTaskExecutor());
/* 122 */       server.start();
/* 123 */     } catch (IOException e) {
/* 124 */       MeteorClient.LOG.error("Error starting Microsoft login server", e);
/* 125 */       stopServer();
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void stopServer() {
/* 130 */     if (server == null)
/*     */       return; 
/* 132 */     server.stop(0);
/* 133 */     server = null;
/* 135 */     callback = null;
/*     */   }
/*     */   
/*     */   private static void handleRequest(HttpExchange req) throws IOException {
/* 139 */     if (req.getRequestMethod().equals("GET")) {
/* 141 */       List<class_3545<String, String>> query = parseURL(req.getRequestURI().getRawQuery());
/* 143 */       boolean ok = false;
/* 144 */       for (class_3545<String, String> pair : query) {
/* 145 */         if (((String)pair.method_15442()).equals("code")) {
/* 146 */           handleCode((String)pair.method_15441());
/* 148 */           ok = true;
/*     */           break;
/*     */         } 
/*     */       } 
/* 154 */       if (!ok) {
/* 155 */         writeText(req, "Cannot authenticate.");
/* 156 */         callback.accept(null);
/*     */       } else {
/* 158 */         writeText(req, "You may now close this page.");
/*     */       } 
/*     */     } 
/* 161 */     stopServer();
/*     */   }
/*     */   
/*     */   private static void handleCode(String code) {
/* 167 */     AuthTokenResponse res = (AuthTokenResponse)Http.post("https://login.live.com/oauth20_token.srf").bodyForm("client_id=4673b348-3efa-4f6a-bbb6-34e141cdc638&code=" + code + "&grant_type=authorization_code&redirect_uri=http://127.0.0.1:9675").sendJson(AuthTokenResponse.class);
/* 169 */     if (res == null) {
/* 169 */       callback.accept(null);
/*     */     } else {
/* 170 */       callback.accept(res.refresh_token);
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void writeText(HttpExchange req, String text) throws IOException {
/* 174 */     byte[] responseBody = text.getBytes(StandardCharsets.UTF_8);
/* 175 */     req.sendResponseHeaders(200, responseBody.length);
/* 176 */     OutputStream out = req.getResponseBody();
/*     */     try {
/* 177 */       out.write(responseBody);
/* 178 */       if (out != null)
/* 178 */         out.close(); 
/*     */     } catch (Throwable throwable) {
/*     */       if (out != null)
/*     */         try {
/*     */           out.close();
/*     */         } catch (Throwable throwable1) {
/*     */           throwable.addSuppressed(throwable1);
/*     */         }  
/*     */       throw throwable;
/*     */     } 
/*     */   }
/*     */   
/*     */   private static List<class_3545<String, String>> parseURL(String string) {
/* 183 */     List<class_3545<String, String>> query = new ArrayList<>();
/* 184 */     char[] buf = string.toCharArray();
/* 185 */     int i = 0;
/* 186 */     while (i < buf.length) {
/* 187 */       StringBuilder name = new StringBuilder();
/* 188 */       StringBuilder value = new StringBuilder();
/* 190 */       for (; i < buf.length && 
/* 191 */         buf[i] != '&' && buf[i] != ';' && buf[i] != '='; i++)
/* 192 */         name.append(buf[i]); 
/* 195 */       if (i < buf.length) {
/* 196 */         char ch = buf[i];
/* 197 */         i++;
/* 199 */         if (ch == '=')
/* 200 */           for (; i < buf.length; i++) {
/* 201 */             if (buf[i] == '&' || buf[i] == ';') {
/* 202 */               i++;
/*     */               break;
/*     */             } 
/* 204 */             value.append(buf[i]);
/*     */           }  
/*     */       } 
/* 209 */       if (!name.isEmpty())
/* 210 */         query.add(new class_3545(urlDecode(name.toString()), urlDecode(value.toString()))); 
/*     */     } 
/* 214 */     return query;
/*     */   }
/*     */   
/*     */   private static String urlDecode(String s) {
/* 220 */     if (s == null)
/* 220 */       return null; 
/* 222 */     ByteBuffer bb = ByteBuffer.allocate(s.length());
/* 223 */     CharBuffer cb = CharBuffer.wrap(s);
/* 224 */     while (cb.hasRemaining()) {
/* 225 */       char c = cb.get();
/* 226 */       if (c == '%' && cb.remaining() >= 2) {
/* 227 */         char uc = cb.get();
/* 228 */         char lc = cb.get();
/* 229 */         int u = Character.digit(uc, 16);
/* 230 */         int l = Character.digit(lc, 16);
/* 231 */         if (u != -1 && l != -1) {
/* 232 */           bb.put((byte)((u << 4) + l));
/*     */           continue;
/*     */         } 
/* 234 */         bb.put((byte)37);
/* 235 */         bb.put((byte)uc);
/* 236 */         bb.put((byte)lc);
/*     */         continue;
/*     */       } 
/* 238 */       if (c == '+') {
/* 239 */         bb.put((byte)32);
/*     */         continue;
/*     */       } 
/* 241 */       bb.put((byte)c);
/*     */     } 
/* 244 */     bb.flip();
/* 245 */     return StandardCharsets.UTF_8.decode(bb).toString();
/*     */   }
/*     */   
/*     */   private static class AuthTokenResponse {
/*     */     public String access_token;
/*     */     
/*     */     public String refresh_token;
/*     */   }
/*     */   
/*     */   private static class XblXstsResponse {
/*     */     public String Token;
/*     */     
/*     */     public DisplayClaims DisplayClaims;
/*     */     
/*     */     private static class DisplayClaims {
/*     */       private Claim[] xui;
/*     */       
/*     */       private static class Claim {
/*     */         private String uhs;
/*     */       }
/*     */     }
/*     */   }
/*     */   
/*     */   private static class DisplayClaims {
/*     */     private Claim[] xui;
/*     */     
/*     */     private static class Claim {
/*     */       private String uhs;
/*     */     }
/*     */   }
/*     */   
/*     */   private static class Claim {
/*     */     private String uhs;
/*     */   }
/*     */   
/*     */   private static class McResponse {
/*     */     public String access_token;
/*     */   }
/*     */   
/*     */   private static class GameOwnershipResponse {
/*     */     private Item[] items;
/*     */     
/*     */     private static class Item {
/*     */       private String name;
/*     */     }
/*     */     
/*     */     private boolean hasGameOwnership() {
/* 278 */       boolean hasProduct = false;
/* 279 */       boolean hasGame = false;
/* 281 */       for (Item item : this.items) {
/* 282 */         if (item.name.equals("product_minecraft")) {
/* 282 */           hasProduct = true;
/* 283 */         } else if (item.name.equals("game_minecraft")) {
/* 283 */           hasGame = true;
/*     */         } 
/*     */       } 
/* 286 */       return (hasProduct && hasGame);
/*     */     }
/*     */   }
/*     */   
/*     */   private static class Item {
/*     */     private String name;
/*     */   }
/*     */   
/*     */   private static class ProfileResponse {
/*     */     public String id;
/*     */     
/*     */     public String name;
/*     */   }
/*     */ }


/* Location:              C:\Users\neonr\Downloads\meteor-client-1.21.11-84.jar!\meteordevelopment\meteorclient\systems\accounts\MicrosoftLogin.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */