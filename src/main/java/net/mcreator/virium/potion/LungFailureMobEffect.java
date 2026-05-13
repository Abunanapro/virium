
package net.mcreator.virium.potion;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffect;

import net.mcreator.virium.procedures.LungFailureOnEffectActiveTickProcedure;

public class LungFailureMobEffect extends MobEffect {
	public LungFailureMobEffect() {
		super(MobEffectCategory.HARMFUL, -16724788);
	}

	@Override
	public void applyEffectTick(LivingEntity entity, int amplifier) {
		LungFailureOnEffectActiveTickProcedure.execute(entity);
	}

	@Override
	public boolean isDurationEffectTick(int duration, int amplifier) {
		return true;
	}
}
