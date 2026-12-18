package net.a11v1r15.aliventmessenger.mixin;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.animal.Animal;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;

import net.a11v1r15.aliventmessenger.AliventMessengerConfig;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;

@Mixin(TamableAnimal.class)
public abstract class TameableEntityMixin extends Animal {

	protected TameableEntityMixin(EntityType<? extends Animal> entityType, Level level) {
		super(entityType, level);
	}

	@WrapWithCondition(
			method = "die(Lnet/minecraft/world/damagesource/DamageSource;)V",
			at = @At(value = "INVOKE", target = "Lnet/minecraft/server/level/ServerPlayer;sendSystemMessage(Lnet/minecraft/network/chat/Component;)V")
	)
	private boolean aliventMessenger$conditionallyUnprivateTameableDeathMessage(ServerPlayer instance, Component message) {
		return !(this.hasCustomName() || AliventMessengerConfig.allMobMessages ||
				(AliventMessengerConfig.playerKillMessages && this.getLastHurtByMob() instanceof ServerPlayer));
	}
}
