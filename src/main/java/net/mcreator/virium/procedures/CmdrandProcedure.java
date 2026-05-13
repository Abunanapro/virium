package net.mcreator.virium.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Mth;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.commands.CommandSourceStack;

import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.context.CommandContext;

public class CmdrandProcedure {
	public static void execute(CommandContext<CommandSourceStack> arguments) {
		(new Object() {
			public Entity getEntity() {
				try {
					return EntityArgument.getEntity(arguments, "target");
				} catch (CommandSyntaxException e) {
					e.printStackTrace();
					return null;
				}
			}
		}.getEntity()).getPersistentData().putDouble("IDB",
				(Mth.nextInt(RandomSource.create(), 0, 7) * 1 + Mth.nextInt(RandomSource.create(), 0, 49) * 8 + Mth.nextInt(RandomSource.create(), 0, 49) * 400 + Mth.nextInt(RandomSource.create(), 0, 49) * 20000));
		(new Object() {
			public Entity getEntity() {
				try {
					return EntityArgument.getEntity(arguments, "target");
				} catch (CommandSyntaxException e) {
					e.printStackTrace();
					return null;
				}
			}
		}.getEntity()).getPersistentData().putDouble("IDS",
				(Mth.nextInt(RandomSource.create(), 0, 42) * 1 + Mth.nextInt(RandomSource.create(), 1, 42) * 43 + Mth.nextInt(RandomSource.create(), 1, 42) * 1849 + Mth.nextInt(RandomSource.create(), 1, 42) * 79507));
		(new Object() {
			public Entity getEntity() {
				try {
					return EntityArgument.getEntity(arguments, "target");
				} catch (CommandSyntaxException e) {
					e.printStackTrace();
					return null;
				}
			}
		}.getEntity()).getPersistentData().putString("IDN", (Mth.nextInt(RandomSource.create(), 1, 1000) + "-Unknown"));
	}
}
