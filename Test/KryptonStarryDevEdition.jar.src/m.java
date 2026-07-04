/*     */ import io.netty.channel.Channel;
/*     */ import io.netty.channel.ChannelDuplexHandler;
/*     */ import io.netty.channel.ChannelFutureListener;
/*     */ import io.netty.channel.ChannelHandlerContext;
/*     */ import io.netty.channel.ChannelPromise;
/*     */ import io.netty.channel.PendingWriteQueue;
/*     */ import io.netty.util.ReferenceCountUtil;
/*     */ import io.netty.util.concurrent.DefaultPromise;
/*     */ import io.netty.util.concurrent.EventExecutor;
/*     */ import io.netty.util.concurrent.Future;
/*     */ import io.netty.util.concurrent.GenericFutureListener;
/*     */ import io.netty.util.internal.ObjectUtil;
/*     */ import io.netty.util.internal.logging.InternalLogger;
/*     */ import io.netty.util.internal.logging.InternalLoggerFactory;
/*     */ import java.net.SocketAddress;
/*     */ import java.nio.channels.ConnectionPendingException;
/*     */ import java.util.concurrent.TimeUnit;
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
/*     */ public abstract class m
/*     */   extends ChannelDuplexHandler
/*     */ {
/*  43 */   private static final InternalLogger vxr = InternalLoggerFactory.getInstance(m.class);
/*     */ 
/*     */   
/*     */   private static final long ayc = 10000L;
/*     */ 
/*     */   
/*     */   static final String AUTH_NONE = "none";
/*     */ 
/*     */   
/*     */   private final SocketAddress aqs;
/*     */ 
/*     */   
/*     */   private volatile SocketAddress rkl;
/*     */   
/*  57 */   private volatile long gv = 10000L;
/*     */   
/*     */   private volatile ChannelHandlerContext mmc;
/*     */   private PendingWriteQueue cq;
/*     */   private boolean ycx;
/*     */   private boolean ao;
/*     */   private boolean khi;
/*  64 */   private final k hsw = new k(null);
/*     */   private Future<?> fqfx;
/*  66 */   private final ChannelFutureListener zxa = new pn(this);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected m(SocketAddress proxyAddress) {
/*  76 */     this.aqs = (SocketAddress)ObjectUtil.checkNotNull(proxyAddress, "proxyAddress");
/*     */   }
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
/*     */   public final <T extends SocketAddress> T proxyAddress() {
/*  94 */     return (T)this.aqs;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final <T extends SocketAddress> T destinationAddress() {
/* 102 */     return (T)this.rkl;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final boolean isConnected() {
/* 109 */     return this.hsw.isSuccess();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final Future<Channel> connectFuture() {
/* 117 */     return (Future<Channel>)this.hsw;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final long connectTimeoutMillis() {
/* 125 */     return this.gv;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void setConnectTimeoutMillis(long connectTimeoutMillis) {
/* 133 */     if (connectTimeoutMillis <= 0L) {
/* 134 */       connectTimeoutMillis = 0L;
/*     */     }
/*     */     
/* 137 */     this.gv = connectTimeoutMillis;
/*     */   }
/*     */ 
/*     */   
/*     */   public final void handlerAdded(ChannelHandlerContext ctx) throws Exception {
/* 142 */     this.mmc = ctx;
/* 143 */     addCodec(ctx);
/*     */     
/* 145 */     if (ctx.channel().isActive())
/*     */     {
/*     */       
/* 148 */       iiu(ctx);
/*     */     }
/*     */   }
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
/*     */   public final void connect(ChannelHandlerContext ctx, SocketAddress remoteAddress, SocketAddress localAddress, ChannelPromise promise) throws Exception {
/* 175 */     if (this.rkl != null) {
/* 176 */       promise.setFailure(new ConnectionPendingException());
/*     */       
/*     */       return;
/*     */     } 
/* 180 */     this.rkl = remoteAddress;
/* 181 */     ctx.connect(this.aqs, localAddress, promise);
/*     */   }
/*     */ 
/*     */   
/*     */   public final void channelActive(ChannelHandlerContext ctx) throws Exception {
/* 186 */     iiu(ctx);
/* 187 */     ctx.fireChannelActive();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void iiu(ChannelHandlerContext ctx) throws Exception {
/* 195 */     long connectTimeoutMillis = this.gv;
/* 196 */     if (connectTimeoutMillis > 0L) {
/* 197 */       this.fqfx = (Future<?>)ctx.executor().schedule(new unn(this), connectTimeoutMillis, TimeUnit.MILLISECONDS);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 207 */     Object initialMessage = newInitialMessage(ctx);
/* 208 */     if (initialMessage != null) {
/* 209 */       sendToProxyServer(initialMessage);
/*     */     }
/*     */     
/* 212 */     vum(ctx);
/*     */   }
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
/*     */   protected final void sendToProxyServer(Object msg) {
/* 227 */     this.mmc.writeAndFlush(msg).addListener((GenericFutureListener)this.zxa);
/*     */   }
/*     */ 
/*     */   
/*     */   public final void channelInactive(ChannelHandlerContext ctx) throws Exception {
/* 232 */     if (this.ycx) {
/* 233 */       ctx.fireChannelInactive();
/*     */     } else {
/*     */       
/* 236 */       ywo(new i(exceptionMessage("disconnected")));
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public final void exceptionCaught(ChannelHandlerContext ctx, Throwable cause) throws Exception {
/* 242 */     if (this.ycx) {
/* 243 */       ctx.fireExceptionCaught(cause);
/*     */     } else {
/*     */       
/* 246 */       ywo(cause);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public final void channelRead(ChannelHandlerContext ctx, Object msg) throws Exception {
/* 252 */     if (this.ycx) {
/*     */       
/* 254 */       this.ao = false;
/* 255 */       ctx.fireChannelRead(msg);
/*     */     } else {
/* 257 */       this.ao = true;
/* 258 */       Throwable cause = null;
/*     */       try {
/* 260 */         boolean done = handleResponse(ctx, msg);
/* 261 */         if (done) {
/* 262 */           zg();
/*     */         }
/* 264 */       } catch (Throwable t) {
/* 265 */         cause = t;
/*     */       } finally {
/* 267 */         ReferenceCountUtil.release(msg);
/* 268 */         if (cause != null) {
/* 269 */           ywo(cause);
/*     */         }
/*     */       } 
/*     */     } 
/*     */   }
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
/*     */   private void zg() {
/* 285 */     this.ycx = true;
/* 286 */     lue();
/*     */     
/* 288 */     if (!this.hsw.isDone()) {
/* 289 */       boolean removedCodec = true;
/*     */       
/* 291 */       removedCodec &= ceq();
/*     */       
/* 293 */       this.mmc.fireUserEventTriggered(new iu(
/* 294 */             protocol(), authScheme(), this.aqs, this.rkl));
/*     */       
/* 296 */       removedCodec &= qjz();
/*     */       
/* 298 */       if (removedCodec) {
/* 299 */         mqj();
/*     */         
/* 301 */         if (this.khi) {
/* 302 */           this.mmc.flush();
/*     */         }
/* 304 */         this.hsw.trySuccess(this.mmc.channel());
/*     */       } else {
/*     */         
/* 307 */         Exception cause = new i("failed to remove all codec handlers added by the proxy handler; bug?");
/*     */         
/* 309 */         whm(cause);
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   private boolean qjz() {
/*     */     try {
/* 316 */       removeDecoder(this.mmc);
/* 317 */       return true;
/* 318 */     } catch (Exception e) {
/* 319 */       vxr.warn("Failed to remove proxy decoders:", e);
/*     */ 
/*     */       
/* 322 */       return false;
/*     */     } 
/*     */   }
/*     */   private boolean ceq() {
/*     */     try {
/* 327 */       removeEncoder(this.mmc);
/* 328 */       return true;
/* 329 */     } catch (Exception e) {
/* 330 */       vxr.warn("Failed to remove proxy encoders:", e);
/*     */ 
/*     */       
/* 333 */       return false;
/*     */     } 
/*     */   }
/*     */   private void ywo(Throwable cause) {
/* 337 */     this.ycx = true;
/* 338 */     lue();
/*     */     
/* 340 */     if (!this.hsw.isDone()) {
/*     */       
/* 342 */       if (!(cause instanceof i))
/*     */       {
/* 344 */         cause = new i(exceptionMessage(cause.toString()), cause);
/*     */       }
/*     */       
/* 347 */       qjz();
/* 348 */       ceq();
/* 349 */       whm(cause);
/*     */     } 
/*     */   }
/*     */   
/*     */   private void whm(Throwable cause) {
/* 354 */     ivd(cause);
/* 355 */     this.hsw.tryFailure(cause);
/* 356 */     this.mmc.fireExceptionCaught(cause);
/* 357 */     this.mmc.close();
/*     */   }
/*     */   
/*     */   private void lue() {
/* 361 */     if (this.fqfx != null) {
/* 362 */       this.fqfx.cancel(false);
/* 363 */       this.fqfx = null;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected final String exceptionMessage(String msg) {
/* 372 */     if (msg == null) {
/* 373 */       msg = "";
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 383 */     StringBuilder buf = (new StringBuilder(128 + msg.length())).append(protocol()).append(", ").append(authScheme()).append(", ").append(this.aqs).append(" => ").append(this.rkl);
/* 384 */     if (!msg.isEmpty()) {
/* 385 */       buf.append(", ").append(msg);
/*     */     }
/*     */     
/* 388 */     return buf.toString();
/*     */   }
/*     */ 
/*     */   
/*     */   public final void channelReadComplete(ChannelHandlerContext ctx) throws Exception {
/* 393 */     if (this.ao) {
/* 394 */       this.ao = false;
/*     */       
/* 396 */       vum(ctx);
/*     */     } else {
/* 398 */       ctx.fireChannelReadComplete();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public final void write(ChannelHandlerContext ctx, Object msg, ChannelPromise promise) throws Exception {
/* 404 */     if (this.ycx) {
/* 405 */       mqj();
/* 406 */       ctx.write(msg, promise);
/*     */     } else {
/* 408 */       wsgw(ctx, msg, promise);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public final void flush(ChannelHandlerContext ctx) throws Exception {
/* 414 */     if (this.ycx) {
/* 415 */       mqj();
/* 416 */       ctx.flush();
/*     */     } else {
/* 418 */       this.khi = true;
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void vum(ChannelHandlerContext ctx) {
/* 423 */     if (!ctx.channel().config().isAutoRead()) {
/* 424 */       ctx.read();
/*     */     }
/*     */   }
/*     */   
/*     */   private void mqj() {
/* 429 */     if (this.cq != null) {
/* 430 */       this.cq.removeAndWriteAll();
/* 431 */       this.cq = null;
/*     */     } 
/*     */   }
/*     */   
/*     */   private void ivd(Throwable cause) {
/* 436 */     if (this.cq != null) {
/* 437 */       this.cq.removeAndFailAll(cause);
/* 438 */       this.cq = null;
/*     */     } 
/*     */   } public abstract String protocol(); public abstract String authScheme(); protected abstract void addCodec(ChannelHandlerContext paramChannelHandlerContext) throws Exception;
/*     */   protected abstract void removeEncoder(ChannelHandlerContext paramChannelHandlerContext) throws Exception;
/*     */   private void wsgw(ChannelHandlerContext ctx, Object msg, ChannelPromise promise) {
/* 443 */     PendingWriteQueue pendingWrites = this.cq;
/* 444 */     if (pendingWrites == null) {
/* 445 */       this.cq = pendingWrites = new PendingWriteQueue(ctx);
/*     */     }
/* 447 */     pendingWrites.add(msg, promise);
/*     */   }
/*     */   protected abstract void removeDecoder(ChannelHandlerContext paramChannelHandlerContext) throws Exception;
/*     */   protected abstract Object newInitialMessage(ChannelHandlerContext paramChannelHandlerContext) throws Exception;
/*     */   protected abstract boolean handleResponse(ChannelHandlerContext paramChannelHandlerContext, Object paramObject) throws Exception;
/*     */   private final class k extends DefaultPromise<Channel> { protected EventExecutor executor() {
/* 453 */       if (m.vyi(this.nhy) == null) {
/* 454 */         throw new IllegalStateException();
/*     */       }
/* 456 */       return m.vyi(this.nhy).executor();
/*     */     }
/*     */     
/*     */     private k(m this$0) {} }
/*     */ 
/*     */ }


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\m.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */