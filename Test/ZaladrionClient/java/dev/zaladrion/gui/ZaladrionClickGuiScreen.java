package dev.zaladrion.gui;

import dev.zaladrion.module.Category;
import dev.zaladrion.module.Module;
import dev.zaladrion.module.ModuleManager;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.text.Text;

import java.util.ArrayList;
import java.util.List;

public class ZaladrionClickGuiScreen extends Screen {
    private final List<Category> categories = List.of(Category.COMBAT, Category.VISUAL, Category.HUD, Category.UTILITY, Category.CHAT, Category.ECONOMY, Category.MISC);
    private Category selectedCategory = Category.COMBAT;
    private final List<Module> visibleModules = new ArrayList<>();
    private Module selectedModule;
    private TextFieldWidget searchField;
    private String searchQuery = "";

    public ZaladrionClickGuiScreen() {
        super(Text.literal("Zaladrion"));
        refreshModules();
    }

    @Override
    protected void init() {
        super.init();
        searchField = new TextFieldWidget(textRenderer, 80, 32, 220, 18, Text.literal("Search"));
        searchField.setMaxLength(32);
        searchField.setText(searchQuery);
        addDrawableChild(searchField);
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        super.render(context, mouseX, mouseY, delta);

        int x = 24;
        int y = 24;
        int panelWidth = Math.min(900, width - 48);
        int panelHeight = Math.min(560, height - 48);

        context.fill(x, y, x + panelWidth, y + panelHeight, 0xCC111111);
        context.drawTextWithShadow(textRenderer, Text.literal("ZaladrionClient"), x + 14, y + 14, 0xFFE0E0E0);
        context.drawTextWithShadow(textRenderer, Text.literal("Ghost-safe UI • Meteor-inspired modules"), x + 14, y + 32, 0xFF8AB4F8);

        int sidebarX = x + 14;
        int sidebarY = y + 70;
        int sidebarW = 122;
        int sidebarH = panelHeight - 96;
        context.fill(sidebarX, sidebarY, sidebarX + sidebarW, sidebarY + sidebarH, 0xCC1A1A1A);
        context.drawTextWithShadow(textRenderer, Text.literal("Sections"), sidebarX + 10, sidebarY + 10, 0xFFFFFFFF);

        int catY = sidebarY + 32;
        for (Category category : categories) {
            int entryY = catY + (categories.indexOf(category) * 28);
            int color = category == selectedCategory ? 0xFF4A90E2 : 0xFF2B2B2B;
            context.fill(sidebarX + 8, entryY, sidebarX + sidebarW - 8, entryY + 22, color);
            context.drawTextWithShadow(textRenderer, Text.literal(category.getName()), sidebarX + 16, entryY + 5, 0xFFFFFFFF);
        }

        int listX = sidebarX + sidebarW + 16;
        int listY = y + 70;
        int listW = 260;
        int listH = panelHeight - 96;
        context.fill(listX, listY, listX + listW, listY + listH, 0xCC222222);
        context.drawTextWithShadow(textRenderer, Text.literal(selectedCategory.getName() + " modules"), listX + 10, listY + 10, 0xFFFFFFFF);

        int offset = 0;
        for (Module module : visibleModules) {
            int itemY = listY + 36 + offset;
            int itemH = 22;
            int itemColor = module.isEnabled() ? 0xFF2E7D32 : 0xFF444444;
            context.fill(listX + 8, itemY, listX + listW - 8, itemY + itemH, itemColor);
            context.drawTextWithShadow(textRenderer, Text.literal(module.getName()), listX + 16, itemY + 5, 0xFFFFFFFF);
            offset += 28;
        }

        int detailsX = listX + listW + 16;
        int detailsY = y + 70;
        int detailsW = panelWidth - (sidebarW + listW + 48);
        int detailsH = panelHeight - 96;
        context.fill(detailsX, detailsY, detailsX + detailsW, detailsY + detailsH, 0xCC252525);
        context.drawTextWithShadow(textRenderer, Text.literal("Details"), detailsX + 10, detailsY + 10, 0xFFFFFFFF);

        if (selectedModule != null) {
            context.drawTextWithShadow(textRenderer, Text.literal(selectedModule.getName()), detailsX + 10, detailsY + 38, 0xFFE0E0E0);
            context.drawTextWithShadow(textRenderer, Text.literal(selectedModule.getDescription()), detailsX + 10, detailsY + 58, 0xFF8AB4F8);
            int settingY = detailsY + 88;
            for (var setting : selectedModule.getSettings()) {
                context.drawTextWithShadow(textRenderer, Text.literal(setting.getName()), detailsX + 10, settingY, 0xFFFFFFFF);
                settingY += 18;
            }
        } else {
            context.drawTextWithShadow(textRenderer, Text.literal("Select a module to inspect it"), detailsX + 10, detailsY + 38, 0xFF8AB4F8);
        }
    }

    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (button != 0) {
            return false;
        }

        int x = 24;
        int y = 24;
        int sidebarX = x + 14;
        int sidebarY = y + 70;
        int sidebarW = 122;
        for (Category category : categories) {
            int entryY = sidebarY + 32 + (categories.indexOf(category) * 28);
            if (mouseX >= sidebarX + 8 && mouseX <= sidebarX + sidebarW - 8 && mouseY >= entryY && mouseY <= entryY + 22) {
                selectedCategory = category;
                selectedModule = null;
                refreshModules();
                return true;
            }
        }

        int listX = sidebarX + sidebarW + 16;
        int listY = y + 70;
        int listW = 260;
        int offset = 0;
        for (Module module : visibleModules) {
            int itemY = listY + 36 + offset;
            if (mouseX >= listX + 8 && mouseX <= listX + listW - 8 && mouseY >= itemY && mouseY <= itemY + 22) {
                selectedModule = module;
                module.toggle();
                return true;
            }
            offset += 28;
        }

        return false;
    }

    private void refreshModules() {
        visibleModules.clear();
        visibleModules.addAll(ModuleManager.getModulesByCategoryAndQuery(selectedCategory, searchQuery));
        if (visibleModules.isEmpty()) {
            selectedModule = null;
        } else if (selectedModule == null || selectedModule.getCategory() != selectedCategory) {
            selectedModule = visibleModules.getFirst();
        }
    }
}
