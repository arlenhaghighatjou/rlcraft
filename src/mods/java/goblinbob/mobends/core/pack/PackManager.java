package goblinbob.mobends.core.pack;

import goblinbob.mobends.core.Core;
import goblinbob.mobends.core.configuration.CoreClientConfig;
import goblinbob.mobends.core.flux.ObservableMap;
import goblinbob.mobends.core.util.ErrorReporter;
import java.io.IOException;
import java.util.Collection;
import java.util.LinkedList;
import java.util.List;
import net.lax1dude.eaglercraft.v1_8.HString;
import net.lax1dude.eaglercraft.v1_8.internal.vfs2.VFile2;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;

public class PackManager {
   public static final PackManager INSTANCE = new PackManager();
   private VFile2 localDirectory;
   private ObservableMap<String, LocalBendsPack> localPacks = new ObservableMap<String, LocalBendsPack>();
   private CoreClientConfig config;
   private final List<IBendsPack> appliedPacks = new LinkedList();

   public PackManager() {
   }

   public void initialize(CoreClientConfig config) {
      this.localDirectory = new VFile2("bendspacks");
      this.config = config;

      try {
         this.initLocalPacks();
      } catch (InvalidPackFormatException var3) {
         var3.printStackTrace();
         ErrorReporter.showErrorToPlayer(var3);
      }

   }

   public void initLocalPacks() throws InvalidPackFormatException {
      this.localPacks.clear();
      this.appliedPacks.clear();
      List<VFile2> files = this.localDirectory.listFiles(false);
      if (files != null) {
         for(int i = 0; i < files.size(); ++i) {
            VFile2 file = (VFile2)files.get(i);
            if (file.getPath().endsWith(".bendsmeta")) {
               LocalBendsPack bendsPack = LocalBendsPack.readFromFile(file);
               if (bendsPack != null) {
                  this.localPacks.put(bendsPack.getKey(), bendsPack);
               } else {
                  Core.LOG.severe(HString.format("Couldn't load local bends pack: '%s'", file.getName()));
               }
            }
         }

         for(String key : this.config.appliedPackKeys) {
            IBendsPack pack = this.localPacks.get(key);
            if (pack != null) {
               this.appliedPacks.add(pack);
            }
         }

         try {
            PackDataProvider.INSTANCE.createBendsPackData(this.appliedPacks);
         } catch (InvalidPackFormatException var7) {
            this.resetAppliedPacks(true);
            throw var7;
         }
      }
   }

   public void setAppliedPacks(Collection<String> packKeys, boolean saveToConfig) throws InvalidPackFormatException {
      List<IBendsPack> newAppliedPacks = new LinkedList();

      for(String key : packKeys) {
         IBendsPack pack = this.localPacks.get(key);
         if (pack != null) {
            newAppliedPacks.add(pack);
         }
      }

      PackDataProvider.INSTANCE.createBendsPackData(newAppliedPacks);
      this.appliedPacks.clear();
      this.appliedPacks.addAll(newAppliedPacks);
      if (saveToConfig) {
         this.config.setAppliedPacks(packKeys);
      }

   }

   public void resetAppliedPacks(boolean saveToConfig) {
      this.appliedPacks.clear();
      if (saveToConfig) {
         this.config.setAppliedPacks(new String[0]);
      }

      try {
         PackDataProvider.INSTANCE.createBendsPackData(this.appliedPacks);
      } catch (InvalidPackFormatException var3) {
         ;
      }

   }

   public Collection<IBendsPack> getAppliedPacks() {
      return this.appliedPacks;
   }

   public Collection<LocalBendsPack> getLocalPacks() {
      return this.localPacks.values();
   }

   public VFile2 getDataFileForPack(String filename) {
      return new VFile2(this.localDirectory, filename + ".bends");
   }
}
