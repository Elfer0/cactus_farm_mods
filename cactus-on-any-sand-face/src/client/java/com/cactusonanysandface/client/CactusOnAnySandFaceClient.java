package com.cactusonanysandface.client;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.ChatFormatting;
import net.minecraft.client.KeyMapping;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

public class CactusOnAnySandFaceClient implements ClientModInitializer {
	public static final String MOD_ID = "cactusonanysandface";

	public static final KeyMapping.Category CATEGORY = KeyMapping.Category.register(
		Identifier.fromNamespaceAndPath(MOD_ID, "general")
	);

	private static KeyMapping toggleKey;
	private static boolean enabled = false;

	public static boolean isEnabled() {
		return enabled;
	}

	@Override
	public void onInitializeClient() {
		toggleKey = KeyMappingHelper.registerKeyMapping(new KeyMapping(
			"key.cactusonanysandface.toggle",
			InputConstants.Type.KEYBOARD,
			InputConstants.KEY_GRAVE,
			CATEGORY
		));

		ClientTickEvents.END_CLIENT_TICK.register(client -> {
			while (toggleKey.consumeClick()) {
				enabled = !enabled;
				if (client.player != null) {
					client.player.sendOverlayMessage(
						Component.translatable(
							enabled ? "message.cactusonanysandface.enabled" : "message.cactusonanysandface.disabled"
						).withStyle(enabled ? ChatFormatting.GREEN : ChatFormatting.RED)
					);
				}
			}
		});
	}
}
