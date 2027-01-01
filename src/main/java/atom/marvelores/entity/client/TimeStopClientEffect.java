package atom.marvelores.entity.client;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;

public class TimeStopClientEffect {
    public static void render(DrawContext context, RenderTickCounter tickCounter) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.world == null || !client.world.getTickManager().isFrozen()) {
            return;
        }
        context.fill(0, 0, context.getScaledWindowWidth(), context.getScaledWindowHeight(), 0x55556B60);
    }
}
