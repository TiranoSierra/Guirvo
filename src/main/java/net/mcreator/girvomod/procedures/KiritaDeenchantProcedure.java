package net.mcreator.girvomod.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.ItemStack;
import net.minecraft.core.registries.Registries;

import net.mcreator.girvomod.init.GirvoModModItems;

public class KiritaDeenchantProcedure {
	public static void execute(LevelAccessor world) {
		if (new ItemStack(GirvoModModItems.KIRITE_SWORD.get()).isEnchanted()) {
			EnchantmentHelper.updateEnchantments(new ItemStack(GirvoModModItems.KIRITE_SWORD.get()),
					mutableEnchantments -> mutableEnchantments.removeIf(enchantment -> enchantment.is(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.AQUA_AFFINITY))));
			EnchantmentHelper.updateEnchantments(new ItemStack(GirvoModModItems.KIRITE_SWORD.get()),
					mutableEnchantments -> mutableEnchantments.removeIf(enchantment -> enchantment.is(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.BANE_OF_ARTHROPODS))));
			EnchantmentHelper.updateEnchantments(new ItemStack(GirvoModModItems.KIRITE_SWORD.get()),
					mutableEnchantments -> mutableEnchantments.removeIf(enchantment -> enchantment.is(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.BINDING_CURSE))));
			EnchantmentHelper.updateEnchantments(new ItemStack(GirvoModModItems.KIRITE_SWORD.get()),
					mutableEnchantments -> mutableEnchantments.removeIf(enchantment -> enchantment.is(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.BLAST_PROTECTION))));
			EnchantmentHelper.updateEnchantments(new ItemStack(GirvoModModItems.KIRITE_SWORD.get()),
					mutableEnchantments -> mutableEnchantments.removeIf(enchantment -> enchantment.is(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.BREACH))));
			EnchantmentHelper.updateEnchantments(new ItemStack(GirvoModModItems.KIRITE_SWORD.get()),
					mutableEnchantments -> mutableEnchantments.removeIf(enchantment -> enchantment.is(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.CHANNELING))));
			EnchantmentHelper.updateEnchantments(new ItemStack(GirvoModModItems.KIRITE_SWORD.get()),
					mutableEnchantments -> mutableEnchantments.removeIf(enchantment -> enchantment.is(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.DENSITY))));
			EnchantmentHelper.updateEnchantments(new ItemStack(GirvoModModItems.KIRITE_SWORD.get()),
					mutableEnchantments -> mutableEnchantments.removeIf(enchantment -> enchantment.is(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.DEPTH_STRIDER))));
			EnchantmentHelper.updateEnchantments(new ItemStack(GirvoModModItems.KIRITE_SWORD.get()),
					mutableEnchantments -> mutableEnchantments.removeIf(enchantment -> enchantment.is(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.EFFICIENCY))));
			EnchantmentHelper.updateEnchantments(new ItemStack(GirvoModModItems.KIRITE_SWORD.get()),
					mutableEnchantments -> mutableEnchantments.removeIf(enchantment -> enchantment.is(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.FEATHER_FALLING))));
			EnchantmentHelper.updateEnchantments(new ItemStack(GirvoModModItems.KIRITE_SWORD.get()),
					mutableEnchantments -> mutableEnchantments.removeIf(enchantment -> enchantment.is(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.FIRE_ASPECT))));
			EnchantmentHelper.updateEnchantments(new ItemStack(GirvoModModItems.KIRITE_SWORD.get()),
					mutableEnchantments -> mutableEnchantments.removeIf(enchantment -> enchantment.is(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.FIRE_PROTECTION))));
			EnchantmentHelper.updateEnchantments(new ItemStack(GirvoModModItems.KIRITE_SWORD.get()),
					mutableEnchantments -> mutableEnchantments.removeIf(enchantment -> enchantment.is(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.FLAME))));
			EnchantmentHelper.updateEnchantments(new ItemStack(GirvoModModItems.KIRITE_SWORD.get()),
					mutableEnchantments -> mutableEnchantments.removeIf(enchantment -> enchantment.is(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.FORTUNE))));
			EnchantmentHelper.updateEnchantments(new ItemStack(GirvoModModItems.KIRITE_SWORD.get()),
					mutableEnchantments -> mutableEnchantments.removeIf(enchantment -> enchantment.is(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.FROST_WALKER))));
			EnchantmentHelper.updateEnchantments(new ItemStack(GirvoModModItems.KIRITE_SWORD.get()),
					mutableEnchantments -> mutableEnchantments.removeIf(enchantment -> enchantment.is(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.IMPALING))));
			EnchantmentHelper.updateEnchantments(new ItemStack(GirvoModModItems.KIRITE_SWORD.get()),
					mutableEnchantments -> mutableEnchantments.removeIf(enchantment -> enchantment.is(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.INFINITY))));
			EnchantmentHelper.updateEnchantments(new ItemStack(GirvoModModItems.KIRITE_SWORD.get()),
					mutableEnchantments -> mutableEnchantments.removeIf(enchantment -> enchantment.is(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.KNOCKBACK))));
			EnchantmentHelper.updateEnchantments(new ItemStack(GirvoModModItems.KIRITE_SWORD.get()),
					mutableEnchantments -> mutableEnchantments.removeIf(enchantment -> enchantment.is(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.LOOTING))));
			EnchantmentHelper.updateEnchantments(new ItemStack(GirvoModModItems.KIRITE_SWORD.get()),
					mutableEnchantments -> mutableEnchantments.removeIf(enchantment -> enchantment.is(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.LOYALTY))));
			EnchantmentHelper.updateEnchantments(new ItemStack(GirvoModModItems.KIRITE_SWORD.get()),
					mutableEnchantments -> mutableEnchantments.removeIf(enchantment -> enchantment.is(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.LUCK_OF_THE_SEA))));
			EnchantmentHelper.updateEnchantments(new ItemStack(GirvoModModItems.KIRITE_SWORD.get()),
					mutableEnchantments -> mutableEnchantments.removeIf(enchantment -> enchantment.is(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.LURE))));
			EnchantmentHelper.updateEnchantments(new ItemStack(GirvoModModItems.KIRITE_SWORD.get()),
					mutableEnchantments -> mutableEnchantments.removeIf(enchantment -> enchantment.is(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.MENDING))));
			EnchantmentHelper.updateEnchantments(new ItemStack(GirvoModModItems.KIRITE_SWORD.get()),
					mutableEnchantments -> mutableEnchantments.removeIf(enchantment -> enchantment.is(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.MULTISHOT))));
			EnchantmentHelper.updateEnchantments(new ItemStack(GirvoModModItems.KIRITE_SWORD.get()),
					mutableEnchantments -> mutableEnchantments.removeIf(enchantment -> enchantment.is(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.PIERCING))));
			EnchantmentHelper.updateEnchantments(new ItemStack(GirvoModModItems.KIRITE_SWORD.get()),
					mutableEnchantments -> mutableEnchantments.removeIf(enchantment -> enchantment.is(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.POWER))));
			EnchantmentHelper.updateEnchantments(new ItemStack(GirvoModModItems.KIRITE_SWORD.get()),
					mutableEnchantments -> mutableEnchantments.removeIf(enchantment -> enchantment.is(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.PROJECTILE_PROTECTION))));
			EnchantmentHelper.updateEnchantments(new ItemStack(GirvoModModItems.KIRITE_SWORD.get()),
					mutableEnchantments -> mutableEnchantments.removeIf(enchantment -> enchantment.is(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.PROTECTION))));
			EnchantmentHelper.updateEnchantments(new ItemStack(GirvoModModItems.KIRITE_SWORD.get()),
					mutableEnchantments -> mutableEnchantments.removeIf(enchantment -> enchantment.is(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.PUNCH))));
			EnchantmentHelper.updateEnchantments(new ItemStack(GirvoModModItems.KIRITE_SWORD.get()),
					mutableEnchantments -> mutableEnchantments.removeIf(enchantment -> enchantment.is(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.QUICK_CHARGE))));
			EnchantmentHelper.updateEnchantments(new ItemStack(GirvoModModItems.KIRITE_SWORD.get()),
					mutableEnchantments -> mutableEnchantments.removeIf(enchantment -> enchantment.is(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.RESPIRATION))));
			EnchantmentHelper.updateEnchantments(new ItemStack(GirvoModModItems.KIRITE_SWORD.get()),
					mutableEnchantments -> mutableEnchantments.removeIf(enchantment -> enchantment.is(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.RIPTIDE))));
			EnchantmentHelper.updateEnchantments(new ItemStack(GirvoModModItems.KIRITE_SWORD.get()),
					mutableEnchantments -> mutableEnchantments.removeIf(enchantment -> enchantment.is(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.SHARPNESS))));
			EnchantmentHelper.updateEnchantments(new ItemStack(GirvoModModItems.KIRITE_SWORD.get()),
					mutableEnchantments -> mutableEnchantments.removeIf(enchantment -> enchantment.is(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.SILK_TOUCH))));
			EnchantmentHelper.updateEnchantments(new ItemStack(GirvoModModItems.KIRITE_SWORD.get()),
					mutableEnchantments -> mutableEnchantments.removeIf(enchantment -> enchantment.is(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.SMITE))));
			EnchantmentHelper.updateEnchantments(new ItemStack(GirvoModModItems.KIRITE_SWORD.get()),
					mutableEnchantments -> mutableEnchantments.removeIf(enchantment -> enchantment.is(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.SOUL_SPEED))));
			EnchantmentHelper.updateEnchantments(new ItemStack(GirvoModModItems.KIRITE_SWORD.get()),
					mutableEnchantments -> mutableEnchantments.removeIf(enchantment -> enchantment.is(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.SWEEPING_EDGE))));
			EnchantmentHelper.updateEnchantments(new ItemStack(GirvoModModItems.KIRITE_SWORD.get()),
					mutableEnchantments -> mutableEnchantments.removeIf(enchantment -> enchantment.is(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.SWIFT_SNEAK))));
			EnchantmentHelper.updateEnchantments(new ItemStack(GirvoModModItems.KIRITE_SWORD.get()),
					mutableEnchantments -> mutableEnchantments.removeIf(enchantment -> enchantment.is(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.THORNS))));
			EnchantmentHelper.updateEnchantments(new ItemStack(GirvoModModItems.KIRITE_SWORD.get()),
					mutableEnchantments -> mutableEnchantments.removeIf(enchantment -> enchantment.is(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.UNBREAKING))));
			EnchantmentHelper.updateEnchantments(new ItemStack(GirvoModModItems.KIRITE_SWORD.get()),
					mutableEnchantments -> mutableEnchantments.removeIf(enchantment -> enchantment.is(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.VANISHING_CURSE))));
			EnchantmentHelper.updateEnchantments(new ItemStack(GirvoModModItems.KIRITE_SWORD.get()),
					mutableEnchantments -> mutableEnchantments.removeIf(enchantment -> enchantment.is(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.WIND_BURST))));
		}
	}
}