
/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.virium.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;

import net.minecraft.world.effect.MobEffect;

import net.mcreator.virium.potion.ParalysisMobEffect;
import net.mcreator.virium.potion.MiopiaMobEffect;
import net.mcreator.virium.potion.LungFailureMobEffect;
import net.mcreator.virium.potion.InvertedVisionMobEffect;
import net.mcreator.virium.potion.IllMobEffect;
import net.mcreator.virium.potion.FlipVisionMobEffect;
import net.mcreator.virium.potion.DesaturatedMobEffect;
import net.mcreator.virium.potion.BitVisionMobEffect;
import net.mcreator.virium.potion.AsbestosisMobEffect;
import net.mcreator.virium.ViriumMod;

public class ViriumModMobEffects {
	public static final DeferredRegister<MobEffect> REGISTRY = DeferredRegister.create(ForgeRegistries.MOB_EFFECTS, ViriumMod.MODID);
	public static final RegistryObject<MobEffect> ILL = REGISTRY.register("ill", () -> new IllMobEffect());
	public static final RegistryObject<MobEffect> PARALYSIS = REGISTRY.register("paralysis", () -> new ParalysisMobEffect());
	public static final RegistryObject<MobEffect> LUNG_FAILURE = REGISTRY.register("lung_failure", () -> new LungFailureMobEffect());
	public static final RegistryObject<MobEffect> MIOPIA = REGISTRY.register("miopia", () -> new MiopiaMobEffect());
	public static final RegistryObject<MobEffect> INVERTED_VISION = REGISTRY.register("inverted_vision", () -> new InvertedVisionMobEffect());
	public static final RegistryObject<MobEffect> DESATURATED = REGISTRY.register("desaturated", () -> new DesaturatedMobEffect());
	public static final RegistryObject<MobEffect> BIT_VISION = REGISTRY.register("bit_vision", () -> new BitVisionMobEffect());
	public static final RegistryObject<MobEffect> FLIP_VISION = REGISTRY.register("flip_vision", () -> new FlipVisionMobEffect());
	public static final RegistryObject<MobEffect> ASBESTOSIS = REGISTRY.register("asbestosis", () -> new AsbestosisMobEffect());
}
