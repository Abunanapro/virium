package net.mcreator.virium.procedures;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.event.entity.living.LivingAttackEvent;

import net.minecraft.world.entity.Entity;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Mth;

import javax.annotation.Nullable;

import java.net.IDN;

@Mod.EventBusSubscriber
public class OnTouchProcedure {
	@SubscribeEvent
	public static void onEntityAttacked(LivingAttackEvent event) {
		if (event != null && event.getEntity() != null) {
			execute(event, event.getEntity(), event.getSource().getEntity());
		}
	}

	public static void execute(Entity entity, Entity sourceentity) {
		execute(null, entity, sourceentity);
	}

	private static void execute(@Nullable Event event, Entity entity, Entity sourceentity) {
		if (entity == null || sourceentity == null)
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
		if (entity.getPersistentData().getDouble("IDB") != 0) {
			IDN = entity.getPersistentData().getString("IDN");
			IDB = entity.getPersistentData().getDouble("IDB");
			IDS = entity.getPersistentData().getDouble("IDS");
			contagio = IDB % 8;
			temp = Math.floor(IDB / 8);
			transmision = temp % 50;
			if (contagio == 0) {
				if (sourceentity.getPersistentData().getDouble("IDB") == 0) {
					if (Mth.nextInt(RandomSource.create(), 0, 100) <= transmision * 2) {
						sourceentity.getPersistentData().putDouble("IDB", IDB);
						sourceentity.getPersistentData().putDouble("IDS", IDS);
						sourceentity.getPersistentData().putString("IDN", IDN);
					}
				}
			}
		} else if (sourceentity.getPersistentData().getDouble("IDB") != 0) {
			IDN = sourceentity.getPersistentData().getString("IDN");
			IDB = sourceentity.getPersistentData().getDouble("IDB");
			IDS = sourceentity.getPersistentData().getDouble("IDS");
			contagio = IDB % 8;
			temp = Math.floor(IDB / 8);
			transmision = temp % 50;
			if (contagio == 0) {
				if (entity.getPersistentData().getDouble("IDB") == 0) {
					if (Mth.nextInt(RandomSource.create(), 0, 100) <= transmision * 2) {
						entity.getPersistentData().putDouble("IDB", IDB);
						entity.getPersistentData().putDouble("IDS", IDS);
						entity.getPersistentData().putString("IDN", IDN);
					}
				}
			}
		}
	}
}
