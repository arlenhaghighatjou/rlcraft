package com.TominoCZ.FBP.node;

import java.util.HashSet;
import net.minecraft.util.math.BlockPos;

public class BlockPosNode {
   HashSet<BlockPos> possible = new HashSet<>();
   public boolean checked = false;

   public BlockPosNode() {
   }

   public void add(BlockPos pos) {
      this.possible.add(pos);
   }

   public boolean hasPos(BlockPos p1) {
      return this.possible.contains(p1);
   }
}
