package com.yourname.harbinger.core;

import com.yourname.harbinger.ProjectHarbinger;
import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.fabricmc.fabric.api.object.builder.v1.block.FabricBlockSettings;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.item.BlockItem;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModBlocks {

    public static final Block WARHEAD_BLOCK = registerBlock("warhead_block",
            new Block(FabricBlockSettings.copyOf(Blocks.IRON_BLOCK).strength(5.0f)));

    public static final Block SILO_DOOR = registerBlock("silo_door",
            new Block(FabricBlockSettings.copyOf(Blocks.IRON_BLOCK).strength(50.0f)));
            
    public static final Block TRINITITE = registerBlock("trinitite",
            new Block(FabricBlockSettings.copyOf(Blocks.GLASS).strength(2.0f).luminance(2)));

    private static Block registerBlock(String name, Block block) {
        registerBlockItem(name, block);
        return Registry.register(Registries.BLOCK, new Identifier(ProjectHarbinger.MOD_ID, name), block);
    }

    private static void registerBlockItem(String name, Block block) {
        Registry.register(Registries.ITEM, new Identifier(ProjectHarbinger.MOD_ID, name),
                new BlockItem(block, new FabricItemSettings()));
    }

    public static void registerBlocks() {
        // Este método é chamado para inicializar os blocos
    }
}