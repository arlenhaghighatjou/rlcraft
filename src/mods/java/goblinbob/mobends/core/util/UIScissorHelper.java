package goblinbob.mobends.core.util;

import com.arlenh7.eaglercraft.opengl.DepthClip;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.Tessellator;

public class UIScissorHelper {
   public static final UIScissorHelper INSTANCE = new UIScissorHelper();
   private int x = 0;
   private int y = 0;
   private int width = 0;
   private int height = 0;
   private int originX = 0;
   private int originY = 0;

   public UIScissorHelper() {
   }

   public void setUIBounds(int uiX, int uiY, int uiWidth, int uiHeight) {
      this.x = uiX;
      this.y = uiY;
      this.width = uiWidth;
      this.height = uiHeight;
   }

   public void setOrigin(int originX, int originY) {
      this.originX = originX;
      this.originY = originY;
   }

   public void enable() {
      ScaledResolution scaledResolution = new ScaledResolution(Minecraft.getMinecraft());
      DepthClip.begin(this.x - this.originX, this.y - this.originY, this.width, this.height, -this.originX, -this.originY, scaledResolution.getScaledWidth() - this.originX, scaledResolution.getScaledHeight() - this.originY, 950.0D, Tessellator.getInstance().getBuffer());
   }

   public void disable() {
      DepthClip.end();
   }
}
