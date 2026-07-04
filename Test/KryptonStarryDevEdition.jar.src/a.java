/*     */ import io.netty.buffer.ByteBuf;
/*     */ import io.netty.buffer.Unpooled;
/*     */ import io.netty.channel.ChannelHandler;
/*     */ import io.netty.channel.ChannelHandlerContext;
/*     */ import io.netty.channel.ChannelInboundHandler;
/*     */ import io.netty.channel.ChannelOutboundHandler;
/*     */ import io.netty.channel.ChannelPipeline;
/*     */ import io.netty.channel.ChannelPromise;
/*     */ import io.netty.handler.codec.base64.Base64;
/*     */ import io.netty.handler.codec.http.DefaultFullHttpRequest;
/*     */ import io.netty.handler.codec.http.HttpClientCodec;
/*     */ import io.netty.handler.codec.http.HttpHeaderNames;
/*     */ import io.netty.handler.codec.http.HttpHeaders;
/*     */ import io.netty.handler.codec.http.HttpMethod;
/*     */ import io.netty.handler.codec.http.HttpResponse;
/*     */ import io.netty.handler.codec.http.HttpResponseStatus;
/*     */ import io.netty.handler.codec.http.HttpUtil;
/*     */ import io.netty.handler.codec.http.HttpVersion;
/*     */ import io.netty.util.AsciiString;
/*     */ import io.netty.util.CharsetUtil;
/*     */ import io.netty.util.internal.ObjectUtil;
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
/*     */ public final class a
/*     */   extends m
/*     */ {
/*     */   private static final String ln = "http";
/*     */   private static final String sy = "basic";
/*     */   private final pb lg;
/*     */   private final String qdq;
/*     */   private final String sx;
/*     */   private final CharSequence kc;
/*     */   private final HttpHeaders we;
/*     */   private final boolean kzm;
/*     */   private HttpResponseStatus dj;
/*     */   private HttpHeaders xe;
/*     */   
/*     */   public a(SocketAddress proxyAddress) {
/*  75 */     this(proxyAddress, (HttpHeaders)null);
/*     */   }
/*     */   
/*     */   public a(SocketAddress proxyAddress, HttpHeaders headers) {
/*  79 */     this(proxyAddress, headers, false);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public a(SocketAddress proxyAddress, HttpHeaders headers, boolean ignoreDefaultPortsInConnectHostHeader) {
/*  85 */     super(proxyAddress); this.lg = new pb(null);
/*  86 */     this.qdq = null;
/*  87 */     this.sx = null;
/*  88 */     this.kc = null;
/*  89 */     this.we = headers;
/*  90 */     this.kzm = ignoreDefaultPortsInConnectHostHeader;
/*     */   }
/*     */   
/*     */   public a(SocketAddress proxyAddress, String username, String password) {
/*  94 */     this(proxyAddress, username, password, (HttpHeaders)null);
/*     */   }
/*     */ 
/*     */   
/*     */   public a(SocketAddress proxyAddress, String username, String password, HttpHeaders headers) {
/*  99 */     this(proxyAddress, username, password, headers, false);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public a(SocketAddress proxyAddress, String username, String password, HttpHeaders headers, boolean ignoreDefaultPortsInConnectHostHeader) {
/* 107 */     super(proxyAddress); ByteBuf authzBase64; this.lg = new pb(null);
/* 108 */     this.qdq = (String)ObjectUtil.checkNotNull(username, "username");
/* 109 */     this.sx = (String)ObjectUtil.checkNotNull(password, "password");
/*     */     
/* 111 */     ByteBuf authz = Unpooled.copiedBuffer(username + ':' + password, CharsetUtil.UTF_8);
/*     */     
/*     */     try {
/* 114 */       authzBase64 = Base64.encode(authz, false);
/*     */     } finally {
/* 116 */       authz.release();
/*     */     } 
/*     */     try {
/* 119 */       this.kc = (CharSequence)new AsciiString("Basic " + authzBase64.toString(CharsetUtil.US_ASCII));
/*     */     } finally {
/* 121 */       authzBase64.release();
/*     */     } 
/*     */     
/* 124 */     this.we = headers;
/* 125 */     this.kzm = ignoreDefaultPortsInConnectHostHeader;
/*     */   }
/*     */ 
/*     */   
/*     */   public String protocol() {
/* 130 */     return "http";
/*     */   }
/*     */ 
/*     */   
/*     */   public String authScheme() {
/* 135 */     return (this.kc != null) ? "basic" : "none";
/*     */   }
/*     */   
/*     */   public String mx() {
/* 139 */     return this.qdq;
/*     */   }
/*     */   
/*     */   public String ek() {
/* 143 */     return this.sx;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void addCodec(ChannelHandlerContext ctx) throws Exception {
/* 148 */     ChannelPipeline p = ctx.pipeline();
/* 149 */     String name = ctx.name();
/* 150 */     p.addBefore(name, null, (ChannelHandler)this.lg);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void removeEncoder(ChannelHandlerContext ctx) throws Exception {
/* 155 */     this.lg.wu.removeOutboundHandler();
/*     */   }
/*     */ 
/*     */   
/*     */   protected void removeDecoder(ChannelHandlerContext ctx) throws Exception {
/* 160 */     this.lg.wu.removeInboundHandler();
/*     */   }
/*     */ 
/*     */   
/*     */   protected Object newInitialMessage(ChannelHandlerContext ctx) throws Exception {
/* 165 */     InetSocketAddress raddr = destinationAddress();
/*     */     
/* 167 */     String hostString = HttpUtil.formatHostnameForHttp(raddr);
/* 168 */     int port = raddr.getPort();
/* 169 */     String url = hostString + ":" + port;
/* 170 */     String hostHeader = (this.kzm && (port == 80 || port == 443)) ? hostString : url;
/*     */ 
/*     */ 
/*     */     
/* 174 */     DefaultFullHttpRequest defaultFullHttpRequest = new DefaultFullHttpRequest(HttpVersion.HTTP_1_1, HttpMethod.CONNECT, url, Unpooled.EMPTY_BUFFER, false);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 179 */     defaultFullHttpRequest.headers().set((CharSequence)HttpHeaderNames.HOST, hostHeader);
/*     */     
/* 181 */     if (this.kc != null) {
/* 182 */       defaultFullHttpRequest.headers().set((CharSequence)HttpHeaderNames.PROXY_AUTHORIZATION, this.kc);
/*     */     }
/*     */     
/* 185 */     if (this.we != null) {
/* 186 */       defaultFullHttpRequest.headers().add(this.we);
/*     */     }
/*     */     
/* 189 */     return defaultFullHttpRequest;
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean handleResponse(ChannelHandlerContext ctx, Object response) throws Exception {
/* 194 */     if (response instanceof HttpResponse) {
/* 195 */       if (this.dj != null) {
/* 196 */         throw new pq(exceptionMessage("too many responses"), null);
/*     */       }
/* 198 */       HttpResponse res = (HttpResponse)response;
/* 199 */       this.dj = res.status();
/* 200 */       this.xe = res.headers();
/*     */     } 
/*     */     
/* 203 */     boolean finished = response instanceof io.netty.handler.codec.http.LastHttpContent;
/* 204 */     if (finished) {
/* 205 */       if (this.dj == null) {
/* 206 */         throw new pq(exceptionMessage("missing response"), this.xe);
/*     */       }
/* 208 */       if (this.dj.code() != 200) {
/* 209 */         throw new pq(exceptionMessage("status: " + this.dj), this.xe);
/*     */       }
/*     */     } 
/*     */     
/* 213 */     return finished;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static final class pq
/*     */     extends i
/*     */   {
/*     */     private static final long d = -8824334609292146066L;
/*     */ 
/*     */     
/*     */     private final HttpHeaders b;
/*     */ 
/*     */ 
/*     */     
/*     */     public pq(String message, HttpHeaders headers) {
/* 229 */       super(message);
/* 230 */       this.b = headers;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public HttpHeaders z() {
/* 237 */       return this.b;
/*     */     }
/*     */   }
/*     */   
/*     */   private static final class pb implements ChannelInboundHandler, ChannelOutboundHandler {
/* 242 */     final HttpClientCodec wu = new HttpClientCodec();
/*     */ 
/*     */     
/*     */     public void handlerAdded(ChannelHandlerContext ctx) throws Exception {
/* 246 */       this.wu.handlerAdded(ctx);
/*     */     }
/*     */ 
/*     */     
/*     */     public void handlerRemoved(ChannelHandlerContext ctx) throws Exception {
/* 251 */       this.wu.handlerRemoved(ctx);
/*     */     }
/*     */ 
/*     */     
/*     */     public void exceptionCaught(ChannelHandlerContext ctx, Throwable cause) throws Exception {
/* 256 */       this.wu.exceptionCaught(ctx, cause);
/*     */     }
/*     */ 
/*     */     
/*     */     public void channelRegistered(ChannelHandlerContext ctx) throws Exception {
/* 261 */       this.wu.channelRegistered(ctx);
/*     */     }
/*     */ 
/*     */     
/*     */     public void channelUnregistered(ChannelHandlerContext ctx) throws Exception {
/* 266 */       this.wu.channelUnregistered(ctx);
/*     */     }
/*     */ 
/*     */     
/*     */     public void channelActive(ChannelHandlerContext ctx) throws Exception {
/* 271 */       this.wu.channelActive(ctx);
/*     */     }
/*     */ 
/*     */     
/*     */     public void channelInactive(ChannelHandlerContext ctx) throws Exception {
/* 276 */       this.wu.channelInactive(ctx);
/*     */     }
/*     */ 
/*     */     
/*     */     public void channelRead(ChannelHandlerContext ctx, Object msg) throws Exception {
/* 281 */       this.wu.channelRead(ctx, msg);
/*     */     }
/*     */ 
/*     */     
/*     */     public void channelReadComplete(ChannelHandlerContext ctx) throws Exception {
/* 286 */       this.wu.channelReadComplete(ctx);
/*     */     }
/*     */ 
/*     */     
/*     */     public void userEventTriggered(ChannelHandlerContext ctx, Object evt) throws Exception {
/* 291 */       this.wu.userEventTriggered(ctx, evt);
/*     */     }
/*     */ 
/*     */     
/*     */     public void channelWritabilityChanged(ChannelHandlerContext ctx) throws Exception {
/* 296 */       this.wu.channelWritabilityChanged(ctx);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public void bind(ChannelHandlerContext ctx, SocketAddress localAddress, ChannelPromise promise) throws Exception {
/* 302 */       this.wu.bind(ctx, localAddress, promise);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public void connect(ChannelHandlerContext ctx, SocketAddress remoteAddress, SocketAddress localAddress, ChannelPromise promise) throws Exception {
/* 308 */       this.wu.connect(ctx, remoteAddress, localAddress, promise);
/*     */     }
/*     */ 
/*     */     
/*     */     public void disconnect(ChannelHandlerContext ctx, ChannelPromise promise) throws Exception {
/* 313 */       this.wu.disconnect(ctx, promise);
/*     */     }
/*     */ 
/*     */     
/*     */     public void close(ChannelHandlerContext ctx, ChannelPromise promise) throws Exception {
/* 318 */       this.wu.close(ctx, promise);
/*     */     }
/*     */ 
/*     */     
/*     */     public void deregister(ChannelHandlerContext ctx, ChannelPromise promise) throws Exception {
/* 323 */       this.wu.deregister(ctx, promise);
/*     */     }
/*     */ 
/*     */     
/*     */     public void read(ChannelHandlerContext ctx) throws Exception {
/* 328 */       this.wu.read(ctx);
/*     */     }
/*     */ 
/*     */     
/*     */     public void write(ChannelHandlerContext ctx, Object msg, ChannelPromise promise) throws Exception {
/* 333 */       this.wu.write(ctx, msg, promise);
/*     */     }
/*     */ 
/*     */     
/*     */     public void flush(ChannelHandlerContext ctx) throws Exception {
/* 338 */       this.wu.flush(ctx);
/*     */     }
/*     */     
/*     */     private pb() {}
/*     */   }
/*     */ }


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\a.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */