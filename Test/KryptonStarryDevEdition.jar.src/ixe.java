import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.vertex.VertexFormat;
import dev.krypton.mixin.RenderPipelineBuilderAccessor;
import net.minecraft.class_10789;
import net.minecraft.class_2960;

public class ixe {
  public RenderPipeline.Builder jtg = RenderPipeline.builder(new RenderPipeline.Snippet[0]);
  
  public boolean ibc;
  
  public ixe(RenderPipeline.Snippet... paramVarArgs) {
    for (RenderPipeline.Snippet snippet : paramVarArgs)
      ((RenderPipelineBuilderAccessor)this.jtg).invokeWithSnippet(snippet); 
  }
  
  public ixe fyx() {
    this.ibc = true;
    return this;
  }
  
  public ixe gam(class_2960 paramclass_2960) {
    this.jtg.withLocation(paramclass_2960);
    return this;
  }
  
  public ixe oli(VertexFormat paramVertexFormat, VertexFormat.class_5596 paramclass_5596) {
    this.jtg.withVertexFormat(paramVertexFormat, paramclass_5596);
    return this;
  }
  
  public ixe thj(class_2960 paramclass_2960) {
    this.jtg.withVertexShader(paramclass_2960);
    return this;
  }
  
  public ixe ptz(class_2960 paramclass_2960) {
    this.jtg.withFragmentShader(paramclass_2960);
    return this;
  }
  
  public ixe inz(String paramString) {
    this.jtg.withSampler(paramString);
    return this;
  }
  
  public ixe pp(String paramString, class_10789 paramclass_10789) {
    this.jtg.withUniform(paramString, paramclass_10789);
    return this;
  }
  
  public ixe miv(DepthTestFunction paramDepthTestFunction) {
    this.jtg.withDepthTestFunction(paramDepthTestFunction);
    return this;
  }
  
  public ixe sc(boolean paramBoolean) {
    this.jtg.withDepthWrite(paramBoolean);
    return this;
  }
  
  public ixe ybeh(BlendFunction paramBlendFunction) {
    this.jtg.withBlend(paramBlendFunction);
    return this;
  }
  
  public ixe ok(boolean paramBoolean) {
    this.jtg.withCull(paramBoolean);
    return this;
  }
  
  public RenderPipeline wtq() {
    RenderPipeline renderPipeline = this.jtg.build();
    ((jm)renderPipeline).obu(this.ibc);
    return renderPipeline;
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\ixe.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */