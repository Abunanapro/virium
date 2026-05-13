package net.mcreator.virium.procedures;

import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.event.entity.player.BonemealEvent;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.Entity;
import net.minecraft.sounds.SoundSource;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.BlockPos;

import javax.annotation.Nullable;

import java.net.IDN;

@Mod.EventBusSubscriber
public class OnBonemealProcedure {
	@SubscribeEvent
	public static void onBonemeal(BonemealEvent event) {
		execute(event, event.getLevel(), event.getPos().getX(), event.getPos().getY(), event.getPos().getZ(), event.getEntity());
	}

	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		execute(null, world, x, y, z, entity);
	}

	private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z, Entity entity) {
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
			tempS = 18;
			if (tempS == s1 || tempS == s2 || tempS == s3 || tempS == s4) {
				if (world instanceof Level _level && !_level.isClientSide())
					_level.explode(null, x, y, z, 2, Level.ExplosionInteraction.BLOCK);
				if (world instanceof Level _level) {
					if (!_level.isClientSide()) {
						_level.playSound(null, BlockPos.containing(x, y, z), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("virium:cough")), SoundSource.NEUTRAL, 1, 1);
					} else {
						_level.playLocalSound(x, y, z, ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("virium:cough")), SoundSource.NEUTRAL, 1, 1, false);
					}
				}
			}
		}
	}
}
