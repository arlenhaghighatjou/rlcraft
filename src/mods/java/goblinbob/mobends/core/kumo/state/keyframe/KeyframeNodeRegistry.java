package goblinbob.mobends.core.kumo.state.keyframe;

import com.google.gson.JsonObject;
import com.google.gson.JsonSyntaxException;
import goblinbob.mobends.core.kumo.KumoSerializer;
import goblinbob.mobends.core.kumo.state.IKumoInstancingContext;
import goblinbob.mobends.core.kumo.state.INodeState;
import goblinbob.mobends.core.kumo.state.template.MalformedKumoTemplateException;
import goblinbob.mobends.core.kumo.state.template.keyframe.KeyframeNodeTemplate;
import goblinbob.mobends.core.kumo.state.template.keyframe.MovementKeyframeNodeTemplate;
import goblinbob.mobends.core.kumo.state.template.keyframe.StandardKeyframeNodeTemplate;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import javax.annotation.Nullable;
import net.lax1dude.eaglercraft.v1_8.HString;

public class KeyframeNodeRegistry {
   public static final KeyframeNodeRegistry INSTANCE = new KeyframeNodeRegistry();
   private Map<String, KeyframeNodeRegistry.RegistryEntry<?>> registry = new HashMap();

   private KeyframeNodeRegistry() {
      this.register("core:standard", StandardKeyframeNode::new, StandardKeyframeNodeTemplate::read);
      this.register("core:movement", MovementKeyframeNode::new, MovementKeyframeNodeTemplate::read);
   }

   public <T extends KeyframeNodeTemplate> void register(String key, IKeyframeNodeFactory<?, T> factory, Function<JsonObject, T> templateReader) {
      this.registry.put(key, new KeyframeNodeRegistry.RegistryEntry(factory, templateReader));
   }

   public KeyframeNodeTemplate readTemplate(JsonObject json) {
      String type = KumoSerializer.readString(json, "type", "core:standard");
      if (!this.registry.containsKey(type)) {
         throw new JsonSyntaxException(HString.format("A non-existent KeyframeNode type was specified: %s", type));
      } else {
         return (KeyframeNodeTemplate)((KeyframeNodeRegistry.RegistryEntry)this.registry.get(type)).templateReader.apply(json);
      }
   }

   public <T extends KeyframeNodeTemplate> INodeState createFromTemplate(IKumoInstancingContext context, T template) throws MalformedKumoTemplateException {
      String type = template.getType();
      if (type == null) {
         throw new MalformedKumoTemplateException("No type was specified for KeyframeNode.");
      } else if (this.registry.containsKey(type)) {
         KeyframeNodeRegistry.RegistryEntry<T> entry = (KeyframeNodeRegistry.RegistryEntry)this.registry.get(type);
         return this.createFromTemplate(context, entry, template);
      } else {
         throw new MalformedKumoTemplateException(HString.format("A non-existent KeyframeNode type was specified: %s", type));
      }
   }

   private <T extends KeyframeNodeTemplate> INodeState createFromTemplate(IKumoInstancingContext context, KeyframeNodeRegistry.RegistryEntry<T> entry, T template) throws MalformedKumoTemplateException {
      return entry.factory.createKeyframeNode(context, template);
   }

   private static class RegistryEntry<T extends KeyframeNodeTemplate> {
      public IKeyframeNodeFactory<?, T> factory;
      public Function<JsonObject, T> templateReader;

      RegistryEntry(IKeyframeNodeFactory<?, T> factory, Function<JsonObject, T> templateReader) {
         this.factory = factory;
         this.templateReader = templateReader;
      }
   }
}
