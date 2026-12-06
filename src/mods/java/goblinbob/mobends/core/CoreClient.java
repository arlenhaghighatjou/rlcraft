package goblinbob.mobends.core;

import goblinbob.mobends.core.bender.EntityBenderRegistry;
import goblinbob.mobends.core.client.event.DataUpdateHandler;
import goblinbob.mobends.core.client.event.EntityRenderHandler;
import goblinbob.mobends.core.client.event.FluxHandler;
import goblinbob.mobends.core.client.event.KeyboardHandler;
import goblinbob.mobends.core.client.event.WorldJoinHandler;
import goblinbob.mobends.core.configuration.CoreClientConfig;
import goblinbob.mobends.core.pack.PackManager;
import javax.annotation.Nullable;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;

public class CoreClient extends Core<CoreClientConfig> {
   private static CoreClient INSTANCE;
   private CoreClientConfig configuration;

   CoreClient() {
      INSTANCE = this;
   }

   public CoreClientConfig getConfiguration() {
      return this.configuration;
   }

   public void preInit(FMLPreInitializationEvent event) {
      super.preInit(event);
      this.configuration = new CoreClientConfig(event.getSuggestedConfigurationFile());
   }

   public void init(FMLInitializationEvent event) {
      super.init(event);
      PackManager.INSTANCE.initialize(this.configuration);
      KeyboardHandler.initKeyBindings();
      (new EntityRenderHandler()).register(MinecraftForge.EVENT_BUS);
      (new DataUpdateHandler()).register(MinecraftForge.EVENT_BUS);
      (new KeyboardHandler()).register(MinecraftForge.EVENT_BUS);
      (new FluxHandler()).register(MinecraftForge.EVENT_BUS);
      (new WorldJoinHandler()).register(MinecraftForge.EVENT_BUS);
   }

   public void postInit(FMLPostInitializationEvent event) {
      super.postInit(event);
      EntityBenderRegistry.instance.applyConfiguration(this.configuration);
   }

   @Nullable
   public static CoreClient getInstance() {
      return INSTANCE;
   }
}
