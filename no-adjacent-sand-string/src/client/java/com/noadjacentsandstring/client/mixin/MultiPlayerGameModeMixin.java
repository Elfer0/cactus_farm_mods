package com.noadjacentsandstring.client.mixin;

import com.noadjacentsandstring.client.NoAdjacentSandStringClient;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.BlockHitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(MultiPlayerGameMode.class)
public class MultiPlayerGameModeMixin {
	@Inject(method = "useItemOn", at = @At("HEAD"), cancellable = true)
	private void noadjacentsandstring$preventAdjacentSamePlacement(
		LocalPlayer player,
		InteractionHand hand,
		BlockHitResult hitResult,
		CallbackInfoReturnable<InteractionResult> cir
	) {
		if (!NoAdjacentSandStringClient.isEnabled()) {
			return;
		}

		ItemStack stack = player.getItemInHand(hand);
		boolean placingSand = stack.is(Items.SAND) || stack.is(Items.RED_SAND) || stack.is(ItemTags.SAND);
		boolean placingString = stack.is(Items.STRING);

		if (!placingSand && !placingString) {
			return;
		}

		Level level = player.level();
		BlockPos hitPos = hitResult.getBlockPos();
		BlockPos placePos = level.getBlockState(hitPos).canBeReplaced()
			? hitPos
			: hitPos.relative(hitResult.getDirection());

		if (placingSand && noadjacentsandstring$hasAdjacentSand(level, placePos)) {
			cir.setReturnValue(InteractionResult.FAIL);
		} else if (placingString && noadjacentsandstring$hasAdjacentString(level, placePos)) {
			cir.setReturnValue(InteractionResult.FAIL);
		}
	}

	@Unique
	private static boolean noadjacentsandstring$hasAdjacentSand(Level level, BlockPos pos) {
		for (Direction dir : Direction.values()) {
			if (level.getBlockState(pos.relative(dir)).is(BlockTags.SAND)) {
				return true;
			}
		}
		return false;
	}

	@Unique
	private static boolean noadjacentsandstring$hasAdjacentString(Level level, BlockPos pos) {
		for (Direction dir : Direction.values()) {
			if (level.getBlockState(pos.relative(dir)).is(Blocks.TRIPWIRE)) {
				return true;
			}
		}
		return false;
	}
}
