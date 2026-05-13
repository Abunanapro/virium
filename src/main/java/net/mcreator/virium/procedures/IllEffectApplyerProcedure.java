package net.mcreator.virium.procedures;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.event.entity.living.LivingEvent;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffectInstance;

import net.mcreator.virium.network.ViriumModVariables;
import net.mcreator.virium.init.ViriumModMobEffects;

import javax.annotation.Nullable;

import java.net.IDN;

@Mod.EventBusSubscriber
public class IllEffectApplyerProcedure {
	@SubscribeEvent
	public static void onEntityTick(LivingEvent.LivingTickEvent event) {
		execute(event, event.getEntity().level(), event.getEntity());
	}

	public static void execute(LevelAccessor world, Entity entity) {
		execute(null, world, entity);
	}

	private static void execute(@Nullable Event event, LevelAccessor world, Entity entity) {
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
		if (!(entity instanceof LivingEntity _livEnt0 && _livEnt0.hasEffect(ViriumModMobEffects.ILL.get()))) {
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
			if (IDB != 0 && IDB != ViriumModVariables.MapVariables.get(world).LastVirus) {
				if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
					_entity.addEffect(new MobEffectInstance(ViriumModMobEffects.ILL.get(), (int) ((duration / 49) * 18000 + 600), 0, true, false));
			} else if (IDB == ViriumModVariables.MapVariables.get(world).LastVirus) {
				entity.getPersistentData().putDouble("IDB", 0);
				entity.getPersistentData().putDouble("IDS", 0);
				entity.getPersistentData().putString("IDN", "");
			}
		}
	}
}
