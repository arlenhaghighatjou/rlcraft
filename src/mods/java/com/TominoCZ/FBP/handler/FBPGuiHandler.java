package com.TominoCZ.FBP.handler;

import net.minecraftforge.fml.common.eventhandler.EventBus;
import com.TominoCZ.FBP.FBP;
import com.TominoCZ.FBP.gui.FBPGuiNote;
import net.minecraftforge.client.event.GuiScreenEvent.KeyboardInputEvent;
import net.minecraftforge.client.event.GuiScreenEvent.MouseInputEvent;
import net.minecraftforge.client.event.RenderGameOverlayEvent.ElementType;
import net.minecraftforge.client.event.RenderGameOverlayEvent.Post;

public class FBPGuiHandler {
   public FBPGuiHandler() {
   }

   public void register(EventBus bus) {
      bus.register(Post.class, this::onRenderGui);
      bus.register(MouseInputEvent.class, this::onGuiMouseInput);
      bus.register(KeyboardInputEvent.class, this::onGuiKeyboardInput);
   }

   public void onRenderGui(Post evt) {
      if (evt.getType() == ElementType.EXPERIENCE) {
         if (FBP.frozen && FBP.isEnabled()) {
            new FBPGuiNote();
         }

      }
   }

   public void onGuiMouseInput(MouseInputEvent e) {
   }

   public void onGuiKeyboardInput(KeyboardInputEvent e) {
   }
}
