package com.example.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;

public class SwordSkinsClient implements ClientModInitializer {
    public static Identifier selectedModel = null;
    private static KeyBinding openMenuKey;

    @Override
    public void onInitializeClient() {
        openMenuKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.sword-skins.open_menu",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_0,
                "category.sword-skins"
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openMenuKey.wasPressed()) {
                client.setScreen(new SkinMenuScreen());
            }
            if (client.player != null) {
                ItemStack mainHand = client.player.getMainHandStack();
                if (mainHand.isOf(Items.DIAMOND_SWORD)) {
                    if (selectedModel != null) {
                        mainHand.set(DataComponentTypes.ITEM_MODEL, selectedModel);
                    } else {
                        mainHand.remove(DataComponentTypes.ITEM_MODEL);
                    }
                }
            }
        });
    }

    public static class SkinMenuScreen extends Screen {
        protected SkinMenuScreen() {
            super(Text.literal("Выбор скина меча"));
        }

        @Override
        protected void init() {
            int centerX = this.width / 2 - 100;
            int startY = this.height / 2 - 60;

            this.addDrawableChild(ButtonWidget.builder(Text.literal("Обычный алмазный меч"), button -> {
                selectedModel = null;
                this.close();
            }).dimensions(centerX, startY, 200, 20).build());

            this.addDrawableChild(ButtonWidget.builder(Text.literal("Курочка KFC"), button -> {
                selectedModel = Identifier.of("minecraft", "cooked_chicken");
                this.close();
            }).dimensions(centerX, startY + 25, 200, 20).build());

            this.addDrawableChild(ButtonWidget.builder(Text.literal("Золотой банан (Морковь)"), button -> {
                selectedModel = Identifier.of("minecraft", "golden_carrot");
                this.close();
            }).dimensions(centerX, startY + 50, 200, 20).build());

            this.addDrawableChild(ButtonWidget.builder(Text.literal("Палка-копалка"), button -> {
                selectedModel = Identifier.of("minecraft", "blaze_rod");
                this.close();
            }).dimensions(centerX, startY + 75, 200, 20).build());
        }
    }
}
