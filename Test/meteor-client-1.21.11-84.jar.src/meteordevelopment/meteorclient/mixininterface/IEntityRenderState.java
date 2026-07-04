package meteordevelopment.meteorclient.mixininterface;

import net.minecraft.class_1297;
import org.jetbrains.annotations.Nullable;

public interface IEntityRenderState {
  @Nullable("EntityCulling mod can prevent the code that sets the entity from running")
  class_1297 meteor$getEntity();
  
  void meteor$setEntity(class_1297 paramclass_1297);
}


/* Location:              C:\Users\neonr\Downloads\meteor-client-1.21.11-84.jar!\meteordevelopment\meteorclient\mixininterface\IEntityRenderState.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */