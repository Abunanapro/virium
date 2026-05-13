package net.mcreator.virium.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.Entity;
import net.minecraft.network.chat.Component;

import java.net.IDN;

public class PrintIllnessProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		double ID = 0;
		double contagio = 0;
		double transmision = 0;
		double temp = 0;
		double strenth = 0;
		double duration = 0;
		double s1 = 0;
		double s2 = 0;
		double s3 = 0;
		double s4 = 0;
		double IDB = 0;
		double IDS = 0;
		String IDN = "";
		IDN = entity.getPersistentData().getString("IDN");
		IDB = entity.getPersistentData().getDouble("IDB");
		IDS = entity.getPersistentData().getDouble("IDS");
		contagio = IDB % 8;
		temp = Math.floor(IDB / 8);
		transmision = temp % 50;
		temp = Math.floor(temp / 50);
		strenth = temp % 50;
		temp = Math.floor(temp / 50);
		duration = temp % 50;
		s1 = IDS % 43;
		temp = Math.floor(IDS / 43);
		s2 = temp % 43;
		temp = Math.floor(temp / 43);
		s3 = temp % 43;
		temp = Math.floor(temp / 43);
		s4 = temp % 43;
		if (!world.isClientSide() && world.getServer() != null)
			world.getServer().getPlayerList().broadcastSystemMessage(Component.literal((("NAME:" + IDN + " ") + "" + (contagio + "<-contagion type ") + (transmision + "<-transmision ") + (strenth + "<-strength ") + (duration + "<-duration ")
					+ (s1 + "<-s1 ") + (s2 + "<-s2 ") + (s3 + "<-s3 ") + (s4 + "<-s4 ") + (" IDB:" + IDB))), false);
	}
}
