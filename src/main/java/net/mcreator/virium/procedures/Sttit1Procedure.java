package net.mcreator.virium.procedures;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;

import java.util.function.Supplier;
import java.util.Map;

import java.net.IDN;

public class Sttit1Procedure {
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
			return "Paralysis.";
		} else if (1 == whatSareYOU) {
			return "Muscle Spasms";
		} else if (2 == whatSareYOU) {
			return "Lung Failure";
		} else if (3 == whatSareYOU) {
			return "Nitroglycerine Skin";
		} else if (4 == whatSareYOU) {
			return "Shinny";
		} else if (5 == whatSareYOU) {
			return "Nausea";
		} else if (6 == whatSareYOU) {
			return "Hydrophobia";
		} else if (7 == whatSareYOU) {
			return "Hiperhydrophobia";
		} else if (8 == whatSareYOU) {
			return "Weak Legs";
		} else if (9 == whatSareYOU) {
			return "Miopia";
		} else if (10 == whatSareYOU) {
			return "Inverted Vision";
		} else if (11 == whatSareYOU) {
			return "8 Bit Vision";
		} else if (12 == whatSareYOU) {
			return "Desaturated";
		} else if (13 == whatSareYOU) {
			return "Overheat";
		} else if (14 == whatSareYOU) {
			return "Overgrown";
		} else if (15 == whatSareYOU) {
			return "XP Intolerant";
		} else if (16 == whatSareYOU) {
			return "Clumsy";
		} else if (17 == whatSareYOU) {
			return "Hurting Jump";
		} else if (18 == whatSareYOU) {
			return "Black Thumb";
		} else if (19 == whatSareYOU) {
			return "Grand Finale";
		} else if (20 == whatSareYOU) {
			return "Asbestosis";
		} else if (21 == whatSareYOU) {
			return "Conductor";
		} else if (22 == whatSareYOU) {
			return "Ferocity";
		} else if (23 == whatSareYOU) {
			return "Elastic";
		} else if (24 == whatSareYOU) {
			return "Heavy";
		} else if (25 == whatSareYOU) {
			return "Light";
		}
		return "";
	}
}
