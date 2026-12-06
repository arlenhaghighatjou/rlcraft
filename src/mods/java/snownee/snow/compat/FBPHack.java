package snownee.snow.compat;

import com.TominoCZ.FBP.FBP;
import com.TominoCZ.FBP.handler.FBPConfigHandler;
import java.util.List;
import net.minecraftforge.event.world.WorldEvent.Load;
import net.minecraftforge.fml.common.eventhandler.EventBus;
import net.minecraftforge.fml.common.eventhandler.EventPriority;

public final class FBPHack {
   public FBPHack() {
   }

   public void register(EventBus bus) {
      bus.register(Load.class, EventPriority.LOW, false, this::hackFBP);
   }

   public void hackFBP(Load event) {
      List<String> list = FBP.INSTANCE.blockAnimBlacklist;
      if (!list.contains("minecraft:snow_layer")) {
         list.add("minecraft:snow_layer");
         FBPConfigHandler.writeAnimExceptions();
      }

   }
}
