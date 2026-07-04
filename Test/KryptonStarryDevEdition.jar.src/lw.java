/*     */ import io.netty.channel.ChannelHandler;
/*     */ import io.netty.channel.ChannelHandlerContext;
/*     */ import io.netty.channel.ChannelPipeline;
/*     */ import io.netty.handler.codec.socksx.v4.DefaultSocks4CommandRequest;
/*     */ import io.netty.handler.codec.socksx.v4.Socks4ClientDecoder;
/*     */ import io.netty.handler.codec.socksx.v4.Socks4ClientEncoder;
/*     */ import io.netty.handler.codec.socksx.v4.Socks4CommandResponse;
/*     */ import io.netty.handler.codec.socksx.v4.Socks4CommandStatus;
/*     */ import io.netty.handler.codec.socksx.v4.Socks4CommandType;
/*     */ import java.net.InetSocketAddress;
/*     */ import java.net.SocketAddress;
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
/*     */ 
/*     */ public final class lw
/*     */   extends m
/*     */ {
/*     */   private static final String ln = "socks4";
/*     */   private static final String oek = "username";
/*     */   private final String qdq;
/*     */   private String yd;
/*     */   private String xmh;
/*     */   
/*     */   public lw(SocketAddress proxyAddress) {
/*  46 */     this(proxyAddress, (String)null);
/*     */   }
/*     */   
/*     */   public lw(SocketAddress proxyAddress, String username) {
/*  50 */     super(proxyAddress);
/*  51 */     if (username != null && username.isEmpty()) {
/*  52 */       username = null;
/*     */     }
/*  54 */     this.qdq = username;
/*     */   }
/*     */ 
/*     */   
/*     */   public String protocol() {
/*  59 */     return "socks4";
/*     */   }
/*     */ 
/*     */   
/*     */   public String authScheme() {
/*  64 */     return (this.qdq != null) ? "username" : "none";
/*     */   }
/*     */   
/*     */   public String njd() {
/*  68 */     return this.qdq;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void addCodec(ChannelHandlerContext ctx) throws Exception {
/*  73 */     ChannelPipeline p = ctx.pipeline();
/*  74 */     String name = ctx.name();
/*     */     
/*  76 */     Socks4ClientDecoder decoder = new Socks4ClientDecoder();
/*  77 */     p.addBefore(name, null, (ChannelHandler)decoder);
/*     */     
/*  79 */     this.yd = p.context((ChannelHandler)decoder).name();
/*  80 */     this.xmh = this.yd + ".encoder";
/*     */     
/*  82 */     p.addBefore(name, this.xmh, (ChannelHandler)Socks4ClientEncoder.INSTANCE);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void removeEncoder(ChannelHandlerContext ctx) throws Exception {
/*  87 */     ChannelPipeline p = ctx.pipeline();
/*  88 */     p.remove(this.xmh);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void removeDecoder(ChannelHandlerContext ctx) throws Exception {
/*  93 */     ChannelPipeline p = ctx.pipeline();
/*  94 */     p.remove(this.yd);
/*     */   }
/*     */   
/*     */   protected Object newInitialMessage(ChannelHandlerContext ctx) throws Exception {
/*     */     String rhost;
/*  99 */     InetSocketAddress raddr = destinationAddress();
/*     */     
/* 101 */     if (raddr.isUnresolved()) {
/* 102 */       rhost = raddr.getHostString();
/*     */     } else {
/* 104 */       rhost = raddr.getAddress().getHostAddress();
/*     */     } 
/* 106 */     return new DefaultSocks4CommandRequest(Socks4CommandType.CONNECT, rhost, raddr
/* 107 */         .getPort(), (this.qdq != null) ? this.qdq : "");
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean handleResponse(ChannelHandlerContext ctx, Object response) throws Exception {
/* 112 */     Socks4CommandResponse res = (Socks4CommandResponse)response;
/* 113 */     Socks4CommandStatus status = res.status();
/* 114 */     if (status == Socks4CommandStatus.SUCCESS) {
/* 115 */       return true;
/*     */     }
/*     */     
/* 118 */     throw new i(exceptionMessage("status: " + status));
/*     */   }
/*     */ }


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\lw.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */