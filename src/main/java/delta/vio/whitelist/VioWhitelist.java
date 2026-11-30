package delta.vio.whitelist;

import delta.vio.whitelist.command.WlCommand;
import delta.vio.whitelist.wl.LoginEvent;
import org.bukkit.plugin.java.JavaPlugin;

public final class VioWhitelist extends JavaPlugin {

    private static VioWhitelist instance;

	public static VioWhitelist getInstance() {
		return instance;
	}

    @Override
    public void onEnable() {
        instance = this;

        this.saveDefaultConfig();
        this.getCommand("viowl").setExecutor(new WlCommand());
        this.getCommand("viowl").setTabCompleter(new WlCommand());
        this.getServer().getPluginManager().registerEvents(new LoginEvent(), this);
	}

}
