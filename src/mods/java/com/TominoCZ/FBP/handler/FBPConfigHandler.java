package com.TominoCZ.FBP.handler;

import com.TominoCZ.FBP.FBP;
import com.TominoCZ.FBP.util.FBPObfUtil;
import net.lax1dude.eaglercraft.v1_8.internal.vfs2.VFile2;
import java.util.List;
import net.minecraft.block.material.Material;

public class FBPConfigHandler {
   public FBPConfigHandler() {
   }

   public static void init() {
      defaults(false);
      if (!FBP.config.exists()) {
         write();
      }

      if (!FBP.animBlacklistFile.exists()) {
         FBP.animBlacklistFile.setAllChars("");
      }

      if (!FBP.particleBlacklistFile.exists()) {
         FBP.particleBlacklistFile.setAllChars("");
      }

      if (!FBP.floatingMaterialsFile.exists()) {
         FBP.INSTANCE.floatingMaterials.clear();
         FBP.INSTANCE.floatingMaterials.add(Material.LEAVES);
         FBP.INSTANCE.floatingMaterials.add(Material.PLANTS);
         FBP.INSTANCE.floatingMaterials.add(Material.ICE);
         FBP.INSTANCE.floatingMaterials.add(Material.PACKED_ICE);
         FBP.INSTANCE.floatingMaterials.add(Material.CARPET);
         FBP.INSTANCE.floatingMaterials.add(Material.WOOD);
         FBP.INSTANCE.floatingMaterials.add(Material.WEB);
      } else {
         readFloatingMaterials();
      }

      read();
      readAnimExceptions();
      readParticleExceptions();
      write();
      writeAnimExceptions();
      writeParticleExceptions();
      writeFloatingMaterials();
   }

   public static void write() {
      StringBuilder writer = new StringBuilder();
      writer.append("enabled=").append(FBP.enabled).append('\n');
      writer.append("weatherParticleDensity=").append(FBP.weatherParticleDensity).append('\n');
      writer.append("particlesPerAxis=").append(FBP.particlesPerAxis).append('\n');
      writer.append("restOnFloor=").append(FBP.restOnFloor).append('\n');
      writer.append("waterPhysics=").append(FBP.waterPhysics).append('\n');
      writer.append("fancyFlame=").append(FBP.fancyFlame).append('\n');
      writer.append("fancySmoke=").append(FBP.fancySmoke).append('\n');
      writer.append("fancyRain=").append(FBP.fancyRain).append('\n');
      writer.append("fancySnow=").append(FBP.fancySnow).append('\n');
      writer.append("spawnPlaceParticles=").append(FBP.spawnPlaceParticles).append('\n');
      writer.append("fancyPlaceAnim=").append(FBP.fancyPlaceAnim).append('\n');
      writer.append("animSmoothLighting=").append(FBP.animSmoothLighting).append('\n');
      writer.append("smartBreaking=").append(FBP.smartBreaking).append('\n');
      writer.append("lowTraction=").append(FBP.lowTraction).append('\n');
      writer.append("bounceOffWalls=").append(FBP.bounceOffWalls).append('\n');
      writer.append("showInMillis=").append(FBP.showInMillis).append('\n');
      writer.append("randomRotation=").append(FBP.randomRotation).append('\n');
      writer.append("cartoonMode=").append(FBP.cartoonMode).append('\n');
      writer.append("entityCollision=").append(FBP.entityCollision).append('\n');
      writer.append("randomizedScale=").append(FBP.randomizedScale).append('\n');
      writer.append("randomFadingSpeed=").append(FBP.randomFadingSpeed).append('\n');
      writer.append("spawnRedstoneBlockParticles=").append(FBP.spawnRedstoneBlockParticles).append('\n');
      writer.append("spawnWhileFrozen=").append(FBP.spawnWhileFrozen).append('\n');
      writer.append("infiniteDuration=").append(FBP.infiniteDuration).append('\n');
      writer.append("minAge=").append(FBP.minAge).append('\n');
      writer.append("maxAge=").append(FBP.maxAge).append('\n');
      writer.append("scaleMult=").append(FBP.scaleMult).append('\n');
      writer.append("gravityMult=").append(FBP.gravityMult).append('\n');
      writer.append("rotationMult=").append(FBP.rotationMult);
      FBP.config.setAllChars(writer.toString());
   }

   public static void writeAnimExceptions() {
      writeLines(FBP.animBlacklistFile, FBP.INSTANCE.blockAnimBlacklist);
   }

   public static void writeParticleExceptions() {
      writeLines(FBP.particleBlacklistFile, FBP.INSTANCE.blockParticleBlacklist);
   }

   static void writeLines(VFile2 file, List<String> lines) {
      StringBuilder writer = new StringBuilder();

      for(int i = 0, l = lines.size(); i < l; ++i) {
         writer.append(lines.get(i)).append('\n');
      }

      file.setAllChars(writer.toString());
   }

   static void writeFloatingMaterials() {
      StringBuilder writer = new StringBuilder();

      for(int i = 0; i < FBPObfUtil.MATERIALS.length; ++i) {
         Material mat = FBPObfUtil.MATERIALS[i];
         if (mat != Material.AIR) {
            writer.append(FBPObfUtil.NAMES[i]).append('=').append(FBP.INSTANCE.doesMaterialFloat(mat)).append('\n');
         }
      }

      FBP.floatingMaterialsFile.setAllChars(writer.toString());
   }

   static void read() {
      String[] lines = FBP.config.getAllLines();

      try {
         for(int i = 0; i < lines.length; ++i) {
            String line = lines[i].replaceAll(" ", "");
            if (line.contains("enabled=")) {
               FBP.enabled = Boolean.valueOf(line.replace("enabled=", "")).booleanValue();
            } else if (line.contains("weatherParticleDensity=")) {
               FBP.weatherParticleDensity = Double.valueOf(line.replace("weatherParticleDensity=", "")).doubleValue();
            } else if (line.contains("particlesPerAxis=")) {
               FBP.particlesPerAxis = Integer.valueOf(line.replace("particlesPerAxis=", "")).intValue();
            } else if (line.contains("restOnFloor=")) {
               FBP.restOnFloor = Boolean.valueOf(line.replace("restOnFloor=", "")).booleanValue();
            } else if (line.contains("waterPhysics=")) {
               FBP.waterPhysics = Boolean.valueOf(line.replace("waterPhysics=", "")).booleanValue();
            } else if (line.contains("fancyFlame=")) {
               FBP.fancyFlame = Boolean.valueOf(line.replace("fancyFlame=", "")).booleanValue();
            } else if (line.contains("fancySmoke=")) {
               FBP.fancySmoke = Boolean.valueOf(line.replace("fancySmoke=", "")).booleanValue();
            } else if (line.contains("fancyRain=")) {
               FBP.fancyRain = Boolean.valueOf(line.replace("fancyRain=", "")).booleanValue();
            } else if (line.contains("fancySnow=")) {
               FBP.fancySnow = Boolean.valueOf(line.replace("fancySnow=", "")).booleanValue();
            } else if (line.contains("spawnPlaceParticles=")) {
               FBP.spawnPlaceParticles = Boolean.valueOf(line.replace("spawnPlaceParticles=", "")).booleanValue();
            } else if (line.contains("fancyPlaceAnim=")) {
               FBP.fancyPlaceAnim = Boolean.valueOf(line.replace("fancyPlaceAnim=", "")).booleanValue();
            } else if (line.contains("animSmoothLighting=")) {
               FBP.animSmoothLighting = Boolean.valueOf(line.replace("animSmoothLighting=", "")).booleanValue();
            } else if (line.contains("smartBreaking=")) {
               FBP.smartBreaking = Boolean.valueOf(line.replace("smartBreaking=", "")).booleanValue();
            } else if (line.contains("lowTraction=")) {
               FBP.lowTraction = Boolean.valueOf(line.replace("lowTraction=", "")).booleanValue();
            } else if (line.contains("bounceOffWalls=")) {
               FBP.bounceOffWalls = Boolean.valueOf(line.replace("bounceOffWalls=", "")).booleanValue();
            } else if (line.contains("showInMillis=")) {
               FBP.showInMillis = Boolean.valueOf(line.replace("showInMillis=", "")).booleanValue();
            } else if (line.contains("randomRotation=")) {
               FBP.randomRotation = Boolean.valueOf(line.replace("randomRotation=", "")).booleanValue();
            } else if (line.contains("cartoonMode=")) {
               FBP.cartoonMode = Boolean.valueOf(line.replace("cartoonMode=", "")).booleanValue();
            } else if (line.contains("entityCollision=")) {
               FBP.entityCollision = Boolean.valueOf(line.replace("entityCollision=", "")).booleanValue();
            } else if (line.contains("randomFadingSpeed=")) {
               FBP.randomFadingSpeed = Boolean.valueOf(line.replace("randomFadingSpeed=", "")).booleanValue();
            } else if (line.contains("randomizedScale=")) {
               FBP.randomizedScale = Boolean.valueOf(line.replace("randomizedScale=", "")).booleanValue();
            } else if (line.contains("spawnWhileFrozen=")) {
               FBP.spawnWhileFrozen = Boolean.valueOf(line.replace("spawnWhileFrozen=", "")).booleanValue();
            } else if (line.contains("spawnRedstoneBlockParticles=")) {
               FBP.spawnRedstoneBlockParticles = Boolean.valueOf(line.replace("spawnRedstoneBlockParticles=", "")).booleanValue();
            } else if (line.contains("infiniteDuration=")) {
               FBP.infiniteDuration = Boolean.valueOf(line.replace("infiniteDuration=", "")).booleanValue();
            } else if (line.contains("minAge=")) {
               FBP.minAge = Integer.valueOf(line.replace("minAge=", "")).intValue();
            } else if (line.contains("maxAge=")) {
               FBP.maxAge = Integer.valueOf(line.replace("maxAge=", "")).intValue();
            } else if (line.contains("scaleMult=")) {
               FBP.scaleMult = Double.valueOf(line.replace("scaleMult=", "")).doubleValue();
            } else if (line.contains("gravityMult=")) {
               FBP.gravityMult = Double.valueOf(line.replace("gravityMult=", "")).doubleValue();
            } else if (line.contains("rotationMult=")) {
               FBP.rotationMult = Double.valueOf(line.replace("rotationMult=", "")).doubleValue();
            }
         }
      } catch (NumberFormatException var1) {
         write();
      }

   }

   static void readAnimExceptions() {
      FBP.INSTANCE.resetBlacklist(false);
      readExceptions(FBP.animBlacklistFile, false);
   }

   static void readParticleExceptions() {
      FBP.INSTANCE.resetBlacklist(true);
      readExceptions(FBP.particleBlacklistFile, true);
   }

   static void readExceptions(VFile2 file, boolean particle) {
      String[] lines = file.getAllLines();

      for(int i = 0; i < lines.length; ++i) {
         String line = lines[i].replaceAll(" ", "").toLowerCase();
         if (line.equals("")) {
            break;
         }

         FBP.INSTANCE.addToBlacklist(line, particle);
      }

   }

   static void readFloatingMaterials() {
      FBP.INSTANCE.floatingMaterials.clear();
      String[] lines = FBP.floatingMaterialsFile.getAllLines();

      for(int i = 0; i < lines.length; ++i) {
         String line = lines[i].trim().toLowerCase();
         String[] split = line.split("=");
         if (split.length >= 2) {
            String materialName = split[0].replace("_", "");
            boolean flag = Boolean.parseBoolean(split[1]);
            if (flag) {
               boolean found = false;

               for(int j = 0; j < FBPObfUtil.NAMES.length; ++j) {
                  if (materialName.equals(FBPObfUtil.NAMES[j].replace("_", ""))) {
                     Material mat = FBPObfUtil.MATERIALS[j];
                     if (!FBP.INSTANCE.floatingMaterials.contains(mat)) {
                        FBP.INSTANCE.floatingMaterials.add(mat);
                     }

                     found = true;
                     break;
                  }
               }

               if (!found) {
                  System.out.println("[FBP]: Material not recognized: " + materialName);
               }
            }
         }
      }

   }

   public static void defaults(boolean write) {
      FBP.minAge = 10;
      FBP.maxAge = 55;
      FBP.scaleMult = 0.75D;
      FBP.gravityMult = 1.0D;
      FBP.rotationMult = 1.0D;
      FBP.particlesPerAxis = 4;
      FBP.weatherParticleDensity = 1.0D;
      FBP.lowTraction = false;
      FBP.bounceOffWalls = true;
      FBP.randomRotation = true;
      FBP.cartoonMode = false;
      FBP.entityCollision = false;
      FBP.randomizedScale = true;
      FBP.randomFadingSpeed = true;
      FBP.spawnRedstoneBlockParticles = false;
      FBP.infiniteDuration = false;
      FBP.spawnWhileFrozen = true;
      FBP.smartBreaking = true;
      FBP.fancyPlaceAnim = false;
      FBP.animSmoothLighting = false;
      FBP.spawnPlaceParticles = true;
      FBP.fancyRain = true;
      FBP.fancySnow = true;
      FBP.fancySmoke = true;
      FBP.fancyFlame = true;
      FBP.waterPhysics = true;
      FBP.restOnFloor = true;
      if (write) {
         write();
      }

   }
}
