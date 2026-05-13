
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.virium.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.BlockItem;

import net.mcreator.virium.item.SamplerItem;
import net.mcreator.virium.item.MaskItem;
import net.mcreator.virium.item.HandMicroscopeItem;
import net.mcreator.virium.ViriumMod;

public class ViriumModItems {
	public static final DeferredRegister<Item> REGISTRY = DeferredRegister.create(ForgeRegistries.ITEMS, ViriumMod.MODID);
	public static final RegistryObject<Item> SAMPLER = REGISTRY.register("sampler", () -> new SamplerItem());
	public static final RegistryObject<Item> HAND_MICROSCOPE = REGISTRY.register("hand_microscope", () -> new HandMicroscopeItem());
	public static final RegistryObject<Item> MASK_HELMET = REGISTRY.register("mask_helmet", () -> new MaskItem.Helmet());
	public static final RegistryObject<Item> MICROSCOPE = block(ViriumModBlocks.MICROSCOPE);

	// Start of user code block custom items
	// End of user code block custom items
	private static RegistryObject<Item> block(RegistryObject<Block> block) {
		return REGISTRY.register(block.getId().getPath(), () -> new BlockItem(block.get(), new Item.Properties()));
	}
}
