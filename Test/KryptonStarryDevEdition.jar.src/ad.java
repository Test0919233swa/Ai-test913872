import com.mojang.blaze3d.buffers.Std140Builder;
import java.nio.ByteBuffer;
import net.minecraft.class_11280;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;

public class ad implements class_11280.class_11281 {
  public Matrix4f zl;
  
  public Matrix4f vtb;
  
  public void method_71104(ByteBuffer paramByteBuffer) {
    Std140Builder.intoBuffer(paramByteBuffer).putMat4f((Matrix4fc)this.zl).putMat4f((Matrix4fc)this.vtb);
  }
  
  public boolean equals(Object paramObject) {
    return false;
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\ad.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */