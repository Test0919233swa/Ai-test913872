package dev.krypton.mixin;

import bll;
import fk;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelPipeline;
import java.net.InetSocketAddress;
import km;
import lw;
import mdl;
import net.minecraft.class_2535;
import net.minecraft.class_2547;
import net.minecraft.class_2596;
import net.minecraft.class_2598;
import net.minecraft.class_8762;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pz;
import un;
import xk;

@Mixin({class_2535.class})
public class ClientConnectionMixin {
  @Inject(method = {"method_10759"}, at = {@At("HEAD")}, cancellable = true)
  private static <T extends class_2547> void onPacketReceive(class_2596<T> paramclass_2596, class_2547 paramclass_2547, CallbackInfo paramCallbackInfo) {
    fk fk = new fk(paramclass_2596);
    mdl.ae((bll)fk);
    if (fk.ay())
      paramCallbackInfo.cancel(); 
  }
  
  @Inject(method = {"method_10743(Lnet/minecraft/class_2596;)V"}, at = {@At("HEAD")}, cancellable = true)
  private void onPacketSend(class_2596<?> paramclass_2596, CallbackInfo paramCallbackInfo) {
    km km = new km(paramclass_2596);
    mdl.ae((bll)km);
    if (km.ay())
      paramCallbackInfo.cancel(); 
  }
  
  @Inject(method = {"method_48311"}, at = {@At("RETURN")}, require = 0)
  private static void injectProxy(ChannelPipeline paramChannelPipeline, class_2598 paramclass_2598, boolean paramBoolean, class_8762 paramclass_8762, CallbackInfo paramCallbackInfo) {
    int i;
    if (paramclass_2598 != class_2598.field_11942 || paramBoolean)
      return; 
    xk xk = xk.wep();
    if (xk == null || !xk.pbm() || xk.kxe.kk().isBlank())
      return; 
    try {
      i = Integer.parseInt(xk.mto.kk().trim());
    } catch (NumberFormatException numberFormatException) {
      return;
    } 
    if (i < 1 || i > 65535)
      return; 
    InetSocketAddress inetSocketAddress = new InetSocketAddress(xk.kxe.kk(), i);
    String str1 = xk.erd.kk();
    String str2 = xk.eph.kk();
    if (xk.uhu.zke((Enum)pz.ktd)) {
      paramChannelPipeline.addFirst("socks-proxy", str1.isBlank() ? (ChannelHandler)new lw(inetSocketAddress) : (ChannelHandler)new lw(inetSocketAddress, str1));
    } else {
      paramChannelPipeline.addFirst("socks-proxy", str1.isBlank() ? (ChannelHandler)new un(inetSocketAddress) : (ChannelHandler)new un(inetSocketAddress, str1, str2));
    } 
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\dev\krypton\mixin\ClientConnectionMixin.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */