package meteordevelopment.meteorclient.commands.commands;

import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.minecraft.class_746;

@FunctionalInterface
interface PlayerConsumer {
  void accept(class_746 paramclass_746) throws CommandSyntaxException;
}


/* Location:              C:\Users\neonr\Downloads\meteor-client-1.21.11-84.jar!\meteordevelopment\meteorclient\commands\commands\DropCommand$PlayerConsumer.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */