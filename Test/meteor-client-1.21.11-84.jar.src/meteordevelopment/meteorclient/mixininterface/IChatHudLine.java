package meteordevelopment.meteorclient.mixininterface;

import com.mojang.authlib.GameProfile;

public interface IChatHudLine {
  String meteor$getText();
  
  int meteor$getId();
  
  void meteor$setId(int paramInt);
  
  GameProfile meteor$getSender();
  
  void meteor$setSender(GameProfile paramGameProfile);
}


/* Location:              C:\Users\neonr\Downloads\meteor-client-1.21.11-84.jar!\meteordevelopment\meteorclient\mixininterface\IChatHudLine.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */