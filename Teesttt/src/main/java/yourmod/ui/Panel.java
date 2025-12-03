package yourmod.ui;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.math.ColorHelper;

import java.util.List;

public class Panel {

    private final Category category;
    private int x, y, width, height;
    private int scrollOffset = 0;
    private static final int MODULE_HEIGHT = 16;
    private static final int HEADER_HEIGHT = 24;
    private static final int PADDING = 4;
    private boolean dragging = false;
    private int dragOffsetX, dragOffsetY;

    public Panel(Category category, int x, int y, int width, int height) {
        this.category = category;
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    public void render(DrawContext ctx, int mouseX, int mouseY) {
        // Background with transparency and texture-like appearance
        int bgColor = ColorHelper.Argb.getArgb(200, 25, 25, 25);
        int headerBg = ColorHelper.Argb.getArgb(220, 40, 35, 30);
        
        // Draw main panel background
        ctx.fill(x, y, x + width, y + height, bgColor);
        
        // Draw header with slightly different color
        ctx.fill(x, y, x + width, y + HEADER_HEIGHT, headerBg);
        
        // Draw border/outline
        int borderColor = ColorHelper.Argb.getArgb(255, 60, 60, 60);
        ctx.fill(x, y, x + width, y + 1, borderColor); // Top
        ctx.fill(x, y, x + 1, y + height, borderColor); // Left
        ctx.fill(x + width - 1, y, x + width, y + height, borderColor); // Right
        ctx.fill(x, y + height - 1, x + width, y + height, borderColor); // Bottom
        
        // Draw category icon and title
        String header = category.getIcon() + " " + category.getDisplayName();
        int textColor = ColorHelper.Argb.getArgb(255, 220, 220, 220);
        ctx.drawText(ctx.getTextRenderer(), header, x + PADDING + 2, y + HEADER_HEIGHT / 2 - 4, textColor, true);
        
        // Enable scissor to clip content
        int contentY = y + HEADER_HEIGHT;
        int contentHeight = height - HEADER_HEIGHT;
        
        // Draw modules
        List<Module> modules = category.getModules();
        int moduleY = contentY + PADDING - scrollOffset;
        
        for (Module module : modules) {
            if (moduleY + MODULE_HEIGHT < contentY) {
                moduleY += MODULE_HEIGHT;
                continue;
            }
            if (moduleY > contentY + contentHeight) break;
            
            // Module background (slightly lighter when hovered)
            boolean hovered = mouseX >= x && mouseX <= x + width && 
                            mouseY >= moduleY && mouseY <= moduleY + MODULE_HEIGHT;
            
            int moduleBg = hovered ? 
                ColorHelper.Argb.getArgb(180, 40, 40, 40) : 
                ColorHelper.Argb.getArgb(150, 30, 30, 30);
            
            ctx.fill(x + PADDING, moduleY, x + width - PADDING, moduleY + MODULE_HEIGHT - 1, moduleBg);
            
            // Module name
            int moduleTextColor = module.isEnabled() ? 
                ColorHelper.Argb.getArgb(255, 100, 200, 255) : 
                ColorHelper.Argb.getArgb(255, 180, 180, 180);
            
            ctx.drawText(ctx.getTextRenderer(), module.getName(), 
                x + PADDING + 4, moduleY + (MODULE_HEIGHT / 2) - 4, moduleTextColor, false);
            
            // Draw toggle indicator (= symbol)
            String toggleSymbol = module.isEnabled() ? "=" : "=";
            int toggleColor = module.isEnabled() ? 
                ColorHelper.Argb.getArgb(255, 100, 255, 100) : 
                ColorHelper.Argb.getArgb(255, 120, 120, 120);
            
            int toggleX = x + width - PADDING - 12;
            ctx.drawText(ctx.getTextRenderer(), toggleSymbol, 
                toggleX, moduleY + (MODULE_HEIGHT / 2) - 4, toggleColor, false);
            
            moduleY += MODULE_HEIGHT;
        }
        
        // Draw scrollbar if needed
        int totalModulesHeight = modules.size() * MODULE_HEIGHT;
        if (totalModulesHeight > contentHeight) {
            int scrollbarHeight = Math.max(20, (contentHeight * contentHeight) / totalModulesHeight);
            int scrollbarY = contentY + (scrollOffset * (contentHeight - scrollbarHeight)) / 
                           (totalModulesHeight - contentHeight);
            
            int scrollbarColor = ColorHelper.Argb.getArgb(200, 100, 100, 100);
            ctx.fill(x + width - 3, scrollbarY, x + width - 1, scrollbarY + scrollbarHeight, scrollbarColor);
        }
    }

    public boolean mouseClicked(double mx, double my, int btn) {
        if (mx < x || mx > x + width || my < y || my > y + height) {
            return false;
        }
        
        // Check if clicking header for dragging
        if (my < y + HEADER_HEIGHT) {
            dragging = true;
            dragOffsetX = (int)(mx - x);
            dragOffsetY = (int)(my - y);
            return true;
        }
        
        // Check module clicks
        int contentY = y + HEADER_HEIGHT;
        int contentHeight = height - HEADER_HEIGHT;
        int moduleY = contentY + PADDING - scrollOffset;
        
        for (Module module : category.getModules()) {
            if (moduleY + MODULE_HEIGHT < contentY) {
                moduleY += MODULE_HEIGHT;
                continue;
            }
            if (moduleY > contentY + contentHeight) break;
            
            if (my >= moduleY && my <= moduleY + MODULE_HEIGHT) {
                module.toggle();
                return true;
            }
            
            moduleY += MODULE_HEIGHT;
        }
        
        return true;
    }

    public boolean mouseReleased(double mx, double my, int btn) {
        dragging = false;
        return false;
    }

    public boolean mouseDragged(double mx, double my, int btn, double dx, double dy) {
        if (dragging) {
            x = (int)(mx - dragOffsetX);
            y = (int)(my - dragOffsetY);
            return true;
        }
        return false;
    }

    public boolean mouseScrolled(double mx, double my, double amount) {
        if (mx >= x && mx <= x + width && my >= y && my <= y + height) {
            int contentHeight = height - HEADER_HEIGHT;
            int totalModulesHeight = category.getModules().size() * MODULE_HEIGHT;
            int maxScroll = Math.max(0, totalModulesHeight - contentHeight + PADDING * 2);
            
            scrollOffset -= (int)(amount * 10);
            scrollOffset = Math.max(0, Math.min(scrollOffset, maxScroll));
            return true;
        }
        return false;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }
}
