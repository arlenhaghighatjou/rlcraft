package goblinbob.mobends.core.kumo.state.template;

import com.google.gson.JsonObject;
import goblinbob.mobends.core.kumo.KumoSerializer;
import java.util.List;

public class AnimatorTemplate {
   public List<LayerTemplate> layers;

   public AnimatorTemplate() {
   }

   public static AnimatorTemplate read(JsonObject json) {
      AnimatorTemplate template = new AnimatorTemplate();
      template.layers = KumoSerializer.readList(json, "layers", LayerTemplate::read);
      return template;
   }
}
