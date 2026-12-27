package com.example.client;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.lwjgl.glfw.GLFW;

public class SwordSkinsClient implements ClientModInitializer {
    public static ResourceLocation selectedModel = null;
    private static KeyMapping openMenuKey;

    @Override
    public void onInitializeClient() {
        openMenuKey = KeyBindingHelper.registerKeyBinding(new KeyMapping(
                "key.sword-skins.open_menu",
                InputConstants.Type.KEYSYM,
                GLFW.GLFW_KEY_0,
                "category.sword-skins"
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openMenuKey.consumeClick()) {
                client.setScreen(new SkinMenuScreen());
            }
            if (client.player != null) {
                ItemStack mainHand = client.player.getMainHandStack();
                if (mainHand.is(Items.DIAMOND_SWORD)) {
                    if (selectedModel != null) {
                        mainHand.set(DataComponents.ITEM_MODEL, selectedModel);
                    } else {
                        mainHand.remove(DataComponents.ITEM_MODEL);
                    }
                }
            }
        });
    }

    public static class SkinMenuScreen extends Screen {
        protected SkinMenuScreen() {
            super(Component.literal("Выбор скина меча"));
        }

        @Override
        protected void init() {
            int centerX = this.width / 2 - 100;
            int startY = this.height / 2 - 60;

            this.addRenderableWidget(Button.builder(Component.literal("Обычный алмазный меч"), button -> {
                selectedModel = null;
                this.onClose();
            }).bounds(centerX, startY, 200, 20).build());

            this.addRenderableWidget(Button.builder(Component.literal("Курочка KFC"), button -> {
                selectedModel = ResourceLocation.withDefaultNamespace("cooked_chicken");
                this.onClose();
            }).bounds(centerX, startY + 25, 200, 20).build());

            this.addRenderableWidget(Button.builder(Component.literal("Золотой банан (Морковь)"), button -> {
                selectedModel = ResourceLocation.withDefaultNamespace("golden_carrot");
                this.onClose();
            }).bounds(centerX, startY + 50, 200, 20).build());

            this.addRenderableWidget(Button.builder(Component.literal("Палка-копалка"), button -> {
                selectedModel = ResourceLocation.withDefaultNamespace("blaze_rod");
                this.onClose();
            }).bounds(centerX, startY + 75, 200, 20).build());
        }
    }
}
