package goblinbob.mobends.core.kumo.state.condition;

import com.google.gson.JsonObject;
import goblinbob.mobends.core.client.event.DataUpdateHandler;
import goblinbob.mobends.core.kumo.KumoSerializer;
import goblinbob.mobends.core.kumo.state.template.TriggerConditionTemplate;

public class TicksPassedCondition implements ITriggerCondition {
   private final float ticksToPass;
   private float ticksOnStart;

   public TicksPassedCondition(TicksPassedCondition.Template template) {
      this.ticksToPass = (float)template.ticksToPass;
   }

   public void onNodeStarted(ITriggerConditionContext context) {
      this.ticksOnStart = DataUpdateHandler.getTicks();
   }

   public boolean isConditionMet(ITriggerConditionContext context) {
      return DataUpdateHandler.getTicks() > this.ticksOnStart + this.ticksToPass;
   }

   public static class Template extends TriggerConditionTemplate {
      public int ticksToPass;

      public Template() {
      }

      public static TicksPassedCondition.Template read(JsonObject json) {
         TicksPassedCondition.Template template = new TicksPassedCondition.Template();
         template.type = KumoSerializer.readString(json, "type", (String)null);
         template.ticksToPass = KumoSerializer.readInt(json, "ticksToPass", template.ticksToPass);
         return template;
      }
   }
}
