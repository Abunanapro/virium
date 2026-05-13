package net.mcreator.virium.procedures;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.event.entity.living.LivingFallEvent;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.entity.Entity;

import javax.annotation.Nullable;

import java.net.IDN;

@Mod.EventBusSubscriber
public class OnFallProcedure {
	@SubscribeEvent
	public static void onEntityFall(LivingFallEvent event) {
		if (event != null && event.getEntity() != null) {
			execute(event, event.getEntity());
		}
	}

	public static void execute(Entity entity) {
		execute(null, entity);
	}

	private static void execute(@Nullable Event event, Entity entity) {
		if (entity == null)
			return;
		String IDN = "";
		double s3 = 0;
		double s4 = 0;
		double temp = 0;
		double IDB = 0;
		double tempS = 0;
		double duration = 0;
		double contagio = 0;
		double transmision = 0;
		double newDamage = 0;
		double IDS = 0;
		double strenth = 0;
		double oldDamage = 0;
		double s1 = 0;
		double s2 = 0;
		if (entity.getPersistentData().getDouble("IDB") != 0) {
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
			tempS = 23;
			if (tempS == s1 || tempS == s2 || tempS == s3 || tempS == s4) {
				entity.setDeltaMovement(new Vec3(0, 1, 0));
			}
		}
	}
}
