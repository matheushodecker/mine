package com.yourname.harbinger.core;

import com.yourname.harbinger.ProjectHarbinger;
import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModItems {

    public static final Item DETONATOR = registerItem("detonator",
            new Item(new FabricItemSettings().maxCount(1)));

    private static Item registerItem(String name, Item item) {
        return Registry.register(Registries.ITEM, new Identifier(ProjectHarbinger.MOD_ID, name), item);
    }

    public static void registerItems() {
        // Este método é chamado para inicializar os itens
    }
}