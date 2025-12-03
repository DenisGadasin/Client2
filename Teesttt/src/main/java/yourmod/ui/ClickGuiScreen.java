package yourmod.ui;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import net.minecraft.util.math.ColorHelper;

import java.util.ArrayList;
import java.util.List;

public class ClickGuiScreen extends Screen {

    private final List<Panel> panels = new ArrayList<>();
    private static final int PANEL_WIDTH = 140;
    private static final int PANEL_HEIGHT = 300;
    private static final int PANEL_SPACING = 10;

    public ClickGuiScreen() {
        super(Text.literal("Client UI"));
        
        // Create panels for all categories
        Category[] categories = Category.values();
        int startX = 30;
        int startY = 30;
        
        for (int i = 0; i < categories.length; i++) {
            int panelX = startX + (PANEL_WIDTH + PANEL_SPACING) * i;
            panels.add(new Panel(categories[i], panelX, startY, PANEL_WIDTH, PANEL_HEIGHT));
        }
    }

    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        // Render blurred background
        this.renderBackground(ctx);
        
        // Add subtle vignette effect
        int vignetteColor = ColorHelper.Argb.getArgb(50, 0, 0, 0);
        if (this.client != null) {
            int screenWidth = this.client.getWindow().getScaledWidth();
            int screenHeight = this.client.getWindow().getScaledHeight();
            
            // Top vignette
            ctx.fillGradient(0, 0, screenWidth, 80, vignetteColor, 0x00000000);
            // Bottom vignette
            ctx.fillGradient(0, screenHeight - 80, screenWidth, screenHeight, 0x00000000, vignetteColor);
        }
        
        // Render all panels
        for (Panel panel : panels) {
            panel.render(ctx, mouseX, mouseY);
        }
        
        super.render(ctx, mouseX, mouseY, delta);
        
        // Draw title at the top
        if (this.textRenderer != null && this.client != null) {
            String title = "Client Menu - Press Right Shift to close";
            int titleWidth = this.textRenderer.getWidth(title);
            int titleX = (this.client.getWindow().getScaledWidth() - titleWidth) / 2;
            int titleColor = ColorHelper.Argb.getArgb(255, 200, 200, 200);
            ctx.drawText(this.textRenderer, title, titleX, 10, titleColor, true);
        }
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        for (Panel panel : panels) {
            if (panel.mouseClicked(mouseX, mouseY, button)) {
                return true;
            }
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean mouseReleased(double mouseX, double mouseY, int button) {
        for (Panel panel : panels) {
            panel.mouseReleased(mouseX, mouseY, button);
        }
        return super.mouseReleased(mouseX, mouseY, button);
    }

    @Override
    public boolean mouseDragged(double mouseX, double mouseY, int button, double deltaX, double deltaY) {
        for (Panel panel : panels) {
            if (panel.mouseDragged(mouseX, mouseY, button, deltaX, deltaY)) {
                return true;
            }
        }
        return super.mouseDragged(mouseX, mouseY, button, deltaX, deltaY);
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double amount) {
        for (Panel panel : panels) {
            if (panel.mouseScrolled(mouseX, mouseY, amount)) {
                return true;
            }
        }
        return super.mouseScrolled(mouseX, mouseY, amount);
    }

    @Override
    public boolean shouldPause() {
        return false; // Don't pause the game when this screen is open
    }
}
