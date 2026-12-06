package goblinbob.mobends.core.util;

import com.google.gson.JsonParser;
import goblinbob.mobends.core.kumo.state.template.AnimatorTemplate;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;

public class GsonResources {
   private static Map<ResourceLocation, Object> cache = new HashMap();

   public GsonResources() {
   }

   public static void clearCache() {
      cache.clear();
   }

   public static AnimatorTemplate getAnimatorTemplate(ResourceLocation location) throws IOException {
      InputStream stream = Minecraft.getMinecraft().getResourceManager().getResource(location).getInputStream();
      if (cache.containsKey(location)) {
         return (AnimatorTemplate)cache.get(location);
      } else {
         AnimatorTemplate resource = AnimatorTemplate.read(JsonParser.parseReader(new InputStreamReader(stream)).getAsJsonObject());
         cache.put(location, resource);
         return resource;
      }
   }
}
