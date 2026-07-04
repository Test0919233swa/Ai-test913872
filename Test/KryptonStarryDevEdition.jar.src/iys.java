import com.mojang.blaze3d.buffers.Std140Builder;
import java.nio.ByteBuffer;
import net.minecraft.class_11280;

public class iys implements class_11280.class_11281 {
  public float sto;
  
  public float wo;
  
  public float ljs;
  
  public float gdj;
  
  public float amx;
  
  public float gwt;
  
  public float ifj;
  
  public float agn;
  
  public pw sji;
  
  public pw rax;
  
  public pw tgl;
  
  public float ga;
  
  public float cju;
  
  public float hml;
  
  public float hua;
  
  public void method_71104(ByteBuffer paramByteBuffer) {
    Std140Builder.intoBuffer(paramByteBuffer).putVec4(this.sto, this.wo, this.ljs, this.gdj).putVec4(this.amx, this.gwt, this.ifj, this.agn).putVec4(this.sji.kfl / 255.0F, this.sji.smq / 255.0F, this.sji.gx / 255.0F, this.sji.qg / 255.0F).putVec4(this.rax.kfl / 255.0F, this.rax.smq / 255.0F, this.rax.gx / 255.0F, this.rax.qg / 255.0F).putVec4(this.tgl.kfl / 255.0F, this.tgl.smq / 255.0F, this.tgl.gx / 255.0F, this.tgl.qg / 255.0F).putVec4(this.ga, this.cju, this.hml, this.hua);
  }
  
  public boolean equals(Object paramObject) {
    return false;
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\iys.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */