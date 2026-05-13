package net.mcreator.virium.procedures;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.network.chat.Component;

public class ImunityPrinterProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if (entity instanceof Player _player && !_player.level().isClientSide())
			_player.displayClientMessage(Component.literal(("LAST IDB=" + entity.getPersistentData().getDouble("LIDB") + "LAST IDS=" + entity.getPersistentData().getDouble("LIDS") + "LAST IDN=" + entity.getPersistentData().getString("LIDN"))),
					false);
	}
}
