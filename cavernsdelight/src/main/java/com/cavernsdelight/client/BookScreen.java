package com.cavernsdelight.client;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiComponent;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;

/** Drawing operations used by the guides on the 1.19.2 screen API. */
public abstract class BookScreen extends Screen {
    protected BookScreen(Component title) {
        super(title);
    }

    protected final class BookGraphics {
        private final PoseStack pose;

        public BookGraphics(PoseStack pose) {
            this.pose = pose;
        }

        public PoseStack pose() {
            return pose;
        }

        public void fill(int left, int top, int right, int bottom, int color) {
            GuiComponent.fill(pose, left, top, right, bottom, color);
        }

        public void drawString(Font font, String text, int x, int y, int color, boolean shadow) {
            if (shadow) {
                font.drawShadow(pose, text, x, y, color);
            } else {
                font.draw(pose, text, x, y, color);
            }
        }

        public void drawCenteredString(Font font, String text, int x, int y, int color) {
            GuiComponent.drawCenteredString(pose, font, text, x, y, color);
        }

        public void drawCenteredString(Font font, Component text, int x, int y, int color) {
            GuiComponent.drawCenteredString(pose, font, text, x, y, color);
        }

        public void renderItem(ItemStack stack, int x, int y) {
            PoseStack modelView = RenderSystem.getModelViewStack();
            modelView.pushPose();
            try {
                modelView.mulPoseMatrix(pose.last().pose());
                RenderSystem.applyModelViewMatrix();
                itemRenderer.renderAndDecorateItem(stack, x, y);
            } finally {
                modelView.popPose();
                RenderSystem.applyModelViewMatrix();
            }
        }

        public void renderTooltip(Font font, Component text, int x, int y) {
            BookScreen.this.renderTooltip(pose, text, x, y);
        }

        public void renderTooltip(Font font, ItemStack stack, int x, int y) {
            BookScreen.this.renderTooltip(pose, stack, x, y);
        }
    }
}
