package goblinbob.mobends.core.configuration;

import goblinbob.mobends.core.network.NetworkConfiguration;
import goblinbob.mobends.core.network.SharedProperty;
import net.lax1dude.eaglercraft.v1_8.internal.vfs2.VFile2;

public class CoreServerConfig extends CoreConfig {
   private static final String CATEGORY_SERVER = "Server";

   public CoreServerConfig(VFile2 file) {
      super(file);

      for(SharedProperty<?> prop : NetworkConfiguration.instance.getSharedConfig().getProperties()) {
         prop.updateWithConfig(this.configuration, "Server");
      }

      this.configuration.save();
   }

   public void save() {
   }
}
