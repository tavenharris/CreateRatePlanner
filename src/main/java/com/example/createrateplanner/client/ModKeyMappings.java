package com.example.createrateplanner.client;

import com.example.createrateplanner.CreateRatePlanner;
import com.example.createrateplanner.compat.JeiCompat;
import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.client.event.ScreenEvent;
import org.lwjgl.glfw.GLFW;

/**
 * Registers keybind for opening the Production Rate Planner (including JEI/inventory hover).
 */
public final class ModKeyMappings {

    public static final String CATEGORY = "key.categories." + CreateRatePlanner.ID;

    public static final KeyMapping OPEN_PLANNER = new KeyMapping(
            "key." + CreateRatePlanner.ID + ".open_planner",
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_P,
            CATEGORY
    );

    private ModKeyMappings() {
    }

    @EventBusSubscriber(modid = CreateRatePlanner.ID, value = Dist.CLIENT)
    public static final class ClientModEvents {
        @SubscribeEvent
        public static void onRegisterKeyMappings(RegisterKeyMappingsEvent event) {
            event.register(OPEN_PLANNER);
        }

        @SubscribeEvent
        public static void onClientTick(ClientTickEvent.Post event) {
            Minecraft mc = Minecraft.getInstance();
            if (mc.player == null || mc.screen != null) {
                return;
            }
            while (OPEN_PLANNER.consumeClick()) {
                mc.setScreen(new ProductionPlannerScreen());
            }
        }

        @SubscribeEvent
        public static void onScreenKeyPressed(ScreenEvent.KeyPressed.Pre event) {
            if (!OPEN_PLANNER.matches(event.getKeyCode(), event.getScanCode())) {
                return;
            }
            Screen screen = event.getScreen();
            if (screen instanceof ProductionPlannerScreen) {
                return;
            }
            if (screen.getFocused() instanceof EditBox editBox && editBox.isFocused()) {
                return;
            }

            ItemStack hovered = JeiCompat.getHoveredItem();
            if (hovered.isEmpty() && screen instanceof AbstractContainerScreen<?> containerScreen) {
                Slot slot = containerScreen.getSlotUnderMouse();
                if (slot != null && slot.hasItem()) {
                    hovered = slot.getItem();
                }
            }

            if (!hovered.isEmpty()) {
                Minecraft.getInstance().setScreen(new ProductionPlannerScreen(hovered.getItem()));
                event.setCanceled(true);
            }
        }
    }
}
