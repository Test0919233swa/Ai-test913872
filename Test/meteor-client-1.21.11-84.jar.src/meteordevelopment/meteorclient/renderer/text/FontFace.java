/*    */ package meteordevelopment.meteorclient.renderer.text;
/*    */ 
/*    */ import java.io.IOException;
/*    */ import java.nio.ByteBuffer;
/*    */ import java.nio.channels.ReadableByteChannel;
/*    */ import meteordevelopment.meteorclient.utils.files.ByteBufferUtils;
/*    */ import org.jspecify.annotations.NullMarked;
/*    */ import org.lwjgl.BufferUtils;
/*    */ 
/*    */ @NullMarked
/*    */ public abstract class FontFace {
/*    */   public final FontInfo info;
/*    */   
/*    */   protected FontFace(FontInfo info) {
/* 16 */     this.info = info;
/*    */   }
/*    */   
/*    */   public abstract ReadableByteChannel byteChannelForRead() throws IOException;
/*    */   
/*    */   public final ByteBuffer readToDirectByteBuffer() throws IOException {
/* 22 */     ReadableByteChannel channel = byteChannelForRead();
/*    */     try {
/* 23 */       ByteBuffer byteBuffer = ByteBufferUtils.readFully(channel, BufferUtils::createByteBuffer);
/* 24 */       if (channel != null)
/* 24 */         channel.close(); 
/*    */       return byteBuffer;
/*    */     } catch (Throwable throwable) {
/*    */       if (channel != null)
/*    */         try {
/*    */           channel.close();
/*    */         } catch (Throwable throwable1) {
/*    */           throwable.addSuppressed(throwable1);
/*    */         }  
/*    */       throw throwable;
/*    */     } 
/*    */   }
/*    */   
/*    */   public String toString() {
/* 29 */     return this.info.toString();
/*    */   }
/*    */ }


/* Location:              C:\Users\neonr\Downloads\meteor-client-1.21.11-84.jar!\meteordevelopment\meteorclient\renderer\text\FontFace.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */