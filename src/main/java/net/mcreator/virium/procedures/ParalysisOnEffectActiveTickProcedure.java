package net.mcreator.virium.procedures;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.entity.Entity;
import net.minecraft.commands.arguments.EntityAnchorArgument;

public class ParalysisOnEffectActiveTickProcedure {
	public static void execute(double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		entity.setDeltaMovement(new Vec3(0, 0, 0));
		entity.lookAt(EntityAnchorArgument.Anchor.EYES, new Vec3(x, (y - 1), z));
	}
}
