package net.mcreator.virium.procedures;

import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.event.entity.living.LivingEvent;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.InteractionHand;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Mth;
import net.minecraft.sounds.SoundSource;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.BlockPos;
import net.minecraft.commands.arguments.EntityAnchorArgument;

import net.mcreator.virium.init.ViriumModMobEffects;

import javax.annotation.Nullable;

import java.util.List;
import java.util.Comparator;

import java.net.IDN;

@Mod.EventBusSubscriber
public class OnTickSthyProcedure {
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
		double tempx = 0;
		double tempy = 0;
		double tempz = 0;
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
			if (0 == s1 || 0 == s2 || 0 == s3 || 0 == s4) {
				if (Math.random() < (strenth * 2) / ((float) 10000)) {
					if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
						_entity.addEffect(new MobEffectInstance(ViriumModMobEffects.PARALYSIS.get(), (int) Math.round(strenth / 2), 0));
				}
			}
			tempS = 1;
			if (tempS == s1 || tempS == s2 || tempS == s3 || tempS == s4) {
				if (Math.random() < (strenth * 4) / ((float) 10000)) {
					entity.setDeltaMovement(new Vec3(0, 0.5, 0));
				}
			}
			tempS = 2;
			if (tempS == s1 || tempS == s2 || tempS == s3 || tempS == s4) {
				if (Math.random() < (strenth * 2) / ((float) 10000)) {
					if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
						_entity.addEffect(new MobEffectInstance(ViriumModMobEffects.LUNG_FAILURE.get(), (int) Math.round(strenth * 1.2), 0));
				}
			}
			tempS = 4;
			if (tempS == s1 || tempS == s2 || tempS == s3 || tempS == s4) {
				if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
					_entity.addEffect(new MobEffectInstance(MobEffects.GLOWING, (int) Math.round(strenth * 1.2), 0));
			}
			tempS = 5;
			if (tempS == s1 || tempS == s2 || tempS == s3 || tempS == s4) {
				if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
					_entity.addEffect(new MobEffectInstance(MobEffects.CONFUSION, (int) Math.round(strenth * 1.2), 0));
			}
			tempS = 6;
			if (tempS == s1 || tempS == s2 || tempS == s3 || tempS == s4) {
				if (entity.isInWaterRainOrBubble() || entity.isInWater()) {
					if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
						_entity.addEffect(new MobEffectInstance(MobEffects.POISON, (int) Math.ceil((strenth / 50) * 20), (int) Math.ceil((strenth / 50) * 5), true, false));
				}
			}
			tempS = 7;
			if (tempS == s1 || tempS == s2 || tempS == s3 || tempS == s4) {
				if (entity.isInWaterRainOrBubble() || entity.isInWater()) {
					tempx = x + Mth.nextInt(RandomSource.create(), -10, 10);
					tempy = y + Mth.nextInt(RandomSource.create(), -10, 10);
					tempz = z + Mth.nextInt(RandomSource.create(), -10, 10);
					if (1 == Math.random()) {
						tempx = tempx * (-1);
					}
					if (1 == Math.random()) {
						tempy = tempy * (-1);
					}
					if (1 == Math.random()) {
						tempz = tempz * (-1);
					}
					while (!world.isEmptyBlock(BlockPos.containing(tempx, tempy, tempz))) {
						tempx = x + Mth.nextInt(RandomSource.create(), -10, 10);
						tempy = y + Mth.nextInt(RandomSource.create(), -10, 10);
						tempz = z + Mth.nextInt(RandomSource.create(), -10, 10);
						if (1 == Math.random()) {
							tempx = tempx * (-1);
						}
						if (1 == Math.random()) {
							tempy = tempy * (-1);
						}
						if (1 == Math.random()) {
							tempz = tempz * (-1);
						}
					}
					{
						Entity _ent = entity;
						_ent.teleportTo(tempx, tempy, tempz);
						if (_ent instanceof ServerPlayer _serverPlayer)
							_serverPlayer.connection.teleport(tempx, tempy, tempz, _ent.getYRot(), _ent.getXRot());
					}
				}
			}
			tempS = 8;
			if (tempS == s1 || tempS == s2 || tempS == s3 || tempS == s4) {
				if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
					_entity.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, (int) Math.ceil((strenth / 50) * 20), (int) Math.floor((strenth / 50) * 2), true, false));
			}
			tempS = 9;
			if (tempS == s1 || tempS == s2 || tempS == s3 || tempS == s4) {
				if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
					_entity.addEffect(new MobEffectInstance(ViriumModMobEffects.MIOPIA.get(), 20, 20, false, false));
			}
			tempS = 10;
			if (tempS == s1 || tempS == s2 || tempS == s3 || tempS == s4) {
				if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
					_entity.addEffect(new MobEffectInstance(ViriumModMobEffects.INVERTED_VISION.get(), 20, 20, false, false));
			}
			tempS = 11;
			if (tempS == s1 || tempS == s2 || tempS == s3 || tempS == s4) {
				if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
					_entity.addEffect(new MobEffectInstance(ViriumModMobEffects.BIT_VISION.get(), 20, 20, false, false));
			}
			tempS = 12;
			if (tempS == s1 || tempS == s2 || tempS == s3 || tempS == s4) {
				if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
					_entity.addEffect(new MobEffectInstance(ViriumModMobEffects.DESATURATED.get(), 20, 20, false, false));
			}
			if (world.isEmptyBlock(BlockPos.containing(x, y, z))) {
				tempS = 13;
				if (tempS == s1 || tempS == s2 || tempS == s3 || tempS == s4) {
					if (Math.random() < (strenth * 2) / ((float) 3000)) {
						world.setBlock(BlockPos.containing(x, y, z), Blocks.FIRE.defaultBlockState(), 3);
					}
				}
				tempS = 14;
				if (tempS == s1 || tempS == s2 || tempS == s3 || tempS == s4) {
					if (Math.random() < (strenth * 2) / ((float) 3000)) {
						world.setBlock(BlockPos.containing(x, y, z), Blocks.SWEET_BERRY_BUSH.defaultBlockState(), 3);
					}
				}
			}
			tempS = 20;
			if (tempS == s1 || tempS == s2 || tempS == s3 || tempS == s4) {
				if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
					_entity.addEffect(new MobEffectInstance(ViriumModMobEffects.ASBESTOSIS.get(), 20, 20, false, false));
			}
			tempS = 21;
			if (tempS == s1 || tempS == s2 || tempS == s3 || tempS == s4) {
				if (Math.random() < (1) / ((float) 100000 / strenth)) {
					if (world instanceof Level _level) {
						if (_level.isClientSide()) {
							_level.playLocalSound(x, y, z, ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("virium:slip")), SoundSource.NEUTRAL, 1, 1, false);
						}
					}
					if (world instanceof ServerLevel _level) {
						LightningBolt entityToSpawn = EntityType.LIGHTNING_BOLT.create(_level);
						entityToSpawn.moveTo(Vec3.atBottomCenterOf(BlockPos.containing(x, y, z)));;
						_level.addFreshEntity(entityToSpawn);
					}
				}
			}
			tempS = 22;
			if (tempS == s1 || tempS == s2 || tempS == s3 || tempS == s4) {
				if (Math.random() < (1) / ((float) 200)) {
					{
						final Vec3 _center = new Vec3(x, y, z);
						List<Entity> _entfound = world.getEntitiesOfClass(Entity.class, new AABB(_center, _center).inflate(7 / 2d), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_center))).toList();
						for (Entity entityiterator : _entfound) {
							if (!(entityiterator == entity)) {
								entity.lookAt(EntityAnchorArgument.Anchor.EYES, new Vec3((entityiterator.getX()), (entityiterator.getY()), (entityiterator.getZ())));
								if (entity instanceof Mob _entity && entityiterator instanceof LivingEntity _ent)
									_entity.setTarget(_ent);
								if (entity instanceof LivingEntity _entity)
									_entity.swing(InteractionHand.MAIN_HAND, true);
							}
						}
					}
				}
			}
			tempS = 24;
			if (tempS == s1 || tempS == s2 || tempS == s3 || tempS == s4) {
				entity.setDeltaMovement(new Vec3(0, (-1), 0));
			}
			tempS = 25;
			if (tempS == s1 || tempS == s2 || tempS == s3 || tempS == s4) {
				if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
					_entity.addEffect(new MobEffectInstance(MobEffects.SLOW_FALLING, 60, 1));
			}
		}
	}
}
