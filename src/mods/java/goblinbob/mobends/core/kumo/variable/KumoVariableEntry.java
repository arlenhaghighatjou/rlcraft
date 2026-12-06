package goblinbob.mobends.core.kumo.variable;

import net.lax1dude.eaglercraft.v1_8.HString;
import net.minecraft.client.resources.I18n;

public class KumoVariableEntry {
   private IKumoVariable variable;
   private String key;

   public KumoVariableEntry(IKumoVariable variable, String key) {
      this.variable = variable;
      this.key = key;
   }

   public String getLocalizedName() {
      return I18n.format(HString.format("mobends.variable.%s", this.key), new Object[0]);
   }
}
