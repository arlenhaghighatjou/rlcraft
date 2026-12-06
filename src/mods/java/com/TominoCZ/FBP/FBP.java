package com.TominoCZ.FBP;

import net.minecraftforge.fml.common.event.FMLConstructionEvent;
import net.minecraftforge.fml.common.event.FMLEvent;
import com.TominoCZ.FBP.block.FBPAnimationDummyBlock;
import com.TominoCZ.FBP.handler.FBPEventHandler;
import com.TominoCZ.FBP.handler.FBPGuiHandler;
import com.TominoCZ.FBP.handler.FBPKeyInputHandler;
import com.TominoCZ.FBP.keys.FBPKeyBindings;
import com.TominoCZ.FBP.particle.FBPParticleManager;
import java.util.ArrayList;
import java.util.List;
import net.lax1dude.eaglercraft.v1_8.EaglercraftRandom;
import net.lax1dude.eaglercraft.v1_8.internal.vfs2.VFile2;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.client.Minecraft;
import net.minecraft.client.particle.ParticleManager;
import net.minecraft.init.Blocks;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.Vec3d;
import net.minecraftforge.client.IRenderHandler;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.RegistryEvent.Register;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import org.apache.commons.lang3.StringUtils;

@Mod(
   clientSideOnly = true,
   modid = "fbp",
   acceptedMinecraftVersions = "[1.12,1.13)"
)
public class FBP {
   public void handleModStateEvent(FMLEvent event) {
      if (event instanceof FMLConstructionEvent) {
         INSTANCE = this;
      } else if (event instanceof FMLPreInitializationEvent) {
         this.preInit((FMLPreInitializationEvent)event);
      } else if (event instanceof FMLInitializationEvent) {
         this.init((FMLInitializationEvent)event);
      } else if (event instanceof FMLPostInitializationEvent) {
         this.postInit((FMLPostInitializationEvent)event);
      }

   }

   public static FBP INSTANCE;
   public static final String MODID = "fbp";
   public static final ResourceLocation LOCATION_PARTICLE_TEXTURE = new ResourceLocation("textures/particle/particles.png");
   public static final ResourceLocation FBP_BUG = new ResourceLocation("fbp:textures/gui/bug.png");
   public static final ResourceLocation FBP_FBP = new ResourceLocation("fbp:textures/gui/fbp.png");
   public static final ResourceLocation FBP_WIDGETS = new ResourceLocation("fbp:textures/gui/widgets.png");
   public static VFile2 animBlacklistFile = null;
   public static VFile2 particleBlacklistFile = null;
   public static VFile2 floatingMaterialsFile = null;
   public static VFile2 config = null;
   public static int minAge;
   public static int maxAge;
   public static int particlesPerAxis;
   public static double scaleMult;
   public static double gravityMult;
   public static double rotationMult;
   public static double weatherParticleDensity;
   public static boolean enabled = true;
   public static boolean showInMillis = false;
   public static boolean infiniteDuration = false;
   public static boolean randomRotation;
   public static boolean cartoonMode;
   public static boolean spawnWhileFrozen;
   public static boolean spawnRedstoneBlockParticles;
   public static boolean randomizedScale;
   public static boolean randomFadingSpeed;
   public static boolean entityCollision;
   public static boolean bounceOffWalls;
   public static boolean lowTraction;
   public static boolean smartBreaking;
   public static boolean fancyPlaceAnim;
   public static boolean animSmoothLighting;
   public static boolean spawnPlaceParticles;
   public static boolean fancyRain;
   public static boolean fancySnow;
   public static boolean fancyFlame;
   public static boolean fancySmoke;
   public static boolean waterPhysics;
   public static boolean restOnFloor;
   public static boolean frozen;
   public List<String> blockParticleBlacklist;
   public List<String> blockAnimBlacklist;
   public List<Material> floatingMaterials;
   public static EaglercraftRandom random = new EaglercraftRandom();
   public static final Vec3d[] CUBE = new Vec3d[]{new Vec3d(1.0D, 1.0D, -1.0D), new Vec3d(1.0D, 1.0D, 1.0D), new Vec3d(-1.0D, 1.0D, 1.0D), new Vec3d(-1.0D, 1.0D, -1.0D), new Vec3d(-1.0D, -1.0D, -1.0D), new Vec3d(-1.0D, -1.0D, 1.0D), new Vec3d(1.0D, -1.0D, 1.0D), new Vec3d(1.0D, -1.0D, -1.0D), new Vec3d(-1.0D, -1.0D, 1.0D), new Vec3d(-1.0D, 1.0D, 1.0D), new Vec3d(1.0D, 1.0D, 1.0D), new Vec3d(1.0D, -1.0D, 1.0D), new Vec3d(1.0D, -1.0D, -1.0D), new Vec3d(1.0D, 1.0D, -1.0D), new Vec3d(-1.0D, 1.0D, -1.0D), new Vec3d(-1.0D, -1.0D, -1.0D), new Vec3d(-1.0D, -1.0D, -1.0D), new Vec3d(-1.0D, 1.0D, -1.0D), new Vec3d(-1.0D, 1.0D, 1.0D), new Vec3d(-1.0D, -1.0D, 1.0D), new Vec3d(1.0D, -1.0D, 1.0D), new Vec3d(1.0D, 1.0D, 1.0D), new Vec3d(1.0D, 1.0D, -1.0D), new Vec3d(1.0D, -1.0D, -1.0D)};
   public static final Vec3d[] CUBE_NORMALS = new Vec3d[]{new Vec3d(0.0D, 1.0D, 0.0D), new Vec3d(0.0D, -1.0D, 0.0D), new Vec3d(0.0D, 0.0D, 1.0D), new Vec3d(0.0D, 0.0D, -1.0D), new Vec3d(-1.0D, 0.0D, 0.0D), new Vec3d(1.0D, 0.0D, 0.0D)};
   public static FBPAnimationDummyBlock FBPBlock = new FBPAnimationDummyBlock();
   public static IRenderHandler fancyWeatherRenderer;
   public static IRenderHandler originalWeatherRenderer;
   public static FBPParticleManager fancyEffectRenderer;
   public static ParticleManager originalEffectRenderer;
   public FBPEventHandler eventHandler = new FBPEventHandler();
   public FBPGuiHandler guiHandler = new FBPGuiHandler();

