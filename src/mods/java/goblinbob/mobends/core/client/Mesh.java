package goblinbob.mobends.core.client;

import goblinbob.mobends.core.util.IColorRead;
import net.lax1dude.eaglercraft.v1_8.opengl.EaglercraftGPU;
import net.lax1dude.eaglercraft.v1_8.opengl.GlStateManager;
import net.lax1dude.eaglercraft.v1_8.opengl.VertexFormat;
import net.lax1dude.eaglercraft.v1_8.opengl.WorldRenderer;
import net.lax1dude.eaglercraft.v1_8.opengl.WorldVertexBufferUploader;
import net.minecraft.client.renderer.GLAllocation;

public class Mesh {
   private VertexFormat vertexFormat;
   private WorldRenderer bufferBuilder;
   private int displayList = -1;

   public Mesh(VertexFormat vertexFormat, int maxVertices) {
      this.vertexFormat = vertexFormat;
      this.bufferBuilder = new WorldRenderer(vertexFormat.getNextOffset() * maxVertices);
   }

   public void beginDrawing(int drawMode) {
      this.bufferBuilder.begin(drawMode, this.vertexFormat);
   }

   public void finishDrawing() {
      this.bufferBuilder.finishDrawing();
      if (this.displayList != -1) {
         GLAllocation.deleteDisplayLists(this.displayList);
         this.displayList = -1;
      }

      if (this.bufferBuilder.getVertexCount() > 0) {
         this.displayList = GLAllocation.generateDisplayLists();
         EaglercraftGPU.glNewList(this.displayList, 4864);
         WorldVertexBufferUploader.func_181679_a(this.bufferBuilder);
         EaglercraftGPU.glEndList();
      }
   }

   public Mesh pos(double x, double y, double z) {
      this.bufferBuilder.pos(x, y, z);
      return this;
   }

   public Mesh normal(float x, float y, float z) {
      this.bufferBuilder.normal(x, y, z);
      return this;
   }

   public Mesh tex(double u, double v) {
      this.bufferBuilder.tex(u, v);
      return this;
   }

   public Mesh color(IColorRead color) {
      this.bufferBuilder.color(color.getR(), color.getG(), color.getB(), color.getA());
      return this;
   }

   public void endVertex() {
      this.bufferBuilder.endVertex();
   }

   public void display() {
      if (this.displayList != -1) {
         GlStateManager.callList(this.displayList);
      }
   }

   public WorldRenderer getBufferBuilder() {
      return this.bufferBuilder;
   }
}
