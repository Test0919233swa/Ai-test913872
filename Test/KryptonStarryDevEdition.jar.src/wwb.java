import com.mojang.blaze3d.buffers.Std140Builder;
import java.nio.ByteBuffer;
import net.minecraft.class_11280;

public class wwb implements class_11280.class_11281 {
  public float sto;
  
  public float wo;
  
  public float ljs;
  
  public float gdj;
  
  public float amx;
  
  public float gwt;
  
  public float ifj;
  
  public float agn;
  
  public float cju;
  
  public float hml;
  
  public float mhf;
  
  public void method_71104(ByteBuffer paramByteBuffer) {
    Std140Builder.intoBuffer(paramByteBuffer).putVec4(this.sto, this.wo, this.ljs, this.gdj).putVec4(this.amx, this.gwt, this.ifj, this.agn).putVec4(this.cju, this.hml, this.mhf, 0.0F);
  }
  
  public boolean equals(Object paramObject) {
    return false;
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\wwb.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */