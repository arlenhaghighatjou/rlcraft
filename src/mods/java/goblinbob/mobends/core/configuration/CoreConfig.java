package goblinbob.mobends.core.configuration;

import net.lax1dude.eaglercraft.v1_8.internal.vfs2.VFile2;
import net.minecraftforge.common.config.Configuration;

public abstract class CoreConfig {
   protected Configuration configuration;

   CoreConfig(VFile2 file) {
      this.configuration = new Configuration(file);
   }

   public abstract void save();
}
