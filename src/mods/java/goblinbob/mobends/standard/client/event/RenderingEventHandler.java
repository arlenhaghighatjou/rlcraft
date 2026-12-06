package goblinbob.mobends.standard.client.event;

import goblinbob.mobends.core.util.BenderHelper;
import goblinbob.mobends.standard.mutators.PlayerMutator;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.renderer.entity.RenderPlayer;
import net.minecraft.entity.Entity;
import net.minecraftforge.client.event.RenderHandEvent;
import net.minecraftforge.fml.common.eventhandler.EventBus;

public class RenderingEventHandler {
   public RenderingEventHandler() {
   }

   public void register(EventBus bus) {
      bus.register(RenderHandEvent.class, this::beforeHandRender);
   }

   public void beforeHandRender(RenderHandEvent event) {
      Minecraft mc = Minecraft.getMinecraft();
      Entity viewEntity = mc.getRenderViewEntity();
      if (viewEntity instanceof AbstractClientPlayer) {
         AbstractClientPlayer player = (AbstractClientPlayer)viewEntity;
         if (BenderHelper.isEntityAnimated(player)) {
            RenderPlayer renderPlayer = (RenderPlayer)mc.getRenderManager().<AbstractClientPlayer>getEntityRenderObject(player);
            PlayerMutator mutator = (PlayerMutator)BenderHelper.getMutatorForRenderer(AbstractClientPlayer.class, renderPlayer);
            if (mutator != null) {
               mutator.poseForFirstPersonView();
            }

         }
      }
   }
}
