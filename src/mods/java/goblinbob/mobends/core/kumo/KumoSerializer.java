package goblinbob.mobends.core.kumo;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;
import java.util.function.Function;

public class KumoSerializer {
   private KumoSerializer() {
   }

   public static boolean has(JsonObject json, String key) {
      return json.has(key) && !json.get(key).isJsonNull();
   }

   public static String readString(JsonObject json, String key, String fallback) {
      return has(json, key) ? json.get(key).getAsString() : fallback;
   }

   public static int readInt(JsonObject json, String key, int fallback) {
      return has(json, key) ? json.get(key).getAsInt() : fallback;
   }

   public static float readFloat(JsonObject json, String key, float fallback) {
      return has(json, key) ? json.get(key).getAsFloat() : fallback;
   }

   public static boolean readBoolean(JsonObject json, String key, boolean fallback) {
      return has(json, key) ? json.get(key).getAsBoolean() : fallback;
   }

   public static <E extends Enum<E>> E readEnum(JsonObject json, String key, E[] values, E fallback) {
      if (!has(json, key)) {
         return fallback;
      }

      String name = json.get(key).getAsString();

      for(int i = 0; i < values.length; ++i) {
         if (values[i].name().equals(name)) {
            return values[i];
         }
      }

      return null;
   }

   public static <T> T readObject(JsonObject json, String key, Function<JsonObject, T> reader) {
      return has(json, key) ? reader.apply(json.getAsJsonObject(key)) : null;
   }

   public static <T> List<T> readList(JsonObject json, String key, Function<JsonObject, T> reader) {
      if (!has(json, key)) {
         return null;
      }

      JsonArray array = json.getAsJsonArray(key);
      List<T> list = new ArrayList(array.size());

      for(int i = 0; i < array.size(); ++i) {
         JsonElement element = array.get(i);
         list.add(element.isJsonNull() ? null : reader.apply(element.getAsJsonObject()));
      }

      return list;
   }

   public static List<String> readStrings(JsonObject json, String key) {
      if (!has(json, key)) {
         return null;
      }

      JsonArray array = json.getAsJsonArray(key);
      List<String> list = new ArrayList(array.size());

      for(int i = 0; i < array.size(); ++i) {
         list.add(array.get(i).getAsString());
      }

      return list;
   }

   public static float[] readFloats(JsonObject json, String key) {
      if (!has(json, key)) {
         return null;
      }

      JsonArray array = json.getAsJsonArray(key);
      float[] values = new float[array.size()];

      for(int i = 0; i < values.length; ++i) {
         values[i] = array.get(i).getAsFloat();
      }

      return values;
   }

   public static <T> Map<String, T> readMap(JsonObject json, String key, Function<JsonObject, T> reader) {
      if (!has(json, key)) {
         return null;
      }

      Map<String, T> map = new LinkedHashMap();

      for(Entry<String, JsonElement> entry : json.getAsJsonObject(key).entrySet()) {
         map.put(entry.getKey(), entry.getValue().isJsonNull() ? null : reader.apply(entry.getValue().getAsJsonObject()));
      }

      return map;
   }
}
