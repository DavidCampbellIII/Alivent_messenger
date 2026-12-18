package net.a11v1r15.aliventmessenger.mixin;

import net.a11v1r15.aliventmessenger.AliventColorUtil;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;

import net.a11v1r15.aliventmessenger.AliventMessengerConfig;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.component.ItemLore;

@Mixin(Entity.class)
public abstract class EntityMixin {
	@Shadow
	public abstract boolean hasCustomName();

	@Shadow
	public abstract Component getCustomName();

	@Shadow
	protected abstract Component getTypeName();

	@Shadow
	public abstract EntityType<?> getType();

	@ModifyVariable(
			method = "spawnAtLocation(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/entity/item/ItemEntity;",
			at = @At(value = "STORE"), ordinal = 0
	)
	private ItemEntity aliventMessenger$giveLoreNameToDroppings(ItemEntity x) {
		if (AliventMessengerConfig.loreDrops && this.hasCustomName()) {
			ItemLore lore = ItemLore.EMPTY.withLineAdded(Component.literal(this.getCustomName().getString()));
			x.getItem().set(DataComponents.LORE, lore);
		}
		return x;
	}

	@ModifyVariable(
			method = "getName()Lnet/minecraft/network/chat/Component;",
			at = @At(value = "STORE"), ordinal = 0
	)
	private Component aliventMessenger$giveColourAndSpeciesNameToEntityName(Component name) {
		if (name != null) {
			if (AliventMessengerConfig.speciesName)
				name = Component.translatable("commands.list.nameAndId", name, this.getTypeName());
			int[] colours = AliventColorUtil.VANILLA.get(this.getType());
			if (colours != null && AliventMessengerConfig.nameColour && name instanceof MutableComponent mutableName)
				mutableName.withStyle(style -> style.withColor(colours[0]).withShadowColor(colours[1] + 0x3F000000));
		}
		return name;
	}

	@ModifyExpressionValue(
			method = "getName()Lnet/minecraft/network/chat/Component;",
			at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/Entity;getTypeName()Lnet/minecraft/network/chat/Component;")
	)
	private Component aliventMessenger$giveColourToEntityDefaultName(Component name) {
		int[] colours = AliventColorUtil.VANILLA.get(this.getType());
		if (colours != null && AliventMessengerConfig.nameColour && name instanceof MutableComponent mutableName)
			mutableName.setStyle(name.getStyle().withColor(colours[0]).withShadowColor(colours[1] + 0x3F000000));
		return name;
	}
}
