package goblinbob.mobends.core.kumo.state.condition;

import com.google.gson.JsonObject;
import goblinbob.mobends.core.kumo.KumoSerializer;
import goblinbob.mobends.core.kumo.state.INodeState;
import goblinbob.mobends.core.kumo.state.template.MalformedKumoTemplateException;
import goblinbob.mobends.core.kumo.state.template.TriggerConditionTemplate;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import javax.annotation.Nullable;
import net.lax1dude.eaglercraft.v1_8.HString;

public class TriggerConditionRegistry {
   public static final TriggerConditionRegistry instance = new TriggerConditionRegistry();
   private Map<String, TriggerConditionRegistry.RegistryEntry<?>> registry = new HashMap();
   private Map<String, ITriggerCondition> pureRegistry = new HashMap();

   private TriggerConditionRegistry() {
      this.register("core:or", OrCondition::new, OrCondition.Template::read);
      this.register("core:and", AndCondition::new, AndCondition.Template::read);
      this.register("core:not", NotCondition::new, NotCondition.Template::read);
      this.register("core:state", StateCondition::new, StateCondition.Template::read);
      this.register("core:ticks_passed", TicksPassedCondition::new, TicksPassedCondition.Template::read);
      this.register("core:equipment_name", EquipmentNameCondition::new, EquipmentNameCondition.Template::read);
      this.register("core:animation_finished", (context) -> {
         INodeState node = context.getCurrentNode();
         return node != null ? node.isAnimationFinished() : false;
      });
   }

   public <T extends TriggerConditionTemplate> void register(String key, ITriggerConditionFactory<?, T> factory, Function<JsonObject, T> templateReader) {
      this.registry.put(key, new TriggerConditionRegistry.RegistryEntry(factory, templateReader));
   }

   public void register(String key, ITriggerCondition condition) {
      this.pureRegistry.put(key, condition);
   }

   @Nullable
   public TriggerConditionTemplate readTemplate(JsonObject json) {
      String type = KumoSerializer.readString(json, "type", (String)null);
      if (type == null) {
         return null;
      } else if (this.registry.containsKey(type)) {
         return (TriggerConditionTemplate)((TriggerConditionRegistry.RegistryEntry)this.registry.get(type)).templateReader.apply(json);
      } else {
         return this.pureRegistry.containsKey(type) ? TriggerConditionTemplate.read(json) : null;
      }
   }

   public <T extends TriggerConditionTemplate> ITriggerCondition createFromTemplate(T template) throws MalformedKumoTemplateException {
      String type = template.getType();
      if (type == null) {
         throw new MalformedKumoTemplateException("No type was specified for trigger condition.");
      } else if (this.registry.containsKey(type)) {
         TriggerConditionRegistry.RegistryEntry<T> entry = (TriggerConditionRegistry.RegistryEntry)this.registry.get(type);
         return this.createFromTemplate(entry, template);
      } else if (this.pureRegistry.containsKey(type)) {
         return (ITriggerCondition)this.pureRegistry.get(type);
      } else {
         throw new MalformedKumoTemplateException(HString.format("A non-existent trigger condition type was specified: %s", type));
      }
   }

   private <T extends TriggerConditionTemplate> ITriggerCondition createFromTemplate(TriggerConditionRegistry.RegistryEntry<T> entry, T template) throws MalformedKumoTemplateException {
      return entry.factory.createTriggerCondition(template);
   }

   private static class RegistryEntry<T extends TriggerConditionTemplate> {
      public ITriggerConditionFactory<?, T> factory;
      public Function<JsonObject, T> templateReader;

      RegistryEntry(ITriggerConditionFactory<?, T> factory, Function<JsonObject, T> templateReader) {
         this.factory = factory;
         this.templateReader = templateReader;
      }
   }
}
