package goblinbob.mobends.core.pack;

import com.google.gson.JsonObject;
import goblinbob.mobends.core.animation.keyframe.KeyframeAnimation;
import goblinbob.mobends.core.kumo.KumoSerializer;
import goblinbob.mobends.core.kumo.state.IKumoInstancingContext;
import goblinbob.mobends.core.kumo.state.template.AnimatorTemplate;
import java.util.Map;

public class BendsPackData implements IKumoInstancingContext {
   public Map<String, AnimatorTemplate> targets;
   public Map<String, KeyframeAnimation> keyframeAnimations;

   public BendsPackData() {
   }

   public static BendsPackData read(JsonObject json) {
      BendsPackData data = new BendsPackData();
      data.targets = KumoSerializer.readMap(json, "targets", AnimatorTemplate::read);
      data.keyframeAnimations = KumoSerializer.readMap(json, "keyframeAnimations", KeyframeAnimation::read);
      return data;
   }

   public KeyframeAnimation getAnimation(String key) {
      return (KeyframeAnimation)this.keyframeAnimations.get(key);
   }
}
