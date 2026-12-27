package vexora.modules;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.network.PlayerListEntry;
import vexora.VexoraClient;
import vexora.core.Category;
import vexora.core.Module;
import vexora.core.Setting;
import vexora.ui.Icon;
import vexora.ui.Ui;
import vexora.ui.theme.Theme;

public class HudModule extends Module {
    private final Setting.Text title = add(new Setting.Text("Watermark", "VEXORA CLIENT"));
    private final Setting.Multi info = add(new Setting.Multi("Info", "FPS", "Ping", "Coordinates"));
    private final Setting.Slider x = add(new Setting.Slider("X", 6, 0, 600));
    private final Setting.Slider y = add(new Setting.Slider("Y", 6, 0, 400));
    private final Setting.Color color = add(new Setting.Color("Text Color", 0xFFFFFFFF));

    public HudModule() { super("HUD", Category.HUD, true); }

    @Override
    public void onHudRender(DrawContext ctx) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (!isEnabled() || mc.player == null || mc.options.hudHidden) return;
        List<String> lines = new ArrayList<>();
        lines.add(title.value + " | 0.0.2");
        if (info.selected.contains("FPS")) lines.add("FPS: " + mc.getCurrentFps());
        if (info.selected.contains("Ping") && mc.getNetworkHandler() != null) {
            PlayerListEntry e = mc.getNetworkHandler().getPlayerListEntry(mc.player.getUuid());
            if (e != null) lines.add("Ping: " + e.getLatency() + " ms");
        }
        if (info.selected.contains("Coordinates")) {
            lines.add(String.format("XYZ: %.1f %.1f %.1f", mc.player.getX(), mc.player.getY(), mc.player.getZ()));
        }
        int widest = 0;
        for (String s : lines) widest = Math.max(widest, Ui.width(s));
        // Clamp only what is drawn; the stored position survives a temporary window resize.
        int px = Math.max(3, Math.min((int) x.value, mc.getWindow().getScaledWidth() - widest - 15));
        int py = Math.max(2, Math.min((int) y.value, mc.getWindow().getScaledHeight() - lines.size() * 13));
        Theme look = VexoraClient.theme();
        for (int i = 0; i < lines.size(); i++) {
            // The first line is the watermark and carries the logo.
            int indent = i == 0 ? 11 : 0;
            Ui.panel(ctx, look, px - 3, py - 2, Ui.width(lines.get(i)) + indent + 6, 12, look.panel());
            if (i == 0) Ui.icon(ctx, Icon.LOGO, px, py - 1, 9, look.accent());
            Ui.text(ctx, lines.get(i), px + indent, py, color.argb);
            py += 13;
        }
    }
}
