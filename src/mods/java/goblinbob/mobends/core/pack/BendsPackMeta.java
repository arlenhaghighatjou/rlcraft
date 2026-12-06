package goblinbob.mobends.core.pack;

import com.google.gson.JsonObject;
import goblinbob.mobends.core.kumo.KumoSerializer;

public class BendsPackMeta {
   String key;
   String displayName;
   String author;
   String description;
   String downloadUrl;

   public BendsPackMeta() {
   }

   public static BendsPackMeta read(JsonObject json) {
      BendsPackMeta meta = new BendsPackMeta();
      meta.key = KumoSerializer.readString(json, "key", (String)null);
      meta.displayName = KumoSerializer.readString(json, "displayName", (String)null);
      meta.author = KumoSerializer.readString(json, "author", (String)null);
      meta.description = KumoSerializer.readString(json, "description", (String)null);
      meta.downloadUrl = KumoSerializer.readString(json, "downloadUrl", (String)null);
      return meta;
   }
}
