package net.a11v1r15.aliventmessenger.mixin;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.npc.villager.AbstractVillager;
import net.minecraft.world.entity.npc.villager.Villager;
import net.minecraft.world.level.gamerules.GameRules;
import org.slf4j.Logger;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;

import net.a11v1r15.aliventmessenger.AliventMessengerConfig;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;
import java.util.Objects;

@Mixin(Villager.class)
public abstract class VillagerEntityMixin
		extends AbstractVillager {
	public VillagerEntityMixin(EntityType<? extends AbstractVillager> entityType, Level level) {
		super(entityType, level);
	}

	@Inject(method = "die", at = @At("HEAD"))
	private void aliventMessenger$onVillagerDeath(DamageSource damageSource, CallbackInfo ci) {
		if (!(this.level() instanceof ServerLevel serverLevel)) return;
		if (!serverLevel.getGameRules().get(GameRules.SHOW_DEATH_MESSAGES)) return;
		if (!AliventMessengerConfig.villagerMessages) return;

		List<ServerPlayer> players = Objects.requireNonNull(serverLevel.getServer()).getPlayerList().getPlayers();
		players.forEach(player -> player.sendSystemMessage(this.getCombatTracker().getDeathMessage(), false));
	}


	@WrapWithCondition(
			method = "die(Lnet/minecraft/world/damagesource/DamageSource;)V",
			at = @At(value = "INVOKE", target = "Lorg/slf4j/Logger;info(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V")
	)
	private boolean aliventMessenger$conditionallyRemoveVillagerMessageFromLog(Logger instance, String message, Object p0, Object p1) {
		return !AliventMessengerConfig.aliventMessageServerSpamRemover;
	}

	@WrapWithCondition(
			method = "thunderHit(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/entity/LightningBolt;)V",
			at = @At(value = "INVOKE", target = "Lorg/slf4j/Logger;info(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V")
	)
	private boolean aliventMessenger$conditionallyRemoveWitchMessageFromLog(Logger instance, String message, Object p0, Object p1) {
		return !AliventMessengerConfig.aliventMessageServerSpamRemover;
	}
}
