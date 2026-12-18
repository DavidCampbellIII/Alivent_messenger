package net.a11v1r15.aliventmessenger;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;

import java.util.*;

public class AliventColorUtil {
	public static HashMap<EntityType<?>, int[]> VANILLA = new HashMap<>();

	static {
		VANILLA.put(EntityTypes.PIG,                new int[]{0xF0A5A2, 0xDB635F});
		VANILLA.put(EntityTypes.CREEPER,            new int[]{0x0DA70B, 0x000000});
		VANILLA.put(EntityTypes.ZOMBIE,             new int[]{0x00AFAF, 0x799C65});
		VANILLA.put(EntityTypes.SKELETON,           new int[]{0xC1C1C1, 0x494949});
		VANILLA.put(EntityTypes.SPIDER,             new int[]{0x342D27, 0xA80E0E});
		VANILLA.put(EntityTypes.SHEEP,              new int[]{0xE7E7E7, 0xFFB5B5});
		VANILLA.put(EntityTypes.GIANT,              new int[]{0x00AFAF, 0x799C65}); // Same as Zombie
		VANILLA.put(EntityTypes.COW,                new int[]{0x443626, 0xA1A1A1});
		VANILLA.put(EntityTypes.SLIME,              new int[]{0x51A03E, 0x7EBF6E});
		VANILLA.put(EntityTypes.CHICKEN,            new int[]{0xA1A1A1, 0xFF0000});
		VANILLA.put(EntityTypes.GHAST,              new int[]{0xF9F9F9, 0xBCBCBC});
		VANILLA.put(EntityTypes.ZOMBIFIED_PIGLIN,   new int[]{0xEA9393, 0x4C7129});
		VANILLA.put(EntityTypes.SQUID,              new int[]{0x223B4D, 0x708899});
		VANILLA.put(EntityTypes.WOLF,               new int[]{0xD7D3D3, 0xCEAF96});
		VANILLA.put(EntityTypes.SILVERFISH,         new int[]{0x6E6E6E, 0x303030});
		VANILLA.put(EntityTypes.CAVE_SPIDER,        new int[]{0x0C40FE, 0xA80E0E});
		VANILLA.put(EntityTypes.ENDERMAN,           new int[]{0x161616, 0x000000});
		VANILLA.put(EntityTypes.BLAZE,              new int[]{0xF67F2F, 0xFFD98E});
		VANILLA.put(EntityTypes.MAGMA_CUBE,         new int[]{0x340000, 0xFCFC00});
		VANILLA.put(EntityTypes.MOOSHROOM,          new int[]{0xA00F10, 0xB7B7B7});
		VANILLA.put(EntityTypes.SNOW_GOLEM,         new int[]{0xD9F2F2, 0x81A4A4});
		VANILLA.put(EntityTypes.VILLAGER,           new int[]{0x563C33, 0xBD8B72});
		VANILLA.put(EntityTypes.ENDER_DRAGON,       new int[]{0x1C1C1C, 0xE079FA});
		VANILLA.put(EntityTypes.OCELOT,             new int[]{0xEFDE7D, 0x564434});
		VANILLA.put(EntityTypes.CAT,                new int[]{0xEFC88E, 0x957256});
		VANILLA.put(EntityTypes.IRON_GOLEM,         new int[]{0xDBCDC2, 0x74A332});
		VANILLA.put(EntityTypes.ZOMBIE_VILLAGER,    new int[]{0x563C33, 0x799C65});
		VANILLA.put(EntityTypes.WITHER,             new int[]{0x141414, 0x4D72A0});
		VANILLA.put(EntityTypes.WITHER_SKELETON,    new int[]{0x141414, 0x474D4D});
		VANILLA.put(EntityTypes.BAT,                new int[]{0x4C3E30, 0x0F0F0F});
		VANILLA.put(EntityTypes.WITCH,              new int[]{0x340000, 0x51A03E});
		VANILLA.put(EntityTypes.HORSE,              new int[]{0xC09E7D, 0xEEE500});
		VANILLA.put(EntityTypes.DONKEY,             new int[]{0x534539, 0x867566});
		VANILLA.put(EntityTypes.MULE,               new int[]{0x1B0200, 0x51331D});
		VANILLA.put(EntityTypes.SKELETON_HORSE,     new int[]{0x68684F, 0xE5E5D8});
		VANILLA.put(EntityTypes.ZOMBIE_HORSE,       new int[]{0x315234, 0x97C284});
		VANILLA.put(EntityTypes.ENDERMITE,          new int[]{0x161616, 0x6E6E6E});
		VANILLA.put(EntityTypes.GUARDIAN,           new int[]{0x5A8272, 0xF17D30});
		VANILLA.put(EntityTypes.ELDER_GUARDIAN,     new int[]{0xCECCBA, 0x747693});
		VANILLA.put(EntityTypes.RABBIT,             new int[]{0x995F40, 0x734831});
		VANILLA.put(EntityTypes.SHULKER,            new int[]{0x946794, 0x4D3852});
		VANILLA.put(EntityTypes.HUSK,               new int[]{0x797061, 0xE6CC94});
		VANILLA.put(EntityTypes.POLAR_BEAR,         new int[]{0xEEEEDE, 0xD5D6CD});
		VANILLA.put(EntityTypes.STRAY,              new int[]{0x617677, 0xDDEAEA});
		VANILLA.put(EntityTypes.LLAMA,              new int[]{0xC09E7D, 0x995F40});
		VANILLA.put(EntityTypes.VINDICATOR,         new int[]{0x959B9B, 0x275E61});
		VANILLA.put(EntityTypes.EVOKER,             new int[]{0x959B9B, 0x1E1C1A});
		VANILLA.put(EntityTypes.VEX,                new int[]{0x7A90A4, 0xE8EDF1});
		VANILLA.put(EntityTypes.PARROT,             new int[]{0x0DA70B, 0xFF0000});
		VANILLA.put(EntityTypes.ILLUSIONER,         new int[]{0x959B9B, 0x135893}); // Same primary as Evoker and Vindicator, plus it's cloth colour
		VANILLA.put(EntityTypes.PHANTOM,            new int[]{0x43518A, 0x88FF00});
		VANILLA.put(EntityTypes.TURTLE,             new int[]{0xE7E7E7, 0x00AFAF});
		VANILLA.put(EntityTypes.COD,                new int[]{0xC1A76A, 0xE5C48B});
		VANILLA.put(EntityTypes.SALMON,             new int[]{0xA00F10, 0x0E8474});
		VANILLA.put(EntityTypes.PUFFERFISH,         new int[]{0xF6B201, 0x37C3F2});
		VANILLA.put(EntityTypes.TROPICAL_FISH,      new int[]{0xEF6915, 0xFFF9EF});
		VANILLA.put(EntityTypes.DROWNED,            new int[]{0x8FF1D7, 0x799C65});
		VANILLA.put(EntityTypes.DOLPHIN,            new int[]{0x223B4D, 0xF9F9F9});
		VANILLA.put(EntityTypes.PANDA,              new int[]{0xE7E7E7, 0x1B1B22});
		VANILLA.put(EntityTypes.PILLAGER,           new int[]{0x959B9B, 0x532F36}); // Inverted the order to align with Evoker and Vindicator
		VANILLA.put(EntityTypes.RAVAGER,            new int[]{0x757470, 0x5B5049});
		VANILLA.put(EntityTypes.TRADER_LLAMA,       new int[]{0xEAA430, 0x456296});
		VANILLA.put(EntityTypes.WANDERING_TRADER,   new int[]{0x456296, 0xEAA430});
		VANILLA.put(EntityTypes.FOX,                new int[]{0xD5B69F, 0xCC6920});
		VANILLA.put(EntityTypes.BEE,                new int[]{0xEDC343, 0x43241B});
		VANILLA.put(EntityTypes.HOGLIN,             new int[]{0xC66E55, 0x5F6464});
		VANILLA.put(EntityTypes.PIGLIN,             new int[]{0x995F40, 0xF9F3A4});
		VANILLA.put(EntityTypes.STRIDER,            new int[]{0x9C3436, 0x4D494D});
		VANILLA.put(EntityTypes.ZOGLIN,             new int[]{0xC66E55, 0xE6E6E6});
		VANILLA.put(EntityTypes.PIGLIN_BRUTE,       new int[]{0x592A10, 0xF9F3A4});
		VANILLA.put(EntityTypes.AXOLOTL,            new int[]{0xFBC1E3, 0xA62D74});
		VANILLA.put(EntityTypes.GLOW_SQUID,         new int[]{0x095656, 0x85F1BC});
		VANILLA.put(EntityTypes.GOAT,               new int[]{0xA5947C, 0x55493E});
		VANILLA.put(EntityTypes.WARDEN,             new int[]{0x0F4649, 0x39D6E0});
		VANILLA.put(EntityTypes.FROG,               new int[]{0xD07444, 0xFFC77C});
		VANILLA.put(EntityTypes.TADPOLE,            new int[]{0x6D533D, 0x160A00});
		VANILLA.put(EntityTypes.ALLAY,              new int[]{0x00DAFF, 0x00ADFF});
		VANILLA.put(EntityTypes.CAMEL,              new int[]{0xFCC369, 0xCB9337});
		VANILLA.put(EntityTypes.SNIFFER,            new int[]{0x871E09, 0x25AB70});
		VANILLA.put(EntityTypes.BREEZE,             new int[]{0xAF94DF, 0x9166DF});
		VANILLA.put(EntityTypes.ARMADILLO,          new int[]{0xAD716D, 0x824848});
		VANILLA.put(EntityTypes.BOGGED,             new int[]{0x8A9C72, 0x314D1B});
		VANILLA.put(EntityTypes.CREAKING,           new int[]{0x5F5F5F, 0xFC7812});
		VANILLA.put(EntityTypes.HAPPY_GHAST,        new int[]{0xF9F9F9, 0xE69387}); // Same primary as the Ghast plus the colour from the Ghastling inside flesh
		VANILLA.put(EntityTypes.COPPER_GOLEM,       new int[]{0xE3826C, 0xFFA851}); // Copper "skin" and eyes
	}
}