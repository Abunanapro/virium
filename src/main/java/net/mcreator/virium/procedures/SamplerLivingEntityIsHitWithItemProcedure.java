package net.mcreator.virium.procedures;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.Entity;
import net.minecraft.network.chat.Component;

import java.net.IDN;

public class SamplerLivingEntityIsHitWithItemProcedure {
	public static void execute(Entity entity, ItemStack itemstack) {
		if (entity == null)
			return;
		String IDN = "";
		double IDB = 0;
		double IDS = 0;
		if (!(itemstack.getDisplayName().getString()).equals("Sampler")) {
			IDN = entity.getPersistentData().getString("IDN");
			IDB = entity.getPersistentData().getDouble("IDB");
			IDS = entity.getPersistentData().getDouble("IDS");
			itemstack.getOrCreateTag().putDouble("IDB", IDB);
			itemstack.getOrCreateTag().putDouble("IDS", IDS);
			itemstack.getOrCreateTag().putString("IDN", IDN);
			itemstack.setHoverName(Component.literal("Sampled"));
		}
	}
}
