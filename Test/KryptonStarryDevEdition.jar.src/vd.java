import com.mojang.blaze3d.buffers.Std140Builder;
import java.nio.ByteBuffer;
import net.minecraft.class_11280;

public class vd implements class_11280.class_11281 {
  public float vbqg;
  
  public float dsl;
  
  public float reo;
  
  public void method_71104(ByteBuffer paramByteBuffer) {
    Std140Builder.intoBuffer(paramByteBuffer).putVec2(this.vbqg, this.dsl).putFloat(this.reo);
  }
  
  public boolean equals(Object paramObject) {
    return false;
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\vd.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */