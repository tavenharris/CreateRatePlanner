package com.example.createrateplanner.compat;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.neoforged.fml.ModList;

/**
 * Safe runtime guard around {@link RatePlannerJeiPlugin} so JEI remains optional.
 */
public final class JeiCompat {

    private JeiCompat() {
    }

    public static boolean isLoaded() {
        return ModList.get().isLoaded("jei");
    }

    public static ItemStack getHoveredItem() {
        return isLoaded() ? RatePlannerJeiPlugin.getHoveredItem() : ItemStack.EMPTY;
    }

    public static boolean showRecipesFor(Item item) {
        return isLoaded() && RatePlannerJeiPlugin.showRecipesFor(item);
    }
}
