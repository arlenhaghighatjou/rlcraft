package goblinbob.mobends.core.kumo.state.template;

import com.google.gson.JsonObject;
import goblinbob.mobends.core.kumo.KumoSerializer;
import goblinbob.mobends.core.kumo.state.IKumoValidationContext;

public class TriggerConditionTemplate {
   public String type;

   public TriggerConditionTemplate() {
   }

   public static TriggerConditionTemplate read(JsonObject json) {
      TriggerConditionTemplate template = new TriggerConditionTemplate();
      template.type = KumoSerializer.readString(json, "type", (String)null);
      return template;
   }

   public String getType() {
      return this.type;
   }

   public void validate(IKumoValidationContext context) throws MalformedKumoTemplateException {
   }
}
