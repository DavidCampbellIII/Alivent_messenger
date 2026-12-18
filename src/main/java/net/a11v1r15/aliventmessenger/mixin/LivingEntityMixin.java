package net.a11v1r15.aliventmessenger.mixin;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EntityReference;
import net.minecraft.world.entity.player.Player;
import org.slf4j.Logger;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;

import net.a11v1r15.aliventmessenger.AliventMessengerConfig;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.memory.MemoryModuleType;
import net.minecraft.world.damagesource.CombatTracker;
import net.minecraft.world.entity.monster.zombie.ZombieVillager;
import net.minecraft.world.entity.animal.allay.Allay;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gamerules.GameRules;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin
		extends Entity {
	public LivingEntityMixin(EntityType<?> type, Level level) {
		super(type, level);
	}

	@Shadow
	public abstract CombatTracker getCombatTracker();

	@Shadow
	protected EntityReference<Player> lastHurtByPlayer;

	@Inject(at = @At("HEAD"), method = "die(Lnet/minecraft/world/damagesource/DamageSource;)V")
	private void aliventMessenger$sendAliventMessageToChat(CallbackInfo info) {
		if (!(this.level() instanceof ServerLevel serverLevel)) return;
		if (!serverLevel.getGameRules().get(GameRules.SHOW_DEATH_MESSAGES)) return;

		Component aliventMessage = this.getCombatTracker().getDeathMessage();
		List<ServerPlayer> playerList = Objects.requireNonNull(serverLevel.getServer()).getPlayerList().getPlayers();

		boolean sendMessage = false;

		// Common: Mobs with Custom names, AllMobMessages enabled or Player kill when playerKillMessages is Enabled
		if (this.hasCustomName() || AliventMessengerConfig.allMobMessages ||
				(AliventMessengerConfig.playerKillMessages && this.lastHurtByPlayer != null)) {
			sendMessage = true;
		}

		// Allay: Private message for its "owner"
		else if ((Object) this instanceof Allay allay && allay.hasItemInHand()) {
			Optional<UUID> likedPlayer = allay.getBrain().getMemory(MemoryModuleType.LIKED_PLAYER);
			likedPlayer.ifPresent(targetUUID -> playerList.forEach(player -> {
				if (player.getUUID().equals(targetUUID)) {
					player.sendSystemMessage(aliventMessage, false);
				}
			}));
		}

		// Non-wild Zombie Villagers:
		else if (AliventMessengerConfig.villagerMessages &&
				(Object) this instanceof ZombieVillager zombieVillager &&
				!zombieVillager.removeWhenFarAway(Double.MAX_VALUE)) {
			sendMessage = true;
		}

		// Envio final, se necessário
		if (sendMessage) {
			playerList.forEach(player -> player.sendSystemMessage(aliventMessage, false));
		}
	}


	@WrapWithCondition(
			method = "die(Lnet/minecraft/world/damagesource/DamageSource;)V",
			at = @At(value = "INVOKE", target = "Lorg/slf4j/Logger;info(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V")
	)
	private boolean aliventMessenger$conditionallyRemoveAliventMessageFromLog(Logger instance, String message, Object p0, Object p1) {
		return !AliventMessengerConfig.aliventMessageServerSpamRemover;
	}
}
