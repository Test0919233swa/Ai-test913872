package dev.krypton.mixin;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin({RenderPipeline.Builder.class})
public interface RenderPipelineBuilderAccessor {
  @Invoker("withSnippet")
  void invokeWithSnippet(RenderPipeline.Snippet paramSnippet);
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\dev\krypton\mixin\RenderPipelineBuilderAccessor.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */