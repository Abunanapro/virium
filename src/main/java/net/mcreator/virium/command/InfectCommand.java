
package net.mcreator.virium.command;

import org.checkerframework.checker.units.qual.s;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.common.util.FakePlayerFactory;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.core.Direction;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.commands.Commands;

import net.mcreator.virium.procedures.InfectCmdProcedure;

import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.arguments.DoubleArgumentType;

@Mod.EventBusSubscriber
public class InfectCommand {
	@SubscribeEvent
	public static void registerCommand(RegisterCommandsEvent event) {
		event.getDispatcher()
				.register(Commands.literal("infect").requires(s -> s.hasPermission(4)).then(Commands.argument("target", EntityArgument.entities())
						.then(Commands.argument("IType", DoubleArgumentType.doubleArg()).then(Commands.argument("IContagion", DoubleArgumentType.doubleArg()).then(Commands.argument("IStrength", DoubleArgumentType.doubleArg())
								.then(Commands.argument("ILength", DoubleArgumentType.doubleArg()).then(Commands.argument("IS1", DoubleArgumentType.doubleArg()).then(Commands.argument("IS2", DoubleArgumentType.doubleArg())
										.then(Commands.argument("IS3", DoubleArgumentType.doubleArg()).then(Commands.argument("IS4", DoubleArgumentType.doubleArg()).then(Commands.argument("name", StringArgumentType.string()).executes(arguments -> {
											Level world = arguments.getSource().getUnsidedLevel();
											double x = arguments.getSource().getPosition().x();
											double y = arguments.getSource().getPosition().y();
											double z = arguments.getSource().getPosition().z();
											Entity entity = arguments.getSource().getEntity();
											if (entity == null && world instanceof ServerLevel _servLevel)
												entity = FakePlayerFactory.getMinecraft(_servLevel);
											Direction direction = Direction.DOWN;
											if (entity != null)
												direction = entity.getDirection();

											InfectCmdProcedure.execute(arguments);
											return 0;
										}))))))))))));
	}
}
