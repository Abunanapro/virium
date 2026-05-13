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

import net.mcreator.virium.world.inventory.HandoscopeMenu;
import net.mcreator.virium.procedures.TypeDescProcedure;
import net.mcreator.virium.procedures.RenameconditionProcedure;
import net.mcreator.virium.procedures.HandoscopeproceduretypeProcedure;
import net.mcreator.virium.procedures.HandoscopeprocedureProcedure;
import net.mcreator.virium.network.HandoscopeButtonMessage;
import net.mcreator.virium.ViriumMod;

import java.util.HashMap;

import com.mojang.blaze3d.systems.RenderSystem;

public class HandoscopeScreen extends AbstractContainerScreen<HandoscopeMenu> {
	private final static HashMap<String, Object> guistate = HandoscopeMenu.guistate;
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	EditBox name;
	Button button_rename;

	public HandoscopeScreen(HandoscopeMenu container, Inventory inventory, Component text) {
		super(container, inventory, text);
		this.world = container.world;
		this.x = container.x;
		this.y = container.y;
		this.z = container.z;
		this.entity = container.entity;
		this.imageWidth = 239;
		this.imageHeight = 176;
	}

	private static final ResourceLocation texture = new ResourceLocation("virium:textures/screens/handoscope.png");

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

				HandoscopeprocedureProcedure.execute(entity), 9, 7, -12829636, false);
		guiGraphics.drawString(this.font,

				HandoscopeproceduretypeProcedure.execute(entity), 86, 24, -12829636, false);
		if (RenameconditionProcedure.execute(entity))
			guiGraphics.drawString(this.font, Component.translatable("gui.virium.handoscope.label_type"), 56, 24, -16777216, false);
		guiGraphics.drawString(this.font,

				TypeDescProcedure.execute(entity), 47, 36, -12829636, false);
		if (RenameconditionProcedure.execute(entity))
			guiGraphics.drawString(this.font, Component.translatable("gui.virium.handoscope.label_for_more_information_use_a_bette"), 5, 50, -12829636, false);
	}

	@Override
	public void init() {
		super.init();
		name = new EditBox(this.font, this.leftPos + 87, this.topPos + 64, 118, 18, Component.translatable("gui.virium.handoscope.name"));
		name.setMaxLength(32767);
		guistate.put("text:name", name);
		this.addWidget(this.name);
		button_rename = Button.builder(Component.translatable("gui.virium.handoscope.button_rename"), e -> {
			if (RenameconditionProcedure.execute(entity)) {
				ViriumMod.PACKET_HANDLER.sendToServer(new HandoscopeButtonMessage(0, x, y, z));
				HandoscopeButtonMessage.handleButtonAction(entity, 0, x, y, z);
			}
		}).bounds(this.leftPos + 14, this.topPos + 63, 56, 20).build(builder -> new Button(builder) {
			@Override
			public void renderWidget(GuiGraphics guiGraphics, int gx, int gy, float ticks) {
				this.visible = RenameconditionProcedure.execute(entity);
				super.renderWidget(guiGraphics, gx, gy, ticks);
			}
		});
		guistate.put("button:button_rename", button_rename);
		this.addRenderableWidget(button_rename);
	}
}
