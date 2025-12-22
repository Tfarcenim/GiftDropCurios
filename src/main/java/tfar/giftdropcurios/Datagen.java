package tfar.giftdropcurios;

import net.mcreator.giftdrop.init.GiftDropModBlocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.data.loot.packs.VanillaBlockLoot;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.ValidationContext;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraftforge.common.data.BlockTagsProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.common.data.LanguageProvider;
import net.minecraftforge.data.event.GatherDataEvent;
import org.jetbrains.annotations.Nullable;
import top.theillusivec4.curios.api.CuriosDataProvider;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CompletableFuture;

public class Datagen {
    static void gather(GatherDataEvent event) {
        DataGenerator generator = event.getGenerator();
        PackOutput output = generator.getPackOutput();
        ExistingFileHelper existingFileHelper = event.getExistingFileHelper();
        CompletableFuture<HolderLookup.Provider> lookupProvider = event.getLookupProvider();
        BlockTagP blockTagP = new BlockTagP(output, lookupProvider, existingFileHelper);
        generator.addProvider(true, blockTagP);
        generator.addProvider(true, new ItemTagP(output, lookupProvider, blockTagP.contentsGetter(), existingFileHelper));
        generator.addProvider(true, new ModCuriosDataProvider(event));
        generator.addProvider(true, new Lang(output));
        //generator.addProvider(true,ModLootTableProvider.create(output));
    }

    public static class ModLootTableProvider extends LootTableProvider {


        public ModLootTableProvider(PackOutput output, Set<ResourceLocation> requiredTables, List<SubProviderEntry> subProviders) {
            super(output, requiredTables, subProviders);
        }

        @Override
        protected void validate(Map<ResourceLocation, LootTable> map, ValidationContext validationcontext) {

        }

        public static LootTableProvider create(PackOutput output) {
            return new ModLootTableProvider(output, BuiltInLootTables.all(), List.of(
                    new LootTableProvider.SubProviderEntry(ModBlockLoot::new, LootContextParamSets.BLOCK)));
        }


        static class ModBlockLoot extends VanillaBlockLoot {


            @Override
            protected void generate() {
                dropOther(GiftDropModBlocks.GREEN_RED_FESTIVE_GIFT.get(), Items.DIAMOND);
            }

            @Override
            protected Iterable<Block> getKnownBlocks() {
                return List.of(GiftDropModBlocks.GREEN_RED_FESTIVE_GIFT.get());
            }
        }
    }


    static class ItemTagP extends ItemTagsProvider {
        public ItemTagP(PackOutput p_275343_, CompletableFuture<HolderLookup.Provider> p_275729_, CompletableFuture<TagLookup<Block>> p_275322_, @Nullable ExistingFileHelper existingFileHelper) {
            super(p_275343_, p_275729_, p_275322_, GiftDropCurios.MODID, existingFileHelper);
        }

        @Override
        protected void addTags(HolderLookup.Provider provider) {
            tag(ModTags.HEAD).add(CuriosItems.HEAD_ITEMS.toArray(new Item[0]));
        }
    }

    static class BlockTagP extends BlockTagsProvider {
        public BlockTagP(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, @Nullable ExistingFileHelper existingFileHelper) {
            super(output, lookupProvider, GiftDropCurios.MODID, existingFileHelper);
        }

        @Override
        protected void addTags(HolderLookup.Provider provider) {

        }
    }


    static class Lang extends LanguageProvider {
        public Lang(PackOutput output) {
            super(output, GiftDropCurios.MODID, "en_us");
        }

        @Override
        protected void addTranslations() {
            add("curios.identifier.feet","Feet");
        }
    }

    static class ModCuriosDataProvider extends CuriosDataProvider {

        public ModCuriosDataProvider(GatherDataEvent event) {
            super(GiftDropCurios.MODID, event.getGenerator().getPackOutput(), event.getExistingFileHelper(), event.getLookupProvider());
        }

        @Override
        public void generate(HolderLookup.Provider registries, ExistingFileHelper fileHelper) {
            createSlot("feet");
            this.createEntities("entity_slots")
                    .addPlayer()
                    .addSlots("head","back","belt","feet");

        }
    }
}
