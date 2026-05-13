
/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.virium.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.common.extensions.IForgeMenuType;

import net.minecraft.world.inventory.MenuType;

import net.mcreator.virium.world.inventory.MicroscopehudMenu;
import net.mcreator.virium.world.inventory.HandoscopeMenu;
import net.mcreator.virium.ViriumMod;

public class ViriumModMenus {
	public static final DeferredRegister<MenuType<?>> REGISTRY = DeferredRegister.create(ForgeRegistries.MENU_TYPES, ViriumMod.MODID);
	public static final RegistryObject<MenuType<HandoscopeMenu>> HANDOSCOPE = REGISTRY.register("handoscope", () -> IForgeMenuType.create(HandoscopeMenu::new));
	public static final RegistryObject<MenuType<MicroscopehudMenu>> MICROSCOPEHUD = REGISTRY.register("microscopehud", () -> IForgeMenuType.create(MicroscopehudMenu::new));
}
