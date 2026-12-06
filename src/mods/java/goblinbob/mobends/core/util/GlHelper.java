package goblinbob.mobends.core.util;

import goblinbob.mobends.core.math.Quaternion;
import goblinbob.mobends.core.math.QuaternionUtils;
import goblinbob.mobends.core.math.matrix.IMat4x4d;
import goblinbob.mobends.core.math.matrix.MatrixUtils;
import net.lax1dude.eaglercraft.v1_8.opengl.GlStateManager;

public class GlHelper {
   private static final float[] BUF_FLOAT_16 = new float[16];

   public GlHelper() {
   }

   public static void rotate(Quaternion quaternionIn) {
      GlStateManager.multMatrix(QuaternionUtils.quatToGlMatrix(BUF_FLOAT_16, quaternionIn));
   }

   public static void transform(IMat4x4d matrixIn) {
      GlStateManager.multMatrix(MatrixUtils.matToGlMatrix(matrixIn, BUF_FLOAT_16));
   }
}
