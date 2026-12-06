package goblinbob.mobends.core.kumo.state.condition;

import com.google.gson.JsonObject;
import goblinbob.mobends.core.kumo.KumoSerializer;
import goblinbob.mobends.core.kumo.state.template.MalformedKumoTemplateException;
import goblinbob.mobends.core.kumo.state.template.TriggerConditionTemplate;

public class NotCondition implements ITriggerCondition {
   private ITriggerCondition condition;

   public NotCondition(NotCondition.Template template) throws MalformedKumoTemplateException {
      this.condition = TriggerConditionRegistry.instance.createFromTemplate(template.condition);
   }

   public boolean isConditionMet(ITriggerConditionContext context) throws MalformedKumoTemplateException {
      return !this.condition.isConditionMet(context);
   }

   public static class Template extends TriggerConditionTemplate {
      public TriggerConditionTemplate condition;

      public Template() {
      }

      public static NotCondition.Template read(JsonObject json) {
         NotCondition.Template template = new NotCondition.Template();
         template.type = KumoSerializer.readString(json, "type", (String)null);
         template.condition = KumoSerializer.readObject(json, "condition", TriggerConditionRegistry.instance::readTemplate);
         return template;
      }
   }
}
