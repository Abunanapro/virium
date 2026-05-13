package net.mcreator.virium.procedures;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;

import java.util.function.Supplier;
import java.util.Map;

import java.net.IDN;

public class TypeDescProcedure {
	public static String execute(Entity entity) {
		if (entity == null)
			return "";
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
		if (0 == (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof Supplier _splr && _splr.get() instanceof Map _slt ? ((Slot) _slt.get(0)).getItem() : ItemStack.EMPTY).getOrCreateTag().getDouble("IDB")) {
			return "";
		}
		IDN = (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof Supplier _splr && _splr.get() instanceof Map _slt ? ((Slot) _slt.get(0)).getItem() : ItemStack.EMPTY).getOrCreateTag().getString("IDN");
		IDB = (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof Supplier _splr && _splr.get() instanceof Map _slt ? ((Slot) _slt.get(0)).getItem() : ItemStack.EMPTY).getOrCreateTag().getDouble("IDB");
		IDS = (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof Supplier _splr && _splr.get() instanceof Map _slt ? ((Slot) _slt.get(0)).getItem() : ItemStack.EMPTY).getOrCreateTag().getDouble("IDS");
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
		if (contagio == 0) {
			return "Spreads through direct skin contact.";
		}
		if (contagio == 1) {
			return "Lingers in the air like mist.";
		}
		if (contagio == 2) {
			return "Interacting with blocks.";
		}
		if (contagio == 3) {
			return "Eating any food item.";
		}
		if (contagio == 4) {
			return "Getting coughed.";
		}
		if (contagio == 4) {
			return "Flows through water.";
		}
		return "";
	}
}
