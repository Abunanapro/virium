package net.mcreator.virium.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.commands.CommandSourceStack;

import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.arguments.DoubleArgumentType;

public class InfectCmdProcedure {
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
		}.getEntity()).getPersistentData().putDouble("IDB", (DoubleArgumentType.getDouble(arguments, "IType") * 1 + DoubleArgumentType.getDouble(arguments, "IContagion") * 8 + DoubleArgumentType.getDouble(arguments, "IStrength") * 400
				+ DoubleArgumentType.getDouble(arguments, "ILength") * 20000));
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
				(DoubleArgumentType.getDouble(arguments, "IS1") * 1 + DoubleArgumentType.getDouble(arguments, "IS2") * 43 + DoubleArgumentType.getDouble(arguments, "IS3") * 1849 + DoubleArgumentType.getDouble(arguments, "IS4") * 79507));
		(new Object() {
			public Entity getEntity() {
				try {
					return EntityArgument.getEntity(arguments, "target");
				} catch (CommandSyntaxException e) {
					e.printStackTrace();
					return null;
				}
			}
		}.getEntity()).getPersistentData().putString("IDN", ("" + StringArgumentType.getString(arguments, "name")));
	}
}
