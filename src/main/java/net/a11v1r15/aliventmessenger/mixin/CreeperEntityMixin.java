package net.a11v1r15.aliventmessenger.mixin;

import net.minecraft.server.level.ServerLevel;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.monster.Creeper;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.level.Level;

@Mixin(Creeper.class)
public abstract class CreeperEntityMixin
		extends Monster {
	protected CreeperEntityMixin(EntityType<? extends Monster> entityType, Level level) {
		super(entityType, level);
	}

	@Inject(at = @At(value = "HEAD"), method = "explodeCreeper()V")
	private void aliventMessenger$giveExplosionDamageToExplodingCreeper(CallbackInfo info) {
		if (this.level() instanceof ServerLevel serverLevel) {
			this.hurtServer(serverLevel, this.damageSources().explosion(null, null), Float.MAX_VALUE);
		}
	}

	@ModifyVariable(
			method = "mobInteract(Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/InteractionHand;)Lnet/minecraft/world/InteractionResult;",
			at = @At(value = "STORE"), ordinal = 0
	)
	private SoundEvent aliventMessenger$creeperAttackedByIgniter(SoundEvent sound, Player player) {
		this.setLastHurtByMob(player);
		return sound;
	}
}
