package net.mcreator.virium.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.Entity;

import net.mcreator.virium.network.ViriumModVariables;

import java.net.IDN;

public class IllEffectExpiresProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		String IDN = "";
		double duration = 0;
		double s3 = 0;
		double s4 = 0;
		double temp = 0;
		double contagio = 0;
		double IDB = 0;
		double transmision = 0;
		double IDS = 0;
		double strenth = 0;
		double s1 = 0;
		double s2 = 0;
		IDN = entity.getPersistentData().getString("IDN");
		IDB = entity.getPersistentData().getDouble("IDB");
		IDS = entity.getPersistentData().getDouble("IDS");
		ViriumModVariables.MapVariables.get(world).LastVirus = entity.getPersistentData().getDouble("IDB");
		ViriumModVariables.MapVariables.get(world).syncData(world);
		entity.getPersistentData().putDouble("LIDB", (entity.getPersistentData().getDouble("IDB")));
		entity.getPersistentData().putDouble("LIDS", (entity.getPersistentData().getDouble("IDS")));
		entity.getPersistentData().putString("LIDN", (entity.getPersistentData().getString("IDN")));
		entity.getPersistentData().putDouble("IDB", 0);
		entity.getPersistentData().putDouble("IDS", 0);
		entity.getPersistentData().putString("IDN", "");
	}
}
