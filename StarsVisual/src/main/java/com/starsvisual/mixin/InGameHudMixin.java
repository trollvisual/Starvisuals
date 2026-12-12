package com.starsvisual.mixin;

import com.starsvisual.StarsVisualClient;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(InGameHud.class)
public abstract class InGameHudMixin {
    @Shadow private MinecraftClient client;

    @Inject(method = "render", at = @At("TAIL"))
    private void starsvisual$renderHud(DrawContext context, RenderTickCounter tickCounter, CallbackInfo ci) {
        if (!StarsVisualClient.hudEnabled || client.player == null || client.world == null) return;
        int color = StarsVisualClient.rainbowColor();
        int fps = MinecraftClient.getInstance().getCurrentFps();
        String coords = String.format("XYZ %.1f / %.1f / %.1f",
                client.player.getX(), client.player.getY(), client.player.getZ());
        context.fill(7, 7, 142, 43, 0x990B1020);
        context.drawTextWithShadow(client.textRenderer, Text.literal("STARSVISUAL"), 13, 12, color);
        context.drawTextWithShadow(client.textRenderer, Text.literal("FPS " + fps), 13, 24, 0xFFFFFFFF);
        context.drawTextWithShadow(client.textRenderer, Text.literal(coords), 13, 34, 0xFFFFFFFF);
    }
}
