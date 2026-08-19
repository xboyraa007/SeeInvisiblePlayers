package com.seeinvisible.client;

import com.seeinvisible.config.ModConfig;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

public class SeeInvisibleClient implements ClientModInitializer {
    public static KeyBinding toggleKeyBinding;

    @Override
    public void onInitializeClient() {
        toggleKeyBinding = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.seeinvisible.toggle",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_V,
                KeyBinding.Category.MISC
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (toggleKeyBinding.wasPressed()) {
                boolean state = ModConfig.toggle();
                if (client.player != null) {
                    Text message = state 
                        ? Text.translatable("text.seeinvisible.toggle.enabled")
                        : Text.translatable("text.seeinvisible.toggle.disabled");
                    client.player.sendMessage(message, true);
                }
            }
        });
    }
}
