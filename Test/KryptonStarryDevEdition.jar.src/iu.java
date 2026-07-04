/*    */ import io.netty.util.internal.ObjectUtil;
/*    */ import io.netty.util.internal.StringUtil;
/*    */ import java.net.SocketAddress;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class iu
/*    */ {
/*    */   private final String crf;
/*    */   private final String syv;
/*    */   private final SocketAddress aqs;
/*    */   private final SocketAddress rkl;
/*    */   private String yid;
/*    */   
/*    */   public iu(String protocol, String authScheme, SocketAddress proxyAddress, SocketAddress destinationAddress) {
/* 37 */     this.crf = (String)ObjectUtil.checkNotNull(protocol, "protocol");
/* 38 */     this.syv = (String)ObjectUtil.checkNotNull(authScheme, "authScheme");
/* 39 */     this.aqs = (SocketAddress)ObjectUtil.checkNotNull(proxyAddress, "proxyAddress");
/* 40 */     this.rkl = (SocketAddress)ObjectUtil.checkNotNull(destinationAddress, "destinationAddress");
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public String dzt() {
/* 47 */     return this.crf;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public String rl() {
/* 54 */     return this.syv;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public SocketAddress sqi() {
/* 62 */     return this.aqs;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public SocketAddress ts() {
/* 70 */     return this.rkl;
/*    */   }
/*    */ 
/*    */   
/*    */   public String toString() {
/* 75 */     if (this.yid != null) {
/* 76 */       return this.yid;
/*    */     }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 89 */     StringBuilder buf = (new StringBuilder(128)).append(StringUtil.simpleClassName(this)).append('(').append(this.crf).append(", ").append(this.syv).append(", ").append(this.aqs).append(" => ").append(this.rkl).append(')');
/*    */     
/* 91 */     return this.yid = buf.toString();
/*    */   }
/*    */ }


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\iu.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */