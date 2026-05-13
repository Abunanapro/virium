package net.mcreator.virium.procedures;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;

import java.util.function.Supplier;
import java.util.Map;

import java.net.IDN;

public class Sdesc1Procedure {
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
		double whatSareYOU = 0;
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
		whatSareYOU = s1;
		if (0 == whatSareYOU) {
			return "Spontaneous shutdowns.";
		} else if (1 == whatSareYOU) {
			return "Randomly jump.";
		} else if (2 == whatSareYOU) {
			return "Fail to breathe.";
		} else if (3 == whatSareYOU) {
			return "Explode on touch.";
		} else if (4 == whatSareYOU) {
			return "Shinny skin.";
		} else if (5 == whatSareYOU) {
			return "Whouhh...";
		} else if (6 == whatSareYOU) {
			return "Water hurts.";
		} else if (7 == whatSareYOU) {
			return "Water tps randomly.";
		} else if (8 == whatSareYOU) {
			return "Slowness";
		} else if (9 == whatSareYOU) {
			return "I need glasses.";
		} else if (10 == whatSareYOU) {
			return "Sick!";
		} else if (11 == whatSareYOU) {
			return "Doom?";
		} else if (12 == whatSareYOU) {
			return "Black n white.";
		} else if (13 == whatSareYOU) {
			return "Fire loves you.";
		} else if (14 == whatSareYOU) {
			return "Bushy!";
		} else if (15 == whatSareYOU) {
			return "XP hurts.";
		} else if (16 == whatSareYOU) {
			return "Missplace blocks.";
		} else if (17 == whatSareYOU) {
			return "Get damaged on jump.";
		} else if (18 == whatSareYOU) {
			return "Not good with plants.";
		} else if (19 == whatSareYOU) {
			return "On death infect them.";
		} else if (20 == whatSareYOU) {
			return "Uhghhh...";
		} else if (21 == whatSareYOU) {
			return "Attract electricity.";
		} else if (22 == whatSareYOU) {
			return "Hurt alies.";
		} else if (23 == whatSareYOU) {
			return "Gomu Gomu!";
		} else if (24 == whatSareYOU) {
			return "Like an anvil.";
		} else if (25 == whatSareYOU) {
			return "Like a feather.";
		}
		return "";
	}
}
