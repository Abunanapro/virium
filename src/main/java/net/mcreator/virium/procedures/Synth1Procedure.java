package net.mcreator.virium.procedures;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;

import java.util.function.Supplier;
import java.util.Map;

import java.net.IDN;

public class Synth1Procedure {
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
		double whatSareYYOU = 0;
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
		whatSareYYOU = s1;
		if (whatSareYYOU == 0) {
			return "Paralysis";
		}
		if (whatSareYYOU == 1) {
			return "Muscle Spasms";
		}
		if (whatSareYYOU == 2) {
			return "Lung Failure";
		}
		if (whatSareYYOU == 3) {
			return "Nitroglycerine Skin";
		}
		if (whatSareYYOU == 4) {
			return "Shinny";
		}
		if (whatSareYYOU == 5) {
			return "Nausea";
		}
		if (whatSareYYOU == 6) {
			return "Hydrophobia";
		}
		if (whatSareYYOU == 7) {
			return "Hiperhydrophobia";
		}
		if (whatSareYYOU == 8) {
			return "Weak Legs";
		}
		if (whatSareYYOU == 9) {
			return "Miopia";
		}
		if (whatSareYYOU == 10) {
			return "Inverted Vision";
		}
		if (whatSareYYOU == 11) {
			return "8 Bit Vision";
		}
		if (whatSareYYOU == 12) {
			return "Desaturated";
		}
		if (whatSareYYOU == 13) {
			return "Overheat";
		}
		if (whatSareYYOU == 14) {
			return "Overgrown";
		}
		if (whatSareYYOU == 15) {
			return "XP Intolerant";
		}
		if (whatSareYYOU == 16) {
			return "Clumsy";
		}
		if (whatSareYYOU == 17) {
			return "Hurting Jump";
		}
		return "";
	}
}
