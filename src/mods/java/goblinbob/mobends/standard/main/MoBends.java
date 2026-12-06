package goblinbob.mobends.standard.main;

import goblinbob.mobends.core.Core;
import goblinbob.mobends.core.addon.Addons;
import goblinbob.mobends.core.animation.keyframe.AnimationLoader;
import goblinbob.mobends.core.bender.EntityBenderRegistry;
import goblinbob.mobends.core.data.EntityDatabase;
import goblinbob.mobends.core.pack.PackDataProvider;
import goblinbob.mobends.core.util.GsonResources;
import java.util.logging.Logger;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLConstructionEvent;
import net.minecraftforge.fml.common.event.FMLEvent;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.relauncher.Side;

@Mod(
   modid = "mobends"
)
public class MoBends {
   public static CommonProxy proxy;
   public static MoBends instance;
   public static final Logger LOG = Logger.getLogger("mobends");

   public MoBends() {
   }

   public void handleModStateEvent(FMLEvent event) {
      if (event instanceof FMLConstructionEvent) {
         instance = this;
         proxy = FMLCommonHandler.instance().getSide() == Side.CLIENT ? new goblinbob.mobends.standard.client.ClientProxy() : new goblinbob.mobends.standard.main.CommonProxy();
         goblinbob.mobends.standard.main.ModConfig.register();
         goblinbob.mobends.standard.main.ModConfig.EventHandler.register(MinecraftForge.EVENT_BUS);
      } else if (event instanceof FMLPreInitializationEvent) {
         this.preInit((FMLPreInitializationEvent)event);
      } else if (event instanceof FMLInitializationEvent) {
         this.init((FMLInitializationEvent)event);
      } else if (event instanceof FMLPostInitializationEvent) {
         this.postInit((FMLPostInitializationEvent)event);
      }

   }

   public void preInit(FMLPreInitializationEvent event) {
      proxy.createCore();
      Core.getInstance().preInit(event);
      proxy.preInit();
   }

   public void init(FMLInitializationEvent event) {
      Core.getInstance().init(event);
      proxy.init();
   }

   public void postInit(FMLPostInitializationEvent event) {
      Core.getInstance().postInit(event);
      proxy.postInit();
   }

   public static void refreshSystems() {
      AnimationLoader.clearCache();
      GsonResources.clearCache();
      PackDataProvider.INSTANCE.clearCache();
      EntityDatabase.instance.refresh();
      EntityBenderRegistry.instance.refreshMutators();
      Addons.onRefresh();
      Core.getInstance().refreshModules();
   }
}
