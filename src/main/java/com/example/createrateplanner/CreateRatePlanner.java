package com.example.createrateplanner;

import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

@Mod(CreateRatePlanner.ID)
public class CreateRatePlanner {
    public static final String ID = "createrateplanner";

    public CreateRatePlanner(IEventBus modBus) {
    }

    public static ResourceLocation asResource(String path) {
        return ResourceLocation.fromNamespaceAndPath(ID, path);
    }
}
