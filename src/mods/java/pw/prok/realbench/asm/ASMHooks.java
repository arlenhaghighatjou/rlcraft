package pw.prok.realbench.asm;

import net.minecraft.entity.item.EntityItem;
import net.minecraft.inventory.ContainerWorkbench;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import pw.prok.realbench.WorkbenchTile;

public class ASMHooks {
   public ASMHooks() {
   }

   public static WorkbenchTile createNewTileEntity() {
      return new WorkbenchTile();
   }

   public static void breakBlock(World world, BlockPos pos) {
      TileEntity tile = world.getTileEntity(pos);
      if (tile != null && tile instanceof WorkbenchTile) {
         for(ItemStack item : ((WorkbenchTile)tile).getCraftMatrixItems()) {
            if (item != ItemStack.EMPTY) {
               dropBlockAsItem(world, pos.getX(), pos.getY(), pos.getZ(), item);
            }
         }

      }
   }

   protected static void dropBlockAsItem(World world, int x, int y, int z, ItemStack item) {
      if (!world.isRemote && world.getGameRules().getBoolean("doTileDrops") && !world.restoringBlockSnapshots) {
         float f = 0.7F;
         double d0 = (double)(world.rand.nextFloat() * f) + (double)(1.0F - f) * 0.5D;
         double d1 = (double)(world.rand.nextFloat() * f) + (double)(1.0F - f) * 0.5D;
         double d2 = (double)(world.rand.nextFloat() * f) + (double)(1.0F - f) * 0.5D;
         EntityItem entityitem = new EntityItem(world, (double)x + d0, (double)y + d1, (double)z + d2, item);
         entityitem.setDefaultPickupDelay();
         world.spawnEntity(entityitem);
      }

   }

   public static WorkbenchTile getTile(ContainerWorkbench container) {
      return container.mRealBenchTile;
   }

   public static WorkbenchTile getTile(World world, BlockPos pos) {
      TileEntity tile = world.getTileEntity(pos);
      return tile instanceof WorkbenchTile ? (WorkbenchTile)tile : null;
   }
}
