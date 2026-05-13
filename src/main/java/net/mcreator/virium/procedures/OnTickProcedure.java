package net.mcreator.virium.procedures;

import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.event.entity.living.LivingEvent;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.Entity;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Mth;
import net.minecraft.sounds.SoundSource;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.chat.Component;
import net.minecraft.core.BlockPos;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.CommandSource;

import net.mcreator.virium.init.ViriumModItems;

import javax.annotation.Nullable;

import java.util.List;
import java.util.Comparator;

import java.net.IDN;

@Mod.EventBusSubscriber
public class OnTickProcedure {
	@SubscribeEvent
	public static void onEntityTick(LivingEvent.LivingTickEvent event) {
		execute(event, event.getEntity().level(), event.getEntity().getX(), event.getEntity().getY(), event.getEntity().getZ(), event.getEntity());
	}

	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		execute(null, world, x, y, z, entity);
	}

	private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z, Entity entity) {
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
		if (Mth.nextInt(RandomSource.create(), 1, 100) == 1) {
			if (entity.getPersistentData().getDouble("IDB") != 0) {
				IDN = entity.getPersistentData().getString("IDN");
				IDB = entity.getPersistentData().getDouble("IDB");
				IDS = entity.getPersistentData().getDouble("IDS");
				contagio = IDB % 8;
				temp = Math.floor(IDB / 8);
				transmision = temp % 50;
				if (contagio == 1) {
					{
						final Vec3 _center = new Vec3(x, y, z);
						List<Entity> _entfound = world.getEntitiesOfClass(Entity.class, new AABB(_center, _center).inflate(8 / 2d), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_center))).toList();
						for (Entity entityiterator : _entfound) {
							if (entityiterator.getPersistentData().getDouble("IDB") == 0
									&& !((entityiterator instanceof LivingEntity _entGetArmor ? _entGetArmor.getItemBySlot(EquipmentSlot.HEAD) : ItemStack.EMPTY).getItem() == ViriumModItems.MASK_HELMET.get())) {
								if (Mth.nextInt(RandomSource.create(), 0, 100) <= transmision * 2) {
									entityiterator.getPersistentData().putDouble("IDB", IDB);
									entityiterator.getPersistentData().putDouble("IDS", IDS);
									entityiterator.getPersistentData().putString("IDN", IDN);
								}
							}
						}
					}
				}
			}
		}
		if (Mth.nextInt(RandomSource.create(), 1, 100) == 1) {
			if (entity.getPersistentData().getDouble("IDB") != 0) {
				IDN = entity.getPersistentData().getString("IDN");
				IDB = entity.getPersistentData().getDouble("IDB");
				IDS = entity.getPersistentData().getDouble("IDS");
				contagio = IDB % 8;
				temp = Math.floor(IDB / 8);
				transmision = temp % 50;
				if (contagio == 5) {
					if (entity.isInWater() || entity.isInWaterRainOrBubble()) {
						{
							final Vec3 _center = new Vec3(x, y, z);
							List<Entity> _entfound = world.getEntitiesOfClass(Entity.class, new AABB(_center, _center).inflate(8 / 2d), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_center))).toList();
							for (Entity entityiterator : _entfound) {
								if (!((entityiterator instanceof LivingEntity _entGetArmor ? _entGetArmor.getItemBySlot(EquipmentSlot.HEAD) : ItemStack.EMPTY).getItem() == ViriumModItems.MASK_HELMET.get())
										&& entityiterator.getPersistentData().getDouble("IDB") == 0) {
									if (entityiterator.isInWater() || entityiterator.isInWaterRainOrBubble()) {
										if (Mth.nextInt(RandomSource.create(), 0, 100) <= transmision * 2) {
											entityiterator.getPersistentData().putDouble("IDB", IDB);
											entityiterator.getPersistentData().putDouble("IDS", IDS);
											entityiterator.getPersistentData().putString("IDN", IDN);
										}
									}
								}
							}
						}
					}
				}
			}
		}
		if (Mth.nextInt(RandomSource.create(), 1, 400) == 1) {
			if (entity.getPersistentData().getDouble("IDB") != 0) {
				IDN = entity.getPersistentData().getString("IDN");
				IDB = entity.getPersistentData().getDouble("IDB");
				IDS = entity.getPersistentData().getDouble("IDS");
				contagio = IDB % 8;
				temp = Math.floor(IDB / 8);
				transmision = temp % 50;
				if (contagio == 4) {
					if (world instanceof Level _level) {
						if (!_level.isClientSide()) {
							_level.playSound(null, BlockPos.containing(x, y, z), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("virium:cough")), SoundSource.NEUTRAL, (float) Mth.nextDouble(RandomSource.create(), 0.5, 1),
									(float) Mth.nextDouble(RandomSource.create(), 0.5, 1));
						} else {
							_level.playLocalSound(x, y, z, ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("virium:cough")), SoundSource.NEUTRAL, (float) Mth.nextDouble(RandomSource.create(), 0.5, 1),
									(float) Mth.nextDouble(RandomSource.create(), 0.5, 1), false);
						}
					}
					if (world instanceof ServerLevel _level)
						_level.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, 4, "", Component.literal(""), _level.getServer(), null).withSuppressedOutput(),
								"/particle snowflake ~ ~1.5 ~ 0.2 0 0.2 0 30");
					{
						final Vec3 _center = new Vec3(x, y, z);
						List<Entity> _entfound = world.getEntitiesOfClass(Entity.class, new AABB(_center, _center).inflate(4 / 2d), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_center))).toList();
						for (Entity entityiterator : _entfound) {
							if (entityiterator.getPersistentData().getDouble("IDB") == 0) {
								if (Mth.nextInt(RandomSource.create(), 0, 100) <= transmision * 2) {
									entityiterator.getPersistentData().putDouble("IDB", IDB);
									entityiterator.getPersistentData().putDouble("IDS", IDS);
									entityiterator.getPersistentData().putString("IDN", IDN);
								}
							}
						}
					}
				}
			}
		}
	}
}
