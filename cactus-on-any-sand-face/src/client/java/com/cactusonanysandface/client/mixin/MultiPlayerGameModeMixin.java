package com.cactusonanysandface.client.mixin;

import com.cactusonanysandface.client.CactusOnAnySandFaceClient;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(MultiPlayerGameMode.class)
public abstract class MultiPlayerGameModeMixin {
	@Shadow
	public abstract InteractionResult useItemOn(LocalPlayer player, InteractionHand hand, BlockHitResult result);

	@Unique
	private boolean cactusonanysandface$redirecting = false;

	@Inject(method = "useItemOn", at = @At("HEAD"), cancellable = true)
	private void cactusonanysandface$plantOnAnySandFace(
		LocalPlayer player,
		InteractionHand hand,
		BlockHitResult hitResult,
		CallbackInfoReturnable<InteractionResult> cir
	) {
		if (!CactusOnAnySandFaceClient.isEnabled() || cactusonanysandface$redirecting) {
			return;
		}

		ItemStack stack = player.getItemInHand(hand);
		if (!stack.is(Items.CACTUS) || hitResult.getDirection() == Direction.UP) {
			return;
		}

		BlockPos hitPos = hitResult.getBlockPos();
		Level level = player.level();
		if (!level.getBlockState(hitPos).is(BlockTags.SAND) || !level.getBlockState(hitPos.above()).isAir()) {
			return;
		}

		BlockHitResult topHit = new BlockHitResult(
			Vec3.atCenterOf(hitPos).add(0.0, 0.5, 0.0),
			Direction.UP,
			hitPos,
			false
		);

		cactusonanysandface$redirecting = true;
		try {
			cir.setReturnValue(this.useItemOn(player, hand, topHit));
		} finally {
			cactusonanysandface$redirecting = false;
		}
	}
}