   public FBP() {
      INSTANCE = this;
      this.blockParticleBlacklist = new ArrayList<>();
      this.blockAnimBlacklist = new ArrayList<>();
      this.floatingMaterials = new ArrayList<>();
   }

   public void preInit(FMLPreInitializationEvent evt) {
      config = new VFile2(evt.getModConfigurationDirectory(), "FBP", "Particle.properties");
      animBlacklistFile = new VFile2(evt.getModConfigurationDirectory(), "FBP", "AnimBlockBlacklist.txt");
      particleBlacklistFile = new VFile2(evt.getModConfigurationDirectory(), "FBP", "ParticleBlockBlacklist.txt");
      floatingMaterialsFile = new VFile2(evt.getModConfigurationDirectory(), "FBP", "FloatingMaterials.txt");
      MinecraftForge.EVENT_BUS.registerGeneric(Register.class, Block.class, FBP::registerItems);
      FBPKeyBindings.init();
      (new FBPKeyInputHandler()).register(FMLCommonHandler.instance().bus());
   }

   public void init(FMLInitializationEvent evt) {
      this.eventHandler.register(MinecraftForge.EVENT_BUS);
      this.eventHandler.register(FMLCommonHandler.instance().bus());
   }

   public void postInit(FMLPostInitializationEvent evt) {
      this.guiHandler.register(MinecraftForge.EVENT_BUS);
   }

   public static void registerItems(Register<Block> event) {
      event.getRegistry().register(FBPBlock);
   }

   public static boolean isEnabled() {
      boolean result = enabled;
      if (!result) {
         frozen = false;
      }

      return result;
   }

   public static void setEnabled(boolean enabled) {
      if (enabled != FBP.enabled) {
         if (enabled) {
            fancyEffectRenderer.carryOver();
            Minecraft.getMinecraft().effectRenderer = fancyEffectRenderer;
            Minecraft.getMinecraft().world.provider.setWeatherRenderer(fancyWeatherRenderer);
         } else {
            Minecraft.getMinecraft().effectRenderer = originalEffectRenderer;
            Minecraft.getMinecraft().world.provider.setWeatherRenderer(originalWeatherRenderer);
         }
      }

      FBP.enabled = enabled;
   }

   public static double nextDouble(double origin, double bound) {
      return origin + random.nextDouble() * (bound - origin);
   }

   public static int nextInt(int origin, int bound) {
      return origin + random.nextInt(bound - origin);
   }

   public boolean isBlacklisted(Block b, boolean particle) {
      return b == null ? true : (particle ? this.blockParticleBlacklist : this.blockAnimBlacklist).contains(b.getRegistryName().toString());
   }

   public boolean doesMaterialFloat(Material mat) {
      return this.floatingMaterials.contains(mat);
   }

   public void addToBlacklist(Block b, boolean particle) {
      if (b != null) {
         String name = b.getRegistryName().toString();
         if (!(particle ? this.blockParticleBlacklist : this.blockAnimBlacklist).contains(name)) {
            (particle ? this.blockParticleBlacklist : this.blockAnimBlacklist).add(name);
         }

      }
   }

   public void removeFromBlacklist(Block b, boolean particle) {
      if (b != null) {
         String name = b.getRegistryName().toString();
         if ((particle ? this.blockParticleBlacklist : this.blockAnimBlacklist).contains(name)) {
            (particle ? this.blockParticleBlacklist : this.blockAnimBlacklist).remove(name);
         }

      }
   }

   public void addToBlacklist(String name, boolean particle) {
      if (!StringUtils.isEmpty(name)) {
         for(ResourceLocation rl : Block.REGISTRY.getKeys()) {
            String s = rl.toString();
            if (s.equals(name)) {
               Block b = (Block)Block.REGISTRY.getObject(rl);
               if (b != Blocks.REDSTONE_BLOCK) {
                  this.addToBlacklist(b, particle);
               }
               break;
            }
         }

      }
   }

   public void resetBlacklist(boolean particle) {
      if (particle) {
         this.blockParticleBlacklist.clear();
      } else {
         this.blockAnimBlacklist.clear();
      }

   }
}
