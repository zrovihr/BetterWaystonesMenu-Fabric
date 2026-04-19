package fr.loxoz.mods.betterwaystonesmenu.gui.screen;

import fr.loxoz.mods.betterwaystonesmenu.BetterWaystonesMenu;
import fr.loxoz.mods.betterwaystonesmenu.compat.tooltip.ITooltipProviderParent;
import fr.loxoz.mods.betterwaystonesmenu.compat.tooltip.PositionedTooltip;
import fr.loxoz.mods.betterwaystonesmenu.compat.tooltip.TooltipPos;
import net.blay09.mods.waystones.menu.WaystoneSelectionMenu;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;

public abstract class AbstractBetterWaystoneScreen extends AbstractContainerScreen<WaystoneSelectionMenu> implements ITooltipProviderParent {
    public static int WAYSTONE_NAME_MAX_WIDTH = 260;
    public static int CONTENT_WIDTH = 200;
    public static int BTN_GAP = 2;
    public static int UI_GAP = 8;
    public static final ResourceLocation MENU_TEXTURE = ResourceLocation.fromNamespaceAndPath(BetterWaystonesMenu.MOD_ID , "textures/gui/menu.png");
    public static float menuHeightScale = 0.66f;

    public AbstractBetterWaystoneScreen(WaystoneSelectionMenu container, Inventory playerInventory, Component title) {
        super(container, playerInventory, title);
        menuHeightScale = (float) BetterWaystonesMenu.inst().config().menuHeightScale;
    }

    protected void renderChildrenTooltip(@NotNull GuiGraphics guiGraphics, int mouseX, int mouseY) {
        for (var provider : getTooltips()) {
            renderPositionedTooltip(provider, guiGraphics, mouseX, mouseY);
        }
    }

    protected BetterWaystonesMenu inst() { return BetterWaystonesMenu.inst(); }

    protected void drawVersionInfo(GuiGraphics guiGraphics) {
        // In Fabric, we don't have getModInfo() from Forge, we use FabricLoader
        String version = net.fabricmc.loader.api.FabricLoader.getInstance().getModContainer(BetterWaystonesMenu.MOD_ID)
                .map(m -> m.getMetadata().getVersion().getFriendlyString()).orElse("unknown");
        guiGraphics.drawString(font, String.format("Better Waystones Menu v%s", version), 32, height - font.lineHeight - UI_GAP, 0x33ffffff);
    }

    protected void renderPositionedTooltip(PositionedTooltip tooltip, GuiGraphics guiGraphics, int mouseX, int mouseY) {
        TooltipPos pos = tooltip.getTooltipPos(mouseX, mouseY);
        guiGraphics.renderTooltip(font, tooltip.getTooltipComponents(), Optional.empty(), pos.x(), pos.y());
    }

    @Override
    protected void containerTick() {
        super.containerTick();
        float mhs = (float) BetterWaystonesMenu.inst().config().menuHeightScale;
        if (mhs != menuHeightScale) {
            menuHeightScale = mhs;
            //noinspection ConstantConditions
            init(minecraft, width, height);
        }
    }

    @Override
    public boolean mouseDragged(double mouseX, double mouseY, int button, double deltaX, double deltaY) {
        if (getFocused() != null && isDragging() && button == 0) {
            if (getFocused().mouseDragged(mouseX, mouseY, button, deltaX, deltaY)) return true;
        }
        return super.mouseDragged(mouseX, mouseY, button, deltaX, deltaY);
    }

    @Override
    protected void renderBg(@NotNull GuiGraphics guiGraphics, float delta, int mouseX, int mouseY) {}
}
