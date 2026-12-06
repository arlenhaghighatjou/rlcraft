package com.TominoCZ.FBP.particle;

import com.TominoCZ.FBP.FBP;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.particle.IParticleFactory;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleDigging;
import net.minecraft.client.particle.ParticleFlame;
import net.minecraft.client.particle.ParticleManager;
import net.minecraft.client.particle.ParticleRain;
import net.minecraft.client.particle.ParticleSmokeNormal;
import net.minecraft.client.renderer.DestroyBlockProgress;
import net.lax1dude.eaglercraft.v1_8.minecraft.EaglerTextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.entity.Entity;
import net.minecraft.init.Blocks;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class FBPParticleManager extends ParticleManager {
   private static IParticleFactory particleFactory;
   private static IBlockState blockState;
   private static EaglerTextureAtlasSprite white;
   Minecraft mc;

   public FBPParticleManager(World worldIn, TextureManager rendererIn, IParticleFactory particleFactory) {
      super(worldIn, rendererIn);
      FBPParticleManager.particleFactory = particleFactory;
      this.mc = Minecraft.getMinecraft();
      white = this.mc.getBlockRendererDispatcher().getBlockModelShapes().getTexture(Blocks.SNOW.getDefaultState());
   }

   public void carryOver() {
      if (Minecraft.getMinecraft().effectRenderer != this) {
         this.fxLayers = this.mc.effectRenderer.fxLayers;
         this.particleEmitters = this.mc.effectRenderer.particleEmitters;
         this.queue = this.mc.effectRenderer.queue;
      }
   }

   public void addEffect(Particle effect) {
      Particle toAdd = effect;
      if (effect != null && !(effect instanceof FBPParticleSnow) && !(effect instanceof FBPParticleRain)) {
         if (FBP.fancyFlame && effect instanceof ParticleFlame && !(effect instanceof FBPParticleFlame) && Minecraft.getMinecraft().gameSettings.particleSetting < 2) {
            toAdd = new FBPParticleFlame(this.world, effect.posX, effect.posY, effect.posZ, 0.0D, FBP.random.nextDouble() * 0.25D, 0.0D, true);
            effect.setExpired();
         } else if (FBP.fancySmoke && effect instanceof ParticleSmokeNormal && !(effect instanceof FBPParticleSmokeNormal) && Minecraft.getMinecraft().gameSettings.particleSetting < 2) {
            ParticleSmokeNormal p = (ParticleSmokeNormal)effect;

            toAdd = new FBPParticleSmokeNormal(this.world, effect.posX, effect.posY, effect.posZ, effect.motionX, effect.motionY, effect.motionZ, effect.particleScale, true, white, p);
            toAdd.setRBGColorF(MathHelper.clamp(effect.getRedColorF() + 0.1F, 0.1F, 1.0F), MathHelper.clamp(effect.getGreenColorF() + 0.1F, 0.1F, 1.0F), MathHelper.clamp(effect.getBlueColorF() + 0.1F, 0.1F, 1.0F));
            toAdd.setMaxAge(effect.particleMaxAge);
         } else if (FBP.fancyRain && effect instanceof ParticleRain) {
            effect.setAlphaF(0.0F);
         } else if (effect instanceof ParticleDigging && !(effect instanceof FBPParticleDigging)) {
            blockState = ((ParticleDigging)effect).sourceState;
            if (blockState != null && (!FBP.frozen || FBP.spawnWhileFrozen) && (FBP.spawnRedstoneBlockParticles || blockState.getBlock() != Blocks.REDSTONE_BLOCK)) {
               effect.setExpired();
               if (blockState.getBlock() instanceof BlockLiquid || FBP.INSTANCE.isBlacklisted(blockState.getBlock(), true)) {
                  return;
               }

               toAdd = new FBPParticleDigging(this.world, effect.posX, effect.posY - 0.10000000149011612D, effect.posZ, 0.0D, 0.0D, 0.0D, effect.particleScale, toAdd.getRedColorF(), toAdd.getGreenColorF(), toAdd.getBlueColorF(), blockState, (EnumFacing)null, effect.particleTexture);
            }
         } else if (effect instanceof FBPParticleDigging) {
            blockState = ((ParticleDigging)effect).sourceState;
            if (blockState != null && (!FBP.frozen || FBP.spawnWhileFrozen) && (FBP.spawnRedstoneBlockParticles || blockState.getBlock() != Blocks.REDSTONE_BLOCK) && (blockState.getBlock() instanceof BlockLiquid || FBP.INSTANCE.isBlacklisted(blockState.getBlock(), true))) {
               effect.setExpired();
               return;
            }
         }
      }

      if (toAdd != effect) {
         effect.setExpired();
      }

      super.addEffect(toAdd);
   }

   @Nullable
   public Particle spawnEffectParticle(int particleId, double xCoord, double yCoord, double zCoord, double xSpeed, double ySpeed, double zSpeed, int... parameters) {
      IParticleFactory iparticlefactory = this.particleTypes.get(Integer.valueOf(particleId));
      if (iparticlefactory == null) {
         return null;
      } else {
         Particle particle = iparticlefactory.createParticle(particleId, this.world, xCoord, yCoord, zCoord, xSpeed, ySpeed, zSpeed, parameters);
         Particle toSpawn = particle;
         if (particle instanceof ParticleDigging && !(particle instanceof FBPParticleDigging)) {
            blockState = Block.getStateById(parameters[0]);
            if (blockState != null && (!FBP.frozen || FBP.spawnWhileFrozen) && (FBP.spawnRedstoneBlockParticles || blockState.getBlock() != Blocks.REDSTONE_BLOCK)) {
               if (!(blockState.getBlock() instanceof BlockLiquid) && !FBP.INSTANCE.isBlacklisted(blockState.getBlock(), true)) {
                  toSpawn = (new FBPParticleDigging(this.world, xCoord, yCoord + 0.10000000149011612D, zCoord, xSpeed, ySpeed, zSpeed, -1.0F, 1.0F, 1.0F, 1.0F, blockState, (EnumFacing)null, (EaglerTextureAtlasSprite)null)).init().multipleParticleScaleBy(0.6F);
               } else {
                  toSpawn = particle;
               }
            }
         }

         this.addEffect(toSpawn);
         return toSpawn;
      }
   }

   public void addBlockDestroyEffects(BlockPos pos, IBlockState state) {
      Block b = state.getBlock();
      if (!b.isAir(state, this.world, pos) && !b.addDestroyEffects(this.world, pos, this) && b != FBP.FBPBlock) {
         state = state.getActualState(this.world, pos);
         b = state.getBlock();
         int i = 4;
         EaglerTextureAtlasSprite texture = this.mc.getBlockRendererDispatcher().getBlockModelShapes().getTexture(state);

         for(int j = 0; j < FBP.particlesPerAxis; ++j) {
            for(int k = 0; k < FBP.particlesPerAxis; ++k) {
               for(int l = 0; l < FBP.particlesPerAxis; ++l) {
                  double d0 = (double)pos.getX() + ((double)j + 0.5D) / (double)FBP.particlesPerAxis;
                  double d1 = (double)pos.getY() + ((double)k + 0.5D) / (double)FBP.particlesPerAxis;
                  double d2 = (double)pos.getZ() + ((double)l + 0.5D) / (double)FBP.particlesPerAxis;
                  if (state != null && !(b instanceof BlockLiquid) && (!FBP.frozen || FBP.spawnWhileFrozen) && (FBP.spawnRedstoneBlockParticles || b != Blocks.REDSTONE_BLOCK) && !FBP.INSTANCE.isBlacklisted(b, true)) {
                     float scale = (float)FBP.nextDouble(0.75D, 1.0D);
                     FBPParticleDigging toSpawn = (new FBPParticleDigging(this.world, d0, d1, d2, d0 - (double)pos.getX() - 0.5D, -0.001D, d2 - (double)pos.getZ() - 0.5D, scale, 1.0F, 1.0F, 1.0F, state, (EnumFacing)null, texture)).setBlockPos(pos);
                     this.addEffect(toSpawn);
                  }
               }
            }
         }
      }

   }

   public void addBlockHitEffects(BlockPos pos, EnumFacing side) {
      IBlockState iblockstate = this.world.getBlockState(pos);
      if (iblockstate.getBlock() != FBP.FBPBlock) {
         if (iblockstate.getRenderType() != EnumBlockRenderType.INVISIBLE) {
            int i = pos.getX();
            int j = pos.getY();
            int k = pos.getZ();
            float f = 0.1F;
            AxisAlignedBB axisalignedbb = iblockstate.getBoundingBox(this.world, pos);
            double d0 = 0.0D;
            double d1 = 0.0D;
            double d2 = 0.0D;
            RayTraceResult obj = Minecraft.getMinecraft().objectMouseOver;
            if (obj == null || obj.hitVec == null) {
               obj = new RayTraceResult((Entity)null, new Vec3d((double)pos.getX() + 0.5D, (double)pos.getY() + 0.5D, (double)pos.getZ() + 0.5D));
            }

            if (!FBP.smartBreaking || iblockstate == null || iblockstate.getBlock() instanceof BlockLiquid || FBP.frozen && !FBP.spawnWhileFrozen || !FBP.spawnRedstoneBlockParticles && iblockstate.getBlock() == Blocks.REDSTONE_BLOCK) {
               d0 = (double)i + this.world.rand.nextDouble() * (axisalignedbb.maxX - axisalignedbb.minX - 0.20000000298023224D) + 0.10000000149011612D + axisalignedbb.minX;
               d1 = (double)j + this.world.rand.nextDouble() * (axisalignedbb.maxY - axisalignedbb.minY - 0.20000000298023224D) + 0.10000000149011612D + axisalignedbb.minY;
               d2 = (double)k + this.world.rand.nextDouble() * (axisalignedbb.maxZ - axisalignedbb.minZ - 0.20000000298023224D) + 0.10000000149011612D + axisalignedbb.minZ;
            } else {
               d0 = obj.hitVec.x + FBP.nextDouble(-0.21D, 0.21D) * Math.abs(axisalignedbb.maxX - axisalignedbb.minX);
               d1 = obj.hitVec.y + FBP.nextDouble(-0.21D, 0.21D) * Math.abs(axisalignedbb.maxY - axisalignedbb.minY);
               d2 = obj.hitVec.z + FBP.nextDouble(-0.21D, 0.21D) * Math.abs(axisalignedbb.maxZ - axisalignedbb.minZ);
            }

            switch(side) {
            case DOWN:
               d1 = (double)j + axisalignedbb.minY - 0.10000000149011612D;
               break;
            case EAST:
               d0 = (double)i + axisalignedbb.maxX + 0.10000000149011612D;
               break;
            case NORTH:
               d2 = (double)k + axisalignedbb.minZ - 0.10000000149011612D;
               break;
            case SOUTH:
               d2 = (double)k + axisalignedbb.maxZ + 0.10000000149011612D;
               break;
            case UP:
               d1 = (double)j + axisalignedbb.maxY + 0.08000000119D;
               break;
            case WEST:
               d0 = (double)i + axisalignedbb.minX - 0.10000000149011612D;
            }

            if (iblockstate != null && !(iblockstate.getBlock() instanceof BlockLiquid) && (!FBP.frozen || FBP.spawnWhileFrozen) && (FBP.spawnRedstoneBlockParticles || iblockstate.getBlock() != Blocks.REDSTONE_BLOCK)) {
               int damage = 0;

               for(DestroyBlockProgress progress : Minecraft.getMinecraft().renderGlobal.damagedBlocks.values()) {
                  if (progress.getPosition().equals(pos)) {
                     damage = progress.getPartialBlockDamage();
                     break;
                  }
               }

               if (!FBP.INSTANCE.isBlacklisted(iblockstate.getBlock(), true)) {
                  Particle toSpawn = (new FBPParticleDigging(this.world, d0, d1, d2, 0.0D, 0.0D, 0.0D, -2.0F, 1.0F, 1.0F, 1.0F, iblockstate, side, (EaglerTextureAtlasSprite)null)).setBlockPos(pos);
                  if (FBP.smartBreaking) {
                     toSpawn = ((FBPParticleDigging)toSpawn).MultiplyVelocity(side == EnumFacing.UP ? 0.7F : 0.15F);
                     toSpawn = toSpawn.multipleParticleScaleBy(0.325F + (float)damage / 10.0F * 0.5F);
                  } else {
                     toSpawn = ((FBPParticleDigging)toSpawn).MultiplyVelocity(0.2F);
                     toSpawn = toSpawn.multipleParticleScaleBy(0.6F);
                  }

                  this.addEffect(toSpawn);
               }
            }
         }

      }
   }
}
