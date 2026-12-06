package goblinbob.mobends.core.kumo.state.template;

import com.google.gson.JsonObject;
import com.google.gson.JsonSyntaxException;
import goblinbob.mobends.core.kumo.KumoSerializer;
import goblinbob.mobends.core.kumo.state.IKumoValidationContext;
import goblinbob.mobends.core.kumo.state.LayerType;
import goblinbob.mobends.core.kumo.state.template.keyframe.KeyframeLayerTemplate;

public class LayerTemplate {
   private LayerType type;

   protected LayerTemplate(LayerType type) {
      this.type = type;
   }

   public static LayerTemplate read(JsonObject json) {
      LayerType type = KumoSerializer.readEnum(json, "type", LayerType.values(), null);
      if (type == LayerType.KEYFRAME) {
         return KeyframeLayerTemplate.read(json);
      } else if (type == LayerType.DRIVER) {
         return new DriverLayerTemplate();
      } else {
         throw new JsonSyntaxException("An unknown layer type was specified in an animator template.");
      }
   }

   public LayerType getLayerType() {
      return this.type;
   }

   public void validate(IKumoValidationContext context) throws MalformedKumoTemplateException {
   }
}
