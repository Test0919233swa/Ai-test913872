package dev.zaladrion.mixin;

import dev.zaladrion.event.EventBus;
import dev.zaladrion.event.events.ChatEvent;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.network.message.SignedMessage;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPlayNetworkHandler.class)
public class ClientPlayNetworkHandlerMixin {
    @Inject(method = "onChatMessage", at = @At("HEAD"), cancellable = true)
    private void onChatMessage(SignedMessage message, CallbackInfo ci) {
        ChatEvent event = new ChatEvent(message.getContent().getString());
        EventBus.post(event);
        if (event.isCancelled()) {
            ci.cancel();
        }
    }
}
