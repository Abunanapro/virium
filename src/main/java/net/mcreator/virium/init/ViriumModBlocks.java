
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.virium.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;

import net.minecraft.world.level.block.Block;

import net.mcreator.virium.block.MicroscopeBlock;
import net.mcreator.virium.ViriumMod;

public class ViriumModBlocks {
	public static final DeferredRegister<Block> REGISTRY = DeferredRegister.create(ForgeRegistries.BLOCKS, ViriumMod.MODID);
	public static final RegistryObject<Block> MICROSCOPE = REGISTRY.register("microscope", () -> new MicroscopeBlock());
	// Start of user code block custom blocks
	// End of user code block custom blocks
}
