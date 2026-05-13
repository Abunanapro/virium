package net.mcreator.virium.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.Minecraft;

public class MiopiaEffectStartedappliedProcedure {
	public static void execute(LevelAccessor world) {
		if (world.isClientSide()) {
			if (Minecraft.getInstance().gameRenderer.currentEffect() != null) {
				Minecraft.getInstance().gameRenderer.loadEffect(new ResourceLocation("minecraft:shaders/post/blobs2.json"));
			}
		}
	}
}
