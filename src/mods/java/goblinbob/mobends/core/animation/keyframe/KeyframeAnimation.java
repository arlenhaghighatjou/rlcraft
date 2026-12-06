package goblinbob.mobends.core.animation.keyframe;

import com.google.gson.JsonObject;
import goblinbob.mobends.core.kumo.KumoSerializer;
import java.util.Map;

public class KeyframeAnimation {
   public Map<String, Bone> bones;

   public KeyframeAnimation() {
   }

   public static KeyframeAnimation read(JsonObject json) {
      KeyframeAnimation animation = new KeyframeAnimation();
      animation.bones = KumoSerializer.readMap(json, "bones", Bone::read);
      return animation;
   }

   public void mirrorRotationYZ(String boneName) {
      Bone bone = (Bone)this.bones.get(boneName);
      if (bone != null) {
         for(Keyframe keyframe : bone.keyframes) {
            keyframe.mirrorRotationYZ();
         }
      }

   }

   public void swapRotationYZ(String boneName) {
      Bone bone = (Bone)this.bones.get(boneName);
      if (bone != null) {
         for(Keyframe keyframe : bone.keyframes) {
            keyframe.swapRotationYZ();
         }
      }

   }
}
