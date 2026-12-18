package net.a11v1r15.aliventmessenger.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.monster.zombie.Zombie;
import net.minecraft.world.entity.monster.zombie.ZombieVillager;
import net.minecraft.world.entity.npc.villager.VillagerData;
import net.minecraft.world.entity.npc.villager.VillagerProfession;
import net.minecraft.world.level.Level;

@Mixin(ZombieVillager.class)
public abstract class ZombieVillagerEntityMixin
		extends Zombie {
	public ZombieVillagerEntityMixin(EntityType<? extends Zombie> entityType, Level level) {
		super(entityType, level);
	}

	@Shadow
	public abstract VillagerData getVillagerData();

	@Override
	protected Component getTypeName() {
		if (!this.getVillagerData().profession().is(VillagerProfession.NONE)) {
			Component profession = this.getVillagerData().profession().value().name();
			Component specie = this.getType().getDescription();
			return Component.translatable("commands.list.nameAndId", specie, profession);
		}
		return this.getType().getDescription();
	}
}
