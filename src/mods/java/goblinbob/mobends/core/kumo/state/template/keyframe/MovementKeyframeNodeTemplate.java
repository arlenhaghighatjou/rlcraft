package goblinbob.mobends.core.kumo.state.template.keyframe;

import com.google.gson.JsonObject;
import goblinbob.mobends.core.kumo.KumoSerializer;

public class MovementKeyframeNodeTemplate extends KeyframeNodeTemplate {
   public String animationKey;
   public int startFrame = 0;
   public float playbackSpeed = 1.0F;

   public MovementKeyframeNodeTemplate() {
   }

   public static MovementKeyframeNodeTemplate read(JsonObject json) {
      MovementKeyframeNodeTemplate template = new MovementKeyframeNodeTemplate();
      template.readCommon(json);
      template.animationKey = KumoSerializer.readString(json, "animationKey", template.animationKey);
      template.startFrame = KumoSerializer.readInt(json, "startFrame", template.startFrame);
      template.playbackSpeed = KumoSerializer.readFloat(json, "playbackSpeed", template.playbackSpeed);
      return template;
   }
}
