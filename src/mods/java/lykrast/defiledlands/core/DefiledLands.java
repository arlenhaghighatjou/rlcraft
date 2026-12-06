package lykrast.defiledlands.core;

import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.event.FMLConstructionEvent;
import net.minecraftforge.fml.common.event.FMLEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.lax1dude.eaglercraft.v1_8.log4j.LogManager;
import net.lax1dude.eaglercraft.v1_8.log4j.Logger;

@Mod(
   modid = "defiledlands",
   name = "Defiled Lands",
   version = "1.4.3",
   acceptedMinecraftVersions = "[1.12,1.13)",
   dependencies = "required-after:baubles;after:tconstruct"
)
public class DefiledLands {
   public static final String MODID = "defiledlands";
   public static final String NAME = "Defiled Lands";
   public static final String VERSION = "1.4.3";
   public static DefiledLands instance;
   public static final Logger LOGGER = LogManager.getLogger("defiledlands");
   public static CommonProxy proxy;

   public DefiledLands() {
   }

   public void handleModStateEvent(FMLEvent event) {
      if (event instanceof FMLConstructionEvent) {
         instance = this;
         proxy = FMLCommonHandler.instance().getSide() == Side.CLIENT ? new lykrast.defiledlands.core.ClientProxy() : new lykrast.defiledlands.core.CommonProxy();
         MinecraftForge.EVENT_BUS.registerGeneric(net.minecraftforge.event.RegistryEvent.Register.class, net.minecraft.world.biome.Biome.class, lykrast.defiledlands.common.init.ModBiomes::registerBiomes);
         MinecraftForge.EVENT_BUS.registerGeneric(net.minecraftforge.event.RegistryEvent.Register.class, net.minecraft.block.Block.class, lykrast.defiledlands.common.init.ModBlocks::registerBlocks);
         MinecraftForge.EVENT_BUS.register(net.minecraftforge.client.event.ModelRegistryEvent.class, lykrast.defiledlands.common.init.ModBlocks::registerModels);
         MinecraftForge.EVENT_BUS.registerGeneric(net.minecraftforge.event.RegistryEvent.Register.class, net.minecraft.enchantment.Enchantment.class, lykrast.defiledlands.common.init.ModEnchantments::registerEnchantments);
         lykrast.defiledlands.common.init.ModEntities.register(MinecraftForge.EVENT_BUS);
         MinecraftForge.EVENT_BUS.registerGeneric(net.minecraftforge.event.RegistryEvent.Register.class, net.minecraft.item.Item.class, lykrast.defiledlands.common.init.ModItems::registerItems);
         MinecraftForge.EVENT_BUS.register(net.minecraftforge.client.event.ModelRegistryEvent.class, lykrast.defiledlands.common.init.ModItems::registerModels);
         MinecraftForge.EVENT_BUS.registerGeneric(net.minecraftforge.event.RegistryEvent.Register.class, net.minecraft.potion.Potion.class, lykrast.defiledlands.common.init.ModPotions::registerPotions);
         lykrast.defiledlands.common.init.ModRecipes.register(MinecraftForge.EVENT_BUS);
         MinecraftForge.EVENT_BUS.registerGeneric(net.minecraftforge.event.RegistryEvent.Register.class, net.minecraft.util.SoundEvent.class, lykrast.defiledlands.common.init.ModSounds::registerSoundEvents);
         lykrast.defiledlands.common.potion.PotionHooks.register(MinecraftForge.EVENT_BUS);
         lykrast.defiledlands.common.util.RavagingDropHandler.register(MinecraftForge.EVENT_BUS);
      } else if (event instanceof FMLPreInitializationEvent) {
         this.preInit((FMLPreInitializationEvent)event);
      } else if (event instanceof FMLInitializationEvent) {
         this.init((FMLInitializationEvent)event);
      } else if (event instanceof FMLPostInitializationEvent) {
         this.postInit((FMLPostInitializationEvent)event);
      }

   }

   public void preInit(FMLPreInitializationEvent e) {
      proxy.preInit(e);
   }

   public void init(FMLInitializationEvent e) {
      proxy.init(e);
   }

   public void postInit(FMLPostInitializationEvent e) {
      proxy.postInit(e);
   }
}
