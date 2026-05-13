package net.mcreator.virium.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.client.Minecraft;

public class MiopiaEffectExpiresProcedure {
	public static void execute(LevelAccessor world) {
		if (world.isClientSide()) {
			if (Minecraft.getInstance().gameRenderer.currentEffect() != null) {
				Minecraft.getInstance().gameRenderer.shutdownEffect();
			}
		}
	}
}
