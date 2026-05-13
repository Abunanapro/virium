package net.mcreator.virium.client.gui;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.chat.Component;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.Minecraft;

import net.mcreator.virium.world.inventory.MicroscopehudMenu;
import net.mcreator.virium.procedures.TypeDescProcedure;
import net.mcreator.virium.procedures.TransmNumProcedure;
import net.mcreator.virium.procedures.Sttit1Procedure;
import net.mcreator.virium.procedures.StrnumProcedure;
import net.mcreator.virium.procedures.Sdesc1Procedure;
import net.mcreator.virium.procedures.RenameconditionProcedure;
import net.mcreator.virium.procedures.HandoscopeproceduretypeProcedure;
import net.mcreator.virium.procedures.HandoscopeprocedureProcedure;
import net.mcreator.virium.procedures.DurationNUMProcedure;
import net.mcreator.virium.network.MicroscopehudButtonMessage;
import net.mcreator.virium.ViriumMod;

import java.util.HashMap;

import com.mojang.blaze3d.systems.RenderSystem;

public class MicroscopehudScreen extends AbstractContainerScreen<MicroscopehudMenu> {
	private final static HashMap<String, Object> guistate = MicroscopehudMenu.guistate;
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	EditBox name;
	Button button_rename;

	public MicroscopehudScreen(MicroscopehudMenu container, Inventory inventory, Component text) {
		super(container, inventory, text);
		this.world = container.world;
		this.x = container.x;
		this.y = container.y;
		this.z = container.z;
		this.entity = container.entity;
		this.imageWidth = 422;
		this.imageHeight = 225;
	}

	private static final ResourceLocation texture = new ResourceLocation("virium:textures/screens/microscopehud.png");

	@Override
	public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
		this.renderBackground(guiGraphics);
		super.render(guiGraphics, mouseX, mouseY, partialTicks);
		name.render(guiGraphics, mouseX, mouseY, partialTicks);
		this.renderTooltip(guiGraphics, mouseX, mouseY);
	}

	@Override
	protected void renderBg(GuiGraphics guiGraphics, float partialTicks, int gx, int gy) {
		RenderSystem.setShaderColor(1, 1, 1, 1);
		RenderSystem.enableBlend();
		RenderSystem.defaultBlendFunc();
		guiGraphics.blit(texture, this.leftPos, this.topPos, 0, 0, this.imageWidth, this.imageHeight, this.imageWidth, this.imageHeight);
		if (RenameconditionProcedure.execute(entity)) {
			guiGraphics.blit(new ResourceLocation("virium:textures/screens/lupaaa.png"), this.leftPos + 201, this.topPos + 54, 0, 0, 64, 64, 64, 64);
		}
		RenderSystem.disableBlend();
	}

	@Override
	public boolean keyPressed(int key, int b, int c) {
		if (key == 256) {
			this.minecraft.player.closeContainer();
			return true;
		}
		if (name.isFocused())
			return name.keyPressed(key, b, c);
		return super.keyPressed(key, b, c);
	}

	@Override
	public void containerTick() {
		super.containerTick();
		name.tick();
	}

	@Override
	public void resize(Minecraft minecraft, int width, int height) {
		String nameValue = name.getValue();
		super.resize(minecraft, width, height);
		name.setValue(nameValue);
	}

	@Override
	protected void renderLabels(GuiGraphics guiGraphics, int mouseX, int mouseY) {
		guiGraphics.drawString(this.font,

				HandoscopeprocedureProcedure.execute(entity), 30, 9, -12829636, false);
		guiGraphics.drawString(this.font,

				HandoscopeproceduretypeProcedure.execute(entity), 84, 27, -12829636, false);
		if (RenameconditionProcedure.execute(entity))
			guiGraphics.drawString(this.font, Component.translatable("gui.virium.microscopehud.label_type"), 57, 27, -16777216, false);
		guiGraphics.drawString(this.font,

				TypeDescProcedure.execute(entity), 84, 36, -12829636, false);
		if (RenameconditionProcedure.execute(entity))
			guiGraphics.drawString(this.font, Component.translatable("gui.virium.microscopehud.label_stats"), 39, 99, -12829636, false);
		if (RenameconditionProcedure.execute(entity))
			guiGraphics.drawString(this.font, Component.translatable("gui.virium.microscopehud.label_transmisability"), 12, 117, -12829636, false);
		if (RenameconditionProcedure.execute(entity))
			guiGraphics.drawString(this.font,

					TransmNumProcedure.execute(entity), 93, 117, -12829636, false);
		if (RenameconditionProcedure.execute(entity))
			guiGraphics.drawString(this.font, Component.translatable("gui.virium.microscopehud.label_strength"), 48, 126, -12829636, false);
		if (RenameconditionProcedure.execute(entity))
			guiGraphics.drawString(this.font, Component.translatable("gui.virium.microscopehud.label_length"), 57, 135, -12829636, false);
		if (RenameconditionProcedure.execute(entity))
			guiGraphics.drawString(this.font,

					StrnumProcedure.execute(entity), 93, 126, -12829636, false);
		if (RenameconditionProcedure.execute(entity))
			guiGraphics.drawString(this.font,

					DurationNUMProcedure.execute(entity), 93, 135, -12829636, false);
		if (RenameconditionProcedure.execute(entity))
			guiGraphics.drawString(this.font, Component.translatable("gui.virium.microscopehud.label_empty3"), 21, 108, -12829636, false);
		if (RenameconditionProcedure.execute(entity))
			guiGraphics.drawString(this.font, Component.translatable("gui.virium.microscopehud.label_symptoms"), 291, 9, -12829636, false);
		if (RenameconditionProcedure.execute(entity))
			guiGraphics.drawString(this.font,

					Sttit1Procedure.execute(entity), 300, 27, -12829636, false);
		if (RenameconditionProcedure.execute(entity))
			guiGraphics.drawString(this.font, Component.translatable("gui.virium.microscopehud.label_s2"), 300, 72, -12829636, false);
		if (RenameconditionProcedure.execute(entity))
			guiGraphics.drawString(this.font, Component.translatable("gui.virium.microscopehud.label_s3"), 300, 117, -12829636, false);
		if (RenameconditionProcedure.execute(entity))
			guiGraphics.drawString(this.font, Component.translatable("gui.virium.microscopehud.label_s4"), 300, 162, -12829636, false);
		if (RenameconditionProcedure.execute(entity))
			guiGraphics.drawString(this.font,

					Sdesc1Procedure.execute(entity), 300, 36, -12829636, false);
	}

	@Override
	public void init() {
		super.init();
		name = new EditBox(this.font, this.leftPos + 85, this.topPos + 64, 118, 18, Component.translatable("gui.virium.microscopehud.name"));
		name.setMaxLength(32767);
		guistate.put("text:name", name);
		this.addWidget(this.name);
		button_rename = Button.builder(Component.translatable("gui.virium.microscopehud.button_rename"), e -> {
			if (true) {
				ViriumMod.PACKET_HANDLER.sendToServer(new MicroscopehudButtonMessage(0, x, y, z));
				MicroscopehudButtonMessage.handleButtonAction(entity, 0, x, y, z);
			}
		}).bounds(this.leftPos + 21, this.topPos + 63, 56, 20).build();
		guistate.put("button:button_rename", button_rename);
		this.addRenderableWidget(button_rename);
	}
}
