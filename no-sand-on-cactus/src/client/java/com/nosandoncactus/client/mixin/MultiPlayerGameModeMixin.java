package com.nosandoncactus.client.mixin;

import com.nosandoncactus.client.NoSandOnCactusClient;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.BlockHitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(MultiPlayerGameMode.class)
public class MultiPlayerGameModeMixin {
	@Inject(method = "useItemOn", at = @At("HEAD"), cancellable = true)
	private void nosandoncactus$preventSandOnCactus(
		LocalPlayer player,
		InteractionHand hand,
		BlockHitResult hitResult,
		CallbackInfoReturnable<InteractionResult> cir
	) {
		if (!NoSandOnCactusClient.isEnabled()) {
			return;
		}

		ItemStack stack = player.getItemInHand(hand);
		if (!stack.is(Items.SAND) && !stack.is(Items.RED_SAND) && !stack.is(ItemTags.SAND)) {
			return;
		}

		Level level = player.level();
		BlockPos hitPos = hitResult.getBlockPos();
		BlockPos placePos = level.getBlockState(hitPos).canBeReplaced()
			? hitPos
			: hitPos.relative(hitResult.getDirection());

		if (level.getBlockState(placePos.below()).is(Blocks.CACTUS)) {
			cir.setReturnValue(InteractionResult.FAIL);
		}
	}
}
