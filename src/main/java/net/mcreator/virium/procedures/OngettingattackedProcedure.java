package net.mcreator.virium.procedures;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.event.entity.living.LivingHurtEvent;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.damagesource.DamageSource;

import javax.annotation.Nullable;

import java.net.IDN;

@Mod.EventBusSubscriber
public class OngettingattackedProcedure {
	@SubscribeEvent
	public static void onEntityAttacked(LivingHurtEvent event) {
		if (event != null && event.getEntity() != null) {
			execute(event, event.getEntity().level(), event.getSource(), event.getEntity(), event.getAmount());
		}
	}

	public static void execute(LevelAccessor world, DamageSource damagesource, Entity entity, double amount) {
		execute(null, world, damagesource, entity, amount);
	}

	private static void execute(@Nullable Event event, LevelAccessor world, DamageSource damagesource, Entity entity, double amount) {
		if (damagesource == null || entity == null)
			return;
		String IDN = "";
		double IDB = 0;
		double IDS = 0;
		double duration = 0;
		double s3 = 0;
		double s4 = 0;
		double temp = 0;
		double contagio = 0;
		double transmision = 0;
		double strenth = 0;
		double s1 = 0;
		double s2 = 0;
		double tempS = 0;
		double newDamage = 0;
		double oldDamage = 0;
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
			tempS = 3;
			if (tempS == s1 || tempS == s2 || tempS == s3 || tempS == s4) {
				if (damagesource.is(DamageTypes.EXPLOSION)) {
					oldDamage = amount;
					newDamage = amount - amount;
					((LivingHurtEvent) event).setAmount((float) newDamage);
				}
				if (!damagesource.is(DamageTypes.EXPLOSION)) {
					if (world instanceof Level _level && !_level.isClientSide())
						_level.explode(null, (entity.getX()), (entity.getY()), (entity.getZ()), 3, Level.ExplosionInteraction.NONE);
				}
			}
		}
	}
}
