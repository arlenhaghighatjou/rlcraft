package goblinbob.mobends.core.math.matrix;


public class Mat4x4dBuffered extends Mat4x4d {
   private final float[] buffer = new float[16];

   public Mat4x4dBuffered() {
   }

   public void updateBuffer() {
      MatrixUtils.matToGlMatrix(this, this.buffer);
   }

   public float[] getBuffer() {
      return this.buffer;
   }
}
