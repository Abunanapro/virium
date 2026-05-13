
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.virium.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;

import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.Block;

import net.mcreator.virium.block.entity.MicroscopeBlockEntity;
import net.mcreator.virium.ViriumMod;

public class ViriumModBlockEntities {
	public static final DeferredRegister<BlockEntityType<?>> REGISTRY = DeferredRegister.create(ForgeRegistries.BLOCK_ENTITY_TYPES, ViriumMod.MODID);
	public static final RegistryObject<BlockEntityType<?>> MICROSCOPE = register("microscope", ViriumModBlocks.MICROSCOPE, MicroscopeBlockEntity::new);

	// Start of user code block custom block entities
	// End of user code block custom block entities
	private static RegistryObject<BlockEntityType<?>> register(String registryname, RegistryObject<Block> block, BlockEntityType.BlockEntitySupplier<?> supplier) {
		return REGISTRY.register(registryname, () -> BlockEntityType.Builder.of(supplier, block.get()).build(null));
	}
}
