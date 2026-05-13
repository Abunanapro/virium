
/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.virium.init;

import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.api.distmarker.Dist;

import net.minecraft.client.gui.screens.MenuScreens;

import net.mcreator.virium.client.gui.MicroscopehudScreen;
import net.mcreator.virium.client.gui.HandoscopeScreen;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ViriumModScreens {
	@SubscribeEvent
	public static void clientLoad(FMLClientSetupEvent event) {
		event.enqueueWork(() -> {
			MenuScreens.register(ViriumModMenus.HANDOSCOPE.get(), HandoscopeScreen::new);
			MenuScreens.register(ViriumModMenus.MICROSCOPEHUD.get(), MicroscopehudScreen::new);
		});
	}
}
