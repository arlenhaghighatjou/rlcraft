package goblinbob.mobends.core.kumo.state.template.keyframe;

import com.google.gson.JsonObject;
import goblinbob.mobends.core.animation.keyframe.ArmatureMask;
import goblinbob.mobends.core.kumo.KumoSerializer;
import goblinbob.mobends.core.kumo.state.IKumoValidationContext;
import goblinbob.mobends.core.kumo.state.LayerType;
import goblinbob.mobends.core.kumo.state.keyframe.KeyframeNodeRegistry;
import goblinbob.mobends.core.kumo.state.template.LayerTemplate;
import goblinbob.mobends.core.kumo.state.template.MalformedKumoTemplateException;
import java.util.List;

public class KeyframeLayerTemplate extends LayerTemplate {
   public int entryNode = 0;
   public List<KeyframeNodeTemplate> nodes;
   public ArmatureMask mask;

   public KeyframeLayerTemplate() {
      super(LayerType.KEYFRAME);
   }

   public static KeyframeLayerTemplate read(JsonObject json) {
      KeyframeLayerTemplate template = new KeyframeLayerTemplate();
      template.entryNode = KumoSerializer.readInt(json, "entryNode", template.entryNode);
      template.nodes = KumoSerializer.readList(json, "nodes", KeyframeNodeRegistry.INSTANCE::readTemplate);
      template.mask = KumoSerializer.readObject(json, "mask", ArmatureMask::read);
      return template;
   }

   public void validate(IKumoValidationContext context) throws MalformedKumoTemplateException {
      super.validate(context);
   }
}
