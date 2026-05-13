package net.mcreator.virium.procedures;

import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.Entity;
import net.minecraft.network.chat.Component;
import net.minecraft.core.BlockPos;

import java.net.IDN;

public class SamplerRightclickedOnBlockProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity, ItemStack itemstack) {
		if (entity == null)
			return;
		String IDN = "";
		double IDB = 0;
		double IDS = 0;
		if (!(itemstack.getDisplayName().getString()).equals("Sampler")) {
			if (!entity.isShiftKeyDown()) {
				IDN = new Object() {
					public String getValue(LevelAccessor world, BlockPos pos, String tag) {
						BlockEntity blockEntity = world.getBlockEntity(pos);
						if (blockEntity != null)
							return blockEntity.getPersistentData().getString(tag);
						return "";
					}
				}.getValue(world, BlockPos.containing(x, y, z), "IDN");
				IDB = new Object() {
					public double getValue(LevelAccessor world, BlockPos pos, String tag) {
						BlockEntity blockEntity = world.getBlockEntity(pos);
						if (blockEntity != null)
							return blockEntity.getPersistentData().getDouble(tag);
						return -1;
					}
				}.getValue(world, BlockPos.containing(x, y, z), "IDB");
				IDS = new Object() {
					public double getValue(LevelAccessor world, BlockPos pos, String tag) {
						BlockEntity blockEntity = world.getBlockEntity(pos);
						if (blockEntity != null)
							return blockEntity.getPersistentData().getDouble(tag);
						return -1;
					}
				}.getValue(world, BlockPos.containing(x, y, z), "IDS");
				itemstack.getOrCreateTag().putDouble("IDB", IDB);
				itemstack.getOrCreateTag().putDouble("IDS", IDS);
				itemstack.getOrCreateTag().putString("IDN", IDN);
				itemstack.setHoverName(Component.literal("Sampled"));
			} else {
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
}
