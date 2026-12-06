package goblinbob.mobends.core.kumo.state.template.keyframe;

import com.google.gson.JsonObject;
import goblinbob.mobends.core.kumo.KumoSerializer;
import goblinbob.mobends.core.kumo.state.IKumoValidationContext;
import goblinbob.mobends.core.kumo.state.template.MalformedKumoTemplateException;
import java.util.List;

public class KeyframeNodeTemplate {
   private String type = "core:standard";
   public List<ConnectionTemplate> connections;

   public KeyframeNodeTemplate() {
   }

   protected void readCommon(JsonObject json) {
      this.type = KumoSerializer.readString(json, "type", this.type);
      this.connections = KumoSerializer.readList(json, "connections", ConnectionTemplate::read);
   }

   public static KeyframeNodeTemplate read(JsonObject json) {
      KeyframeNodeTemplate template = new KeyframeNodeTemplate();
      template.readCommon(json);
      return template;
   }

   public String getType() {
      return this.type;
   }

   public void validate(IKumoValidationContext context) throws MalformedKumoTemplateException {
      for(ConnectionTemplate connectionTemplate : this.connections) {
         connectionTemplate.validate(context);
      }

   }
}
