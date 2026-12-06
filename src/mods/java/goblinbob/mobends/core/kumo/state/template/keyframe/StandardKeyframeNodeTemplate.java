package goblinbob.mobends.core.kumo.state.template.keyframe;

import com.google.gson.JsonObject;
import goblinbob.mobends.core.kumo.KumoSerializer;
import goblinbob.mobends.core.kumo.state.IKumoValidationContext;
import goblinbob.mobends.core.kumo.state.template.MalformedKumoTemplateException;
import net.lax1dude.eaglercraft.v1_8.HString;

public class StandardKeyframeNodeTemplate extends KeyframeNodeTemplate {
   public String animationKey;
   public int startFrame = 0;
   public float playbackSpeed = 1.0F;
   public boolean looping = false;

   public StandardKeyframeNodeTemplate() {
   }

   public static StandardKeyframeNodeTemplate read(JsonObject json) {
      StandardKeyframeNodeTemplate template = new StandardKeyframeNodeTemplate();
      template.readCommon(json);
      template.animationKey = KumoSerializer.readString(json, "animationKey", template.animationKey);
      template.startFrame = KumoSerializer.readInt(json, "startFrame", template.startFrame);
      template.playbackSpeed = KumoSerializer.readFloat(json, "playbackSpeed", template.playbackSpeed);
      template.looping = KumoSerializer.readBoolean(json, "looping", template.looping);
      return template;
   }

   public void validate(IKumoValidationContext context) throws MalformedKumoTemplateException {
      super.validate(context);
      if (!context.doesAnimationExist(this.animationKey)) {
         throw new MalformedKumoTemplateException(HString.format("Trying to use a missing animation: \"%s\".", this.animationKey));
      }
   }
}
