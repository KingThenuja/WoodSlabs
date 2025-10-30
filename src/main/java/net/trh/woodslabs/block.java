package net.trh.woodslabs;

import net.minecraft.block.*;
import net.minecraft.block.enums.NoteBlockInstrument;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.Identifier;

import java.util.function.Function;

import static net.minecraft.block.Blocks.*;

public class block {


    public static final Block OAK_LOG_TOP_SLAB  = registerBlock("oak_log_top_slab", SlabBlock::new, AbstractBlock.Settings.create().mapColor(OAK_LOG.getDefaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sounds(BlockSoundGroup.WOOD), true);
    public static final Block PALE_OAK_LOG_TOP_SLAB  = registerBlock("pale_oak_log_top_slab", SlabBlock::new, AbstractBlock.Settings.create().mapColor(PALE_OAK_LOG.getDefaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sounds(BlockSoundGroup.WOOD), true);
    public static final Block BIRCH_LOG_TOP_SLAB  = registerBlock("birch_log_top_slab", SlabBlock::new, AbstractBlock.Settings.create().mapColor(BIRCH_LOG.getDefaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sounds(BlockSoundGroup.WOOD), true);
    public static final Block JUNGLE_LOG_TOP_SLAB  = registerBlock("jungle_log_top_slab", SlabBlock::new, AbstractBlock.Settings.create().mapColor(JUNGLE_LOG.getDefaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sounds(BlockSoundGroup.WOOD), true);
    public static final Block ACACIA_LOG_TOP_SLAB  = registerBlock("acacia_log_top_slab", SlabBlock::new, AbstractBlock.Settings.create().mapColor(ACACIA_LOG.getDefaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sounds(BlockSoundGroup.WOOD), true);
    public static final Block MANGROVE_LOG_TOP_SLAB  = registerBlock("mangrove_log_top_slab", SlabBlock::new, AbstractBlock.Settings.create().mapColor(MANGROVE_LOG.getDefaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sounds(BlockSoundGroup.WOOD), true);
    public static final Block SPRUCE_LOG_TOP_SLAB  = registerBlock("spruce_log_top_slab", SlabBlock::new, AbstractBlock.Settings.create().mapColor(SPRUCE_LOG.getDefaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sounds(BlockSoundGroup.WOOD), true);
    public static final Block DARK_OAK_LOG_TOP_SLAB  = registerBlock("dark_oak_log_top_slab", SlabBlock::new, AbstractBlock.Settings.create().mapColor(DARK_OAK_LOG.getDefaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sounds(BlockSoundGroup.WOOD), true);
    public static final Block CHERRY_LOG_TOP_SLAB  = registerBlock("cherry_log_top_slab", SlabBlock::new, AbstractBlock.Settings.create().mapColor(CHERRY_LOG.getDefaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sounds(BlockSoundGroup.WOOD), true);
    public static final Block CRIMSON_STEM_TOP_SLAB  = registerBlock("crimson_stem_top_slab", SlabBlock::new, AbstractBlock.Settings.create().mapColor(CRIMSON_STEM.getDefaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sounds(BlockSoundGroup.STEM), true);
    public static final Block WARPED_STEM_TOP_SLAB  = registerBlock("warped_stem_top_slab", SlabBlock::new, AbstractBlock.Settings.create().mapColor(WARPED_STEM.getDefaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sounds(BlockSoundGroup.STEM), true);

    public static final Block OAK_LOG_BOTTOM_SLAB  = registerBlock("oak_log_bottom_slab", SlabBlock::new, AbstractBlock.Settings.create().mapColor(OAK_LOG.getDefaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sounds(BlockSoundGroup.WOOD), true);
    public static final Block PALE_OAK_LOG_BOTTOM_SLAB  = registerBlock("pale_oak_log_bottom_slab", SlabBlock::new, AbstractBlock.Settings.create().mapColor(PALE_OAK_LOG.getDefaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sounds(BlockSoundGroup.WOOD), true);
    public static final Block BIRCH_LOG_BOTTOM_SLAB  = registerBlock("birch_log_bottom_slab", SlabBlock::new, AbstractBlock.Settings.create().mapColor(BIRCH_LOG.getDefaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sounds(BlockSoundGroup.WOOD), true);
    public static final Block JUNGLE_LOG_BOTTOM_SLAB  = registerBlock("jungle_log_bottom_slab", SlabBlock::new, AbstractBlock.Settings.create().mapColor(JUNGLE_LOG.getDefaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sounds(BlockSoundGroup.WOOD), true);
    public static final Block ACACIA_LOG_BOTTOM_SLAB  = registerBlock("acacia_log_bottom_slab", SlabBlock::new, AbstractBlock.Settings.create().mapColor(ACACIA_LOG.getDefaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sounds(BlockSoundGroup.WOOD), true);
    public static final Block MANGROVE_LOG_BOTTOM_SLAB  = registerBlock("mangrove_log_bottom_slab", SlabBlock::new, AbstractBlock.Settings.create().mapColor(MANGROVE_LOG.getDefaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sounds(BlockSoundGroup.WOOD), true);
    public static final Block SPRUCE_LOG_BOTTOM_SLAB  = registerBlock("spruce_log_bottom_slab", SlabBlock::new, AbstractBlock.Settings.create().mapColor(SPRUCE_LOG.getDefaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sounds(BlockSoundGroup.WOOD), true);
    public static final Block DARK_OAK_LOG_BOTTOM_SLAB  = registerBlock("dark_oak_log_bottom_slab", SlabBlock::new, AbstractBlock.Settings.create().mapColor(DARK_OAK_LOG.getDefaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sounds(BlockSoundGroup.WOOD), true);
    public static final Block CHERRY_LOG_BOTTOM_SLAB  = registerBlock("cherry_log_bottom_slab", SlabBlock::new, AbstractBlock.Settings.create().mapColor(CHERRY_LOG.getDefaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sounds(BlockSoundGroup.WOOD), true);
    public static final Block CRIMSON_STEM_BOTTOM_SLAB  = registerBlock("crimson_stem_bottom_slab", SlabBlock::new, AbstractBlock.Settings.create().mapColor(CRIMSON_STEM.getDefaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sounds(BlockSoundGroup.STEM), true);
    public static final Block WARPED_STEM_BOTTOM_SLAB  = registerBlock("warped_stem_bottom_slab", SlabBlock::new, AbstractBlock.Settings.create().mapColor(WARPED_STEM.getDefaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sounds(BlockSoundGroup.STEM), true);



    private static Block registerBlock(String name, Function<AbstractBlock.Settings, Block> blockFactory, AbstractBlock.Settings settings, boolean shouldRegisterItem) {
        RegistryKey<Block> blockKey = keyOfBlock(name);
        Block block = blockFactory.apply(settings.registryKey(blockKey));
        if (shouldRegisterItem) {
            RegistryKey<Item> itemKey = keyOfItem(name);
            BlockItem blockItem = new BlockItem(block, new Item.Settings().registryKey(itemKey).useBlockPrefixedTranslationKey());
            Registry.register(Registries.ITEM, itemKey, blockItem);
        }
        return Registry.register(Registries.BLOCK, blockKey, block);
    }
    private static RegistryKey<Block> keyOfBlock(String name) {
        return RegistryKey.of(RegistryKeys.BLOCK, Identifier.of(WoodSlabs.MOD_ID, name));
    }
    private static RegistryKey<Item> keyOfItem(String name) {
        return RegistryKey.of(RegistryKeys.ITEM, Identifier.of(WoodSlabs.MOD_ID, name));
    }
    public static void initialize() {}
}
