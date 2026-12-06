package goblinbob.mobends.core.kumo.state.condition;

import com.google.gson.JsonObject;
import goblinbob.mobends.core.kumo.KumoSerializer;
import goblinbob.mobends.core.kumo.state.template.MalformedKumoTemplateException;
import goblinbob.mobends.core.kumo.state.template.TriggerConditionTemplate;
import java.util.LinkedList;
import java.util.List;

public class AndCondition implements ITriggerCondition {
   private List<ITriggerCondition> conditions = new LinkedList();

   public AndCondition(AndCondition.Template template) throws MalformedKumoTemplateException {
      for(TriggerConditionTemplate conditionTemplate : template.conditions) {
         if (conditionTemplate != null) {
            this.conditions.add(TriggerConditionRegistry.instance.createFromTemplate(conditionTemplate));
         }
      }

   }

   public boolean isConditionMet(ITriggerConditionContext context) throws MalformedKumoTemplateException {
      for(ITriggerCondition condition : this.conditions) {
         if (!condition.isConditionMet(context)) {
            return false;
         }
      }

      return true;
   }

   public static class Template extends TriggerConditionTemplate {
      public List<TriggerConditionTemplate> conditions;

      public Template() {
      }

      public static AndCondition.Template read(JsonObject json) {
         AndCondition.Template template = new AndCondition.Template();
         template.type = KumoSerializer.readString(json, "type", (String)null);
         template.conditions = KumoSerializer.readList(json, "conditions", TriggerConditionRegistry.instance::readTemplate);
         return template;
      }
   }
}
