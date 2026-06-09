package tunersguild.strategy;

import ghidra.app.plugin.PluginInfo;
import ghidra.framework.plugintool.Plugin;
import ghidra.framework.plugintool.PluginTool;
import tunersguild.strategy.ui.StrategyExplorerPanel;

@PluginInfo(
    status = "Released",
    packageName = "TunersGuild",
    category = "Analysis",
    shortDescription = "ECU Map Dependency Analysis",
    description = "Advanced ECU map dependency and impact analysis tool",
    servicesRequired = {},
    servicesProvided = {}
)
public class TunersGuildPlugin extends Plugin {
    private StrategyExplorerPanel explorerPanel;

    public TunersGuildPlugin(PluginTool tool) {
        super(tool);
    }

    @Override
    protected void init() {
        explorerPanel = new StrategyExplorerPanel(tool);
        tool.showComponentProvider(explorerPanel, true);
    }

    @Override
    public void dispose() {
        if (explorerPanel != null) {
            explorerPanel.closeComponent();
        }
    }
}
