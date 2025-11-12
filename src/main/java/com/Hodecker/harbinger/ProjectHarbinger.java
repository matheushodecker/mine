package com.yourname.harbinger;

import com.yourname.harbinger.core.ModBlocks;
import com.yourname.harbinger.core.ModCommands;
import com.yourname.harbinger.core.ModItems;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ProjectHarbinger implements ModInitializer {
    public static final String MOD_ID = "project_harbinger";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        ModBlocks.registerBlocks();
        ModItems.registerItems();
        ModCommands.registerCommands();
    }
}