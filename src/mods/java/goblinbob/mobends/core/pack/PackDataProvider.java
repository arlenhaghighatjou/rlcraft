package goblinbob.mobends.core.pack;

import com.google.gson.JsonParser;
import com.google.gson.JsonSyntaxException;
import goblinbob.mobends.core.animation.keyframe.AnimationLoader;
import goblinbob.mobends.core.kumo.state.IKumoValidationContext;
import goblinbob.mobends.core.kumo.state.template.AnimatorTemplate;
import goblinbob.mobends.core.kumo.state.template.LayerTemplate;
import goblinbob.mobends.core.kumo.state.template.MalformedKumoTemplateException;
import java.io.IOException;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import net.lax1dude.eaglercraft.v1_8.HString;
import net.lax1dude.eaglercraft.v1_8.internal.vfs2.VFile2;

public class PackDataProvider {
   public static final PackDataProvider INSTANCE = new PackDataProvider();
   private Map<IBendsPack, BendsPackData> dataMap = new HashMap();
   private BendsPackData appliedData;

   private PackDataProvider() {
   }

   public void createBendsPackData(Collection<IBendsPack> packs) throws InvalidPackFormatException {
      List<BendsPackData> dataList = new LinkedList();

      for(IBendsPack pack : packs) {
         BendsPackData data = this.getDataForPack(pack);
         if (data != null) {
            dataList.add(data);
         }
      }

      if (dataList.size() == 0) {
         this.appliedData = null;
      }

      this.appliedData = PackCombiner.combineData(dataList);
   }

   public void clearCache() {
      this.dataMap.clear();
   }

   public BendsPackData getDataForPack(IBendsPack bendsPack) throws InvalidPackFormatException {
      if (this.dataMap.containsKey(bendsPack)) {
         return (BendsPackData)this.dataMap.get(bendsPack);
      } else if (bendsPack instanceof LocalBendsPack) {
         try {
            VFile2 file = PackManager.INSTANCE.getDataFileForPack(bendsPack.getKey());
            String json = file.getAllChars();
            BendsPackData data = json == null ? null : BendsPackData.read(JsonParser.parseString(json).getAsJsonObject());
            if (data == null) {
               throw new InvalidPackFormatException(bendsPack.getDisplayName(), HString.format("Data for pack '%s' couldn't be fetched", bendsPack.getKey()));
            }

            this.validatePackData(data);
            this.dataMap.put(bendsPack, data);
            return data;
         } catch (MalformedKumoTemplateException | JsonSyntaxException var6) {
            var6.printStackTrace();
            throw new InvalidPackFormatException(bendsPack.getDisplayName(), HString.format("The '%s' pack isn't in a correct format.", bendsPack.getKey()));
         }
      } else {
         return null;
      }
   }

   public void validatePackData(final BendsPackData data) throws MalformedKumoTemplateException {
      IKumoValidationContext context = new IKumoValidationContext() {
         public boolean doesAnimationExist(String animationKey) {
            if (data.keyframeAnimations.containsKey(animationKey)) {
               return true;
            } else {
               try {
                  return AnimationLoader.loadFromPath(animationKey) != null;
               } catch (IOException var3) {
                  var3.printStackTrace();
                  return false;
               }
            }
         }
      };

      for(AnimatorTemplate animator : data.targets.values()) {
         for(LayerTemplate layer : animator.layers) {
            layer.validate(context);
         }
      }

   }

   public BendsPackData getAppliedData() {
      return this.appliedData;
   }
}
