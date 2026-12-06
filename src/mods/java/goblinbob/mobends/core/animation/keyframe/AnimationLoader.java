package goblinbob.mobends.core.animation.keyframe;

import com.google.gson.JsonParser;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;

public class AnimationLoader {
   private static Map<String, KeyframeAnimation> internalRegistry = new HashMap();
   private static Map<ResourceLocation, KeyframeAnimation> cachedAnimations = new HashMap();

   public AnimationLoader() {
   }

   public static void clearCache() {
      internalRegistry.clear();
      cachedAnimations.clear();
   }

   public static KeyframeAnimation loadFromString(String animationJson) {
      return KeyframeAnimation.read(JsonParser.parseString(animationJson).getAsJsonObject());
   }

   public static KeyframeAnimation loadFromResource(ResourceLocation location) throws IOException {
      InputStream stream = Minecraft.getMinecraft().getResourceManager().getResource(location).getInputStream();
      if (cachedAnimations.containsKey(location)) {
         return (KeyframeAnimation)cachedAnimations.get(location);
      } else {
         KeyframeAnimation animation = null;
         if (location.getResourcePath().endsWith(".json")) {
            animation = KeyframeAnimation.read(JsonParser.parseReader(new InputStreamReader(stream)).getAsJsonObject());
         } else {
            animation = BinaryAnimationLoader.loadFromBinaryInputStream(stream);
         }

         if (animation != null) {
            cachedAnimations.put(location, animation);
         }

         return animation;
      }
   }

   public static KeyframeAnimation loadFromPath(String key) throws IOException {
      int colonIndex = key.indexOf(":");
      if (colonIndex != -1) {
         String domain = key.substring(0, colonIndex);
         String path = key.substring(colonIndex + 1);
         return loadFromResource(new ResourceLocation(domain, path));
      } else {
         return (KeyframeAnimation)internalRegistry.get(key);
      }
   }
}
