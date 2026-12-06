package goblinbob.mobends.core.pack;

import com.google.gson.JsonParser;
import goblinbob.mobends.core.util.BendsPackHelper;
import javax.annotation.Nullable;
import net.lax1dude.eaglercraft.v1_8.internal.vfs2.VFile2;
import net.minecraft.util.ResourceLocation;

public class LocalBendsPack implements IBendsPack {
   private BendsPackMeta metadata;
   private ResourceLocation thumbnailLocation = new ResourceLocation("mobends", "textures/gui/default_pack_thumbnail.png");

   public LocalBendsPack(String displayName, String author, String description) {
      this.metadata = new BendsPackMeta();
      this.metadata.key = BendsPackHelper.constructPackName(displayName);
      this.metadata.displayName = displayName;
      this.metadata.author = author;
      this.metadata.description = description;
   }

   public LocalBendsPack(BendsPackMeta metadata) {
      this.metadata = metadata;
   }

   public void rename(String newName) {
      if (!this.metadata.key.equals(newName)) {
         this.metadata.key = newName;
      }
   }

   public String getKey() {
      return this.metadata.key;
   }

   public String getDisplayName() {
      return this.metadata.displayName;
   }

   public String getAuthor() {
      return this.metadata.author;
   }

   public String getDescription() {
      return this.metadata.description;
   }

   @Nullable
   public ResourceLocation getThumbnail() {
      return this.thumbnailLocation;
   }

   public boolean canPackBeEdited() {
      return true;
   }

   @Nullable
   public static LocalBendsPack readFromFile(VFile2 file) {
      String json = file.getAllChars();
      return json == null ? null : new LocalBendsPack(BendsPackMeta.read(JsonParser.parseString(json).getAsJsonObject()));
   }
}
