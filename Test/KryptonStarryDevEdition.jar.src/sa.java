import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.AddressMode;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.TextureFormat;
import java.nio.ByteBuffer;
import net.minecraft.class_1011;
import net.minecraft.class_1044;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.BufferUtils;
import org.lwjgl.system.MemoryUtil;

public class sa extends class_1044 {
  public sa(int paramInt1, int paramInt2, TextureFormat paramTextureFormat, FilterMode paramFilterMode1, FilterMode paramFilterMode2) {
    this.field_56974 = RenderSystem.getDevice().createTexture("", 15, paramTextureFormat, paramInt1, paramInt2, 1, 1);
    this.field_63613 = RenderSystem.getSamplerCache().method_75293(AddressMode.REPEAT, AddressMode.REPEAT, paramFilterMode1, paramFilterMode2, false);
    this.field_60597 = RenderSystem.getDevice().createTextureView(this.field_56974);
  }
  
  public int qxv() {
    return method_68004().getWidth(0);
  }
  
  public int nb() {
    return method_68004().getHeight(0);
  }
  
  public void rp(byte[] paramArrayOfbyte) {
    plc(BufferUtils.createByteBuffer(paramArrayOfbyte.length).put(paramArrayOfbyte));
  }
  
  public void plc(ByteBuffer paramByteBuffer) {
    class_1011 class_1011 = vug();
    paramByteBuffer.rewind();
    MemoryUtil.memCopy(MemoryUtil.memAddress(paramByteBuffer), class_1011.method_67769(), paramByteBuffer.remaining());
    RenderSystem.getDevice().createCommandEncoder().writeToTexture(this.field_56974, class_1011);
    class_1011.close();
  }
  
  @NotNull
  public class_1011 vug() {
    switch (vw.sd[this.field_56974.getFormat().ordinal()]) {
      case 1:
      
      case 2:
      
    } 
    throw new IllegalArgumentException();
  }
  
  static {
  
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\sa.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */