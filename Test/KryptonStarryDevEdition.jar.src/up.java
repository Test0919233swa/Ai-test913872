import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.TextureFormat;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import org.lwjgl.BufferUtils;
import org.lwjgl.stb.STBTTFontinfo;
import org.lwjgl.stb.STBTTPackContext;
import org.lwjgl.stb.STBTTPackRange;
import org.lwjgl.stb.STBTTPackedchar;
import org.lwjgl.stb.STBTruetype;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.Struct;

public class up {
  public static int xbn = 2048;
  
  public sa txx;
  
  public int rf;
  
  public float jwn;
  
  public float aij;
  
  public Int2ObjectOpenHashMap yii = new Int2ObjectOpenHashMap();
  
  public up(ByteBuffer paramByteBuffer, int paramInt) {
    this.rf = paramInt;
    STBTTFontinfo sTBTTFontinfo = STBTTFontinfo.create();
    STBTruetype.stbtt_InitFont(sTBTTFontinfo, paramByteBuffer);
    ByteBuffer byteBuffer = BufferUtils.createByteBuffer(4194304);
    STBTTPackedchar.Buffer[] arrayOfBuffer = { STBTTPackedchar.create(95), STBTTPackedchar.create(96), STBTTPackedchar.create(128), STBTTPackedchar.create(144), STBTTPackedchar.create(256), STBTTPackedchar.create(1) };
    STBTTPackContext sTBTTPackContext = STBTTPackContext.create();
    STBTruetype.stbtt_PackBegin(sTBTTPackContext, byteBuffer, 2048, 2048, 0, 1);
    STBTTPackRange.Buffer buffer = STBTTPackRange.create(arrayOfBuffer.length);
    buffer.put((Struct)STBTTPackRange.create().set(paramInt, 32, null, 95, arrayOfBuffer[0], (byte)2, (byte)2));
    buffer.put((Struct)STBTTPackRange.create().set(paramInt, 160, null, 96, arrayOfBuffer[1], (byte)2, (byte)2));
    buffer.put((Struct)STBTTPackRange.create().set(paramInt, 256, null, 128, arrayOfBuffer[2], (byte)2, (byte)2));
    buffer.put((Struct)STBTTPackRange.create().set(paramInt, 880, null, 144, arrayOfBuffer[3], (byte)2, (byte)2));
    buffer.put((Struct)STBTTPackRange.create().set(paramInt, 1024, null, 256, arrayOfBuffer[4], (byte)2, (byte)2));
    buffer.put((Struct)STBTTPackRange.create().set(paramInt, 8734, null, 1, arrayOfBuffer[5], (byte)2, (byte)2));
    buffer.flip();
    STBTruetype.stbtt_PackFontRanges(sTBTTPackContext, paramByteBuffer, 0, buffer);
    STBTruetype.stbtt_PackEnd(sTBTTPackContext);
    this.txx = new sa(2048, 2048, TextureFormat.RED8, FilterMode.LINEAR, FilterMode.LINEAR);
    this.txx.plc(byteBuffer);
    this.jwn = STBTruetype.stbtt_ScaleForPixelHeight(sTBTTFontinfo, paramInt);
    MemoryStack memoryStack = MemoryStack.stackPush();
    try {
      IntBuffer intBuffer = memoryStack.mallocInt(1);
      STBTruetype.stbtt_GetFontVMetrics(sTBTTFontinfo, intBuffer, null, null);
      this.aij = intBuffer.get(0);
      if (memoryStack != null)
        memoryStack.close(); 
    } catch (Throwable throwable) {
      if (memoryStack != null)
        try {
          memoryStack.close();
        } catch (Throwable throwable1) {
          throwable.addSuppressed(throwable1);
        }  
      throw throwable;
    } 
    for (byte b = 0; b < arrayOfBuffer.length; b++) {
      STBTTPackedchar.Buffer buffer1 = arrayOfBuffer[b];
      int i = ((STBTTPackRange)buffer.get(b)).first_unicode_codepoint_in_range();
      for (byte b1 = 0; b1 < buffer1.capacity(); b1++) {
        STBTTPackedchar sTBTTPackedchar = (STBTTPackedchar)buffer1.get(b1);
        float f1 = 4.8828125E-4F;
        float f2 = 4.8828125E-4F;
        this.yii.put(b1 + i, new lyc(sTBTTPackedchar.xoff(), sTBTTPackedchar.yoff(), sTBTTPackedchar.xoff2(), sTBTTPackedchar.yoff2(), sTBTTPackedchar.x0() * f1, sTBTTPackedchar.y0() * f2, sTBTTPackedchar.x1() * f1, sTBTTPackedchar.y1() * f2, sTBTTPackedchar.xadvance()));
      } 
    } 
  }
  
  public double uwz(String paramString, int paramInt) {
    double d = 0.0D;
    for (byte b = 0; b < paramInt; b++) {
      char c = paramString.charAt(b);
      lyc lyc = (lyc)this.yii.get(c);
      if (lyc == null)
        lyc = (lyc)this.yii.get(32); 
      d += lyc.ybr;
    } 
    return d;
  }
  
  public int aul() {
    return this.rf;
  }
  
  public double xdg(xcl paramxcl, String paramString, double paramDouble1, double paramDouble2, pw parampw, double paramDouble3) {
    paramDouble2 += (this.aij * this.jwn) * paramDouble3;
    int i = paramString.length();
    paramxcl.fyg(i * 4, i * 6);
    for (byte b = 0; b < i; b++) {
      char c = paramString.charAt(b);
      lyc lyc = (lyc)this.yii.get(c);
      if (lyc == null)
        lyc = (lyc)this.yii.get(32); 
      paramxcl.uhx(paramxcl.dky(paramDouble1 + lyc.rlw * paramDouble3, paramDouble2 + lyc.ui * paramDouble3).dky(lyc.irv, lyc.yzd).arf(parampw).zea(), paramxcl.dky(paramDouble1 + lyc.rlw * paramDouble3, paramDouble2 + lyc.wo * paramDouble3).dky(lyc.irv, lyc.zi).arf(parampw).zea(), paramxcl.dky(paramDouble1 + lyc.sto * paramDouble3, paramDouble2 + lyc.wo * paramDouble3).dky(lyc.sjn, lyc.zi).arf(parampw).zea(), paramxcl.dky(paramDouble1 + lyc.sto * paramDouble3, paramDouble2 + lyc.ui * paramDouble3).dky(lyc.sjn, lyc.yzd).arf(parampw).zea());
      paramDouble1 += lyc.ybr * paramDouble3;
    } 
    return paramDouble1;
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar\\up.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */