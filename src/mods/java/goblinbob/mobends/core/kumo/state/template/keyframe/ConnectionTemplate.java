package goblinbob.mobends.core.kumo.state.template.keyframe;

import com.google.gson.JsonObject;
import goblinbob.mobends.core.kumo.KumoSerializer;
import goblinbob.mobends.core.kumo.state.IKumoValidationContext;
import goblinbob.mobends.core.kumo.state.condition.TriggerConditionRegistry;
import goblinbob.mobends.core.kumo.state.template.MalformedKumoTemplateException;
import goblinbob.mobends.core.kumo.state.template.TriggerConditionTemplate;

public class ConnectionTemplate {
   public int targetNodeIndex;
   public TriggerConditionTemplate triggerCondition;
   public float transitionDuration = 0.0F;
   public ConnectionTemplate.Easing transitionEasing = ConnectionTemplate.Easing.EASE_IN_OUT;

   public ConnectionTemplate() {
   }

   public static ConnectionTemplate read(JsonObject json) {
      ConnectionTemplate template = new ConnectionTemplate();
      template.targetNodeIndex = KumoSerializer.readInt(json, "targetNodeIndex", template.targetNodeIndex);
      template.triggerCondition = KumoSerializer.readObject(json, "triggerCondition", TriggerConditionRegistry.instance::readTemplate);
      template.transitionDuration = KumoSerializer.readFloat(json, "transitionDuration", template.transitionDuration);
      template.transitionEasing = KumoSerializer.readEnum(json, "transitionEasing", ConnectionTemplate.Easing.values(), template.transitionEasing);
      return template;
   }

   public void validate(IKumoValidationContext context) throws MalformedKumoTemplateException {
      if (this.triggerCondition == null) {
         throw new MalformedKumoTemplateException("No trigger condition has been specified.");
      } else {
         this.triggerCondition.validate(context);
      }
   }

   public static enum Easing {
      LINEAR,
      EASE_IN,
      EASE_OUT,
      EASE_IN_OUT;

      private Easing() {
      }
   }
}
