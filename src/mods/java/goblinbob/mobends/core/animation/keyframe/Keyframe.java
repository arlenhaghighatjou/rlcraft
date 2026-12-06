package goblinbob.mobends.core.animation.keyframe;

import com.google.gson.JsonObject;
import goblinbob.mobends.core.kumo.KumoSerializer;

public class Keyframe {
   public float[] position;
   public float[] rotation;
   public float[] scale;

   public Keyframe() {
   }

   public static Keyframe read(JsonObject json) {
      Keyframe keyframe = new Keyframe();
      keyframe.position = KumoSerializer.readFloats(json, "position");
      keyframe.rotation = KumoSerializer.readFloats(json, "rotation");
      keyframe.scale = KumoSerializer.readFloats(json, "scale");
      return keyframe;
   }

   public void mirrorRotationYZ() {
      this.rotation[1] *= -1.0F;
      this.rotation[2] *= -1.0F;
   }

   public void swapRotationYZ() {
      float y = this.rotation[1];
      this.rotation[1] = this.rotation[2];
      this.rotation[2] = y;
   }
}
