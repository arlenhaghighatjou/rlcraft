package goblinbob.mobends.core.animation.keyframe;

import com.google.gson.JsonObject;
import goblinbob.mobends.core.kumo.KumoSerializer;
import java.util.List;

public class Bone {
   public List<Keyframe> keyframes;

   public Bone() {
   }

   public static Bone read(JsonObject json) {
      Bone bone = new Bone();
      bone.keyframes = KumoSerializer.readList(json, "keyframes", Keyframe::read);
      return bone;
   }
}
