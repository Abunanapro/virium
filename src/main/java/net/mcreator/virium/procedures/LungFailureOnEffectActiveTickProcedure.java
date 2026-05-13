package net.mcreator.virium.procedures;

import net.minecraft.world.entity.Entity;

public class LungFailureOnEffectActiveTickProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		entity.setAirSupply(0);
	}
}
