/*     */ import io.netty.channel.ChannelHandler;
/*     */ import io.netty.channel.ChannelHandlerContext;
/*     */ import io.netty.channel.ChannelPipeline;
/*     */ import io.netty.handler.codec.socksx.v5.DefaultSocks5CommandRequest;
/*     */ import io.netty.handler.codec.socksx.v5.DefaultSocks5InitialRequest;
/*     */ import io.netty.handler.codec.socksx.v5.DefaultSocks5PasswordAuthRequest;
/*     */ import io.netty.handler.codec.socksx.v5.Socks5AddressType;
/*     */ import io.netty.handler.codec.socksx.v5.Socks5AuthMethod;
/*     */ import io.netty.handler.codec.socksx.v5.Socks5ClientEncoder;
/*     */ import io.netty.handler.codec.socksx.v5.Socks5CommandResponse;
/*     */ import io.netty.handler.codec.socksx.v5.Socks5CommandResponseDecoder;
/*     */ import io.netty.handler.codec.socksx.v5.Socks5CommandStatus;
/*     */ import io.netty.handler.codec.socksx.v5.Socks5CommandType;
/*     */ import io.netty.handler.codec.socksx.v5.Socks5InitialRequest;
/*     */ import io.netty.handler.codec.socksx.v5.Socks5InitialResponse;
/*     */ import io.netty.handler.codec.socksx.v5.Socks5InitialResponseDecoder;
/*     */ import io.netty.handler.codec.socksx.v5.Socks5PasswordAuthResponse;
/*     */ import io.netty.handler.codec.socksx.v5.Socks5PasswordAuthResponseDecoder;
/*     */ import io.netty.handler.codec.socksx.v5.Socks5PasswordAuthStatus;
/*     */ import io.netty.util.NetUtil;
/*     */ import io.netty.util.internal.StringUtil;
/*     */ import java.net.InetSocketAddress;
/*     */ import java.net.SocketAddress;
/*     */ import java.util.Arrays;
/*     */ import java.util.Collections;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class un
/*     */   extends m
/*     */ {
/*     */   private static final String ln = "socks5";
/*     */   private static final String goj = "password";
/*  54 */   private static final Socks5InitialRequest zm = (Socks5InitialRequest)new DefaultSocks5InitialRequest(
/*  55 */       Collections.singletonList(Socks5AuthMethod.NO_AUTH));
/*     */   
/*  57 */   private static final Socks5InitialRequest cdt = (Socks5InitialRequest)new DefaultSocks5InitialRequest(
/*  58 */       Arrays.asList(new Socks5AuthMethod[] { Socks5AuthMethod.NO_AUTH, Socks5AuthMethod.PASSWORD }));
/*     */   
/*     */   private final String qdq;
/*     */   
/*     */   private final String sx;
/*     */   private String yd;
/*     */   private String xmh;
/*     */   
/*     */   public un(SocketAddress proxyAddress) {
/*  67 */     this(proxyAddress, (String)null, (String)null);
/*     */   }
/*     */   
/*     */   public un(SocketAddress proxyAddress, String username, String password) {
/*  71 */     super(proxyAddress);
/*  72 */     if (username != null && username.isEmpty()) {
/*  73 */       username = null;
/*     */     }
/*  75 */     if (password != null && password.isEmpty()) {
/*  76 */       password = null;
/*     */     }
/*  78 */     this.qdq = username;
/*  79 */     this.sx = password;
/*     */   }
/*     */ 
/*     */   
/*     */   public String protocol() {
/*  84 */     return "socks5";
/*     */   }
/*     */ 
/*     */   
/*     */   public String authScheme() {
/*  89 */     return (pxe() == Socks5AuthMethod.PASSWORD) ? "password" : "none";
/*     */   }
/*     */   
/*     */   public String wd() {
/*  93 */     return this.qdq;
/*     */   }
/*     */   
/*     */   public String cmf() {
/*  97 */     return this.sx;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void addCodec(ChannelHandlerContext ctx) throws Exception {
/* 102 */     ChannelPipeline p = ctx.pipeline();
/* 103 */     String name = ctx.name();
/*     */     
/* 105 */     Socks5InitialResponseDecoder decoder = new Socks5InitialResponseDecoder();
/* 106 */     p.addBefore(name, null, (ChannelHandler)decoder);
/*     */     
/* 108 */     this.yd = p.context((ChannelHandler)decoder).name();
/* 109 */     this.xmh = this.yd + ".encoder";
/*     */     
/* 111 */     p.addBefore(name, this.xmh, (ChannelHandler)Socks5ClientEncoder.DEFAULT);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void removeEncoder(ChannelHandlerContext ctx) throws Exception {
/* 116 */     ctx.pipeline().remove(this.xmh);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void removeDecoder(ChannelHandlerContext ctx) throws Exception {
/* 121 */     ChannelPipeline p = ctx.pipeline();
/* 122 */     if (p.context(this.yd) != null) {
/* 123 */       p.remove(this.yd);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected Object newInitialMessage(ChannelHandlerContext ctx) throws Exception {
/* 129 */     return (pxe() == Socks5AuthMethod.PASSWORD) ? cdt : zm;
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean handleResponse(ChannelHandlerContext ctx, Object response) throws Exception {
/* 134 */     if (response instanceof Socks5InitialResponse) {
/* 135 */       Socks5InitialResponse socks5InitialResponse = (Socks5InitialResponse)response;
/* 136 */       Socks5AuthMethod authMethod = pxe();
/* 137 */       Socks5AuthMethod resAuthMethod = socks5InitialResponse.authMethod();
/* 138 */       if (resAuthMethod != Socks5AuthMethod.NO_AUTH && resAuthMethod != authMethod)
/*     */       {
/* 140 */         throw new i(exceptionMessage("unexpected authMethod: " + socks5InitialResponse.authMethod()));
/*     */       }
/*     */       
/* 143 */       if (resAuthMethod == Socks5AuthMethod.NO_AUTH) {
/* 144 */         ju(ctx);
/* 145 */       } else if (resAuthMethod == Socks5AuthMethod.PASSWORD) {
/*     */         
/* 147 */         ctx.pipeline().replace(this.yd, this.yd, (ChannelHandler)new Socks5PasswordAuthResponseDecoder());
/* 148 */         sendToProxyServer(new DefaultSocks5PasswordAuthRequest((this.qdq != null) ? this.qdq : "", (this.sx != null) ? this.sx : ""));
/*     */       }
/*     */       else {
/*     */         
/* 152 */         throw new Error();
/*     */       } 
/*     */       
/* 155 */       return false;
/*     */     } 
/*     */     
/* 158 */     if (response instanceof Socks5PasswordAuthResponse) {
/*     */       
/* 160 */       Socks5PasswordAuthResponse socks5PasswordAuthResponse = (Socks5PasswordAuthResponse)response;
/* 161 */       if (socks5PasswordAuthResponse.status() != Socks5PasswordAuthStatus.SUCCESS) {
/* 162 */         throw new i(exceptionMessage("authStatus: " + socks5PasswordAuthResponse.status()));
/*     */       }
/*     */       
/* 165 */       ju(ctx);
/* 166 */       return false;
/*     */     } 
/*     */ 
/*     */     
/* 170 */     Socks5CommandResponse res = (Socks5CommandResponse)response;
/* 171 */     if (res.status() != Socks5CommandStatus.SUCCESS) {
/* 172 */       throw new i(exceptionMessage("status: " + res.status()));
/*     */     }
/*     */     
/* 175 */     return true;
/*     */   }
/*     */   
/*     */   private Socks5AuthMethod pxe() {
/*     */     Socks5AuthMethod authMethod;
/* 180 */     if (this.qdq == null && this.sx == null) {
/* 181 */       authMethod = Socks5AuthMethod.NO_AUTH;
/*     */     } else {
/* 183 */       authMethod = Socks5AuthMethod.PASSWORD;
/*     */     } 
/* 185 */     return authMethod;
/*     */   } private void ju(ChannelHandlerContext ctx) throws Exception {
/*     */     Socks5AddressType addrType;
/*     */     String rhost;
/* 189 */     InetSocketAddress raddr = destinationAddress();
/*     */ 
/*     */     
/* 192 */     if (raddr.isUnresolved()) {
/* 193 */       addrType = Socks5AddressType.DOMAIN;
/* 194 */       rhost = raddr.getHostString();
/*     */     } else {
/* 196 */       rhost = raddr.getAddress().getHostAddress();
/* 197 */       if (NetUtil.isValidIpV4Address(rhost)) {
/* 198 */         addrType = Socks5AddressType.IPv4;
/* 199 */       } else if (NetUtil.isValidIpV6Address(rhost)) {
/* 200 */         addrType = Socks5AddressType.IPv6;
/*     */       } else {
/* 202 */         throw new i(
/* 203 */             exceptionMessage("unknown address type: " + StringUtil.simpleClassName(rhost)));
/*     */       } 
/*     */     } 
/*     */     
/* 207 */     ctx.pipeline().replace(this.yd, this.yd, (ChannelHandler)new Socks5CommandResponseDecoder());
/* 208 */     sendToProxyServer(new DefaultSocks5CommandRequest(Socks5CommandType.CONNECT, addrType, rhost, raddr.getPort()));
/*     */   }
/*     */ }


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar\\un.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */