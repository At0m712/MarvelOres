package atom.marvelores.entity.client;

import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public class TimeStopClientEffect {

    public static void render(GuiGraphicsExtractor graphics, DeltaTracker deltaTracker){
        Minecraft client = Minecraft.getInstance();
        if(client.level == null || !client.level.tickRateManager().isFrozen()){
            return;
        } else {
            int height = graphics.guiHeight();
            int width = graphics.guiWidth();
            graphics.fill(0, 0, width, height, 0x55556B60);
        }
    }
}
