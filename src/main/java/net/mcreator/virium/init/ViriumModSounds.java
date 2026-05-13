
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.virium.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.resources.ResourceLocation;

import net.mcreator.virium.ViriumMod;

public class ViriumModSounds {
	public static final DeferredRegister<SoundEvent> REGISTRY = DeferredRegister.create(ForgeRegistries.SOUND_EVENTS, ViriumMod.MODID);
	public static final RegistryObject<SoundEvent> COUGH = REGISTRY.register("cough", () -> SoundEvent.createVariableRangeEvent(new ResourceLocation("virium", "cough")));
	public static final RegistryObject<SoundEvent> SLIP = REGISTRY.register("slip", () -> SoundEvent.createVariableRangeEvent(new ResourceLocation("virium", "slip")));
}
