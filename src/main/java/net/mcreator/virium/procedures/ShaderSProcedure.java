package net.mcreator.virium.procedures;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.event.TickEvent;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.Minecraft;

import net.mcreator.virium.init.ViriumModMobEffects;

import javax.annotation.Nullable;

@Mod.EventBusSubscriber
public class ShaderSProcedure {
	@SubscribeEvent
	public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
		if (event.phase == TickEvent.Phase.END) {
			execute(event, event.player.level(), event.player);
		}
	}

	public static void execute(LevelAccessor world, Entity entity) {
		execute(null, world, entity);
	}

	private static void execute(@Nullable Event event, LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		boolean condition1 = false;
		if (entity instanceof LivingEntity _livEnt0 && _livEnt0.hasEffect(ViriumModMobEffects.MIOPIA.get())) {
			if (world.isClientSide()) {
				if (!(Minecraft.getInstance().gameRenderer.currentEffect() != null)) {
					Minecraft.getInstance().gameRenderer.loadEffect(new ResourceLocation("minecraft:shaders/post/blobs2.json"));
				}
			}
		}
		if (entity instanceof LivingEntity _livEnt4 && _livEnt4.hasEffect(ViriumModMobEffects.INVERTED_VISION.get())) {
			if (world.isClientSide()) {
				if (!(Minecraft.getInstance().gameRenderer.currentEffect() != null)) {
					Minecraft.getInstance().gameRenderer.loadEffect(new ResourceLocation("minecraft:shaders/post/invert.json"));
				}
			}
		}
		if (entity instanceof LivingEntity _livEnt8 && _livEnt8.hasEffect(ViriumModMobEffects.DESATURATED.get())) {
			if (world.isClientSide()) {
				if (!(Minecraft.getInstance().gameRenderer.currentEffect() != null)) {
					Minecraft.getInstance().gameRenderer.loadEffect(new ResourceLocation("minecraft:shaders/post/desaturate.json"));
				}
			}
		}
		if (entity instanceof LivingEntity _livEnt12 && _livEnt12.hasEffect(ViriumModMobEffects.BIT_VISION.get())) {
			if (world.isClientSide()) {
				if (!(Minecraft.getInstance().gameRenderer.currentEffect() != null)) {
					Minecraft.getInstance().gameRenderer.loadEffect(new ResourceLocation("minecraft:shaders/post/bits.json"));
				}
			}
		}
		if (entity instanceof LivingEntity _livEnt16 && _livEnt16.hasEffect(ViriumModMobEffects.FLIP_VISION.get())) {
			if (world.isClientSide()) {
				if (!(Minecraft.getInstance().gameRenderer.currentEffect() != null)) {
					Minecraft.getInstance().gameRenderer.loadEffect(new ResourceLocation("minecraft:shaders/post/phosphor.json"));
				}
			}
		}
		if (!(entity instanceof LivingEntity _livEnt20 && _livEnt20.hasEffect(ViriumModMobEffects.INVERTED_VISION.get())) && !(entity instanceof LivingEntity _livEnt21 && _livEnt21.hasEffect(ViriumModMobEffects.MIOPIA.get()))
				&& !(entity instanceof LivingEntity _livEnt22 && _livEnt22.hasEffect(ViriumModMobEffects.INVERTED_VISION.get())) && !(entity instanceof LivingEntity _livEnt23 && _livEnt23.hasEffect(ViriumModMobEffects.DESATURATED.get()))
				&& !(entity instanceof LivingEntity _livEnt24 && _livEnt24.hasEffect(ViriumModMobEffects.BIT_VISION.get()))) {
			if (world.isClientSide()) {
				if (Minecraft.getInstance().gameRenderer.currentEffect() != null) {
					Minecraft.getInstance().gameRenderer.shutdownEffect();
				}
			}
		}
	}
}
