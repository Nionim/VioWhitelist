package delta.vio.whitelist;

import delta.vio.whitelist.command.WlCommand;
import delta.vio.whitelist.wl.LoginEvent;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.plugin.java.JavaPlugin;

public final class VioWhitelist extends JavaPlugin {

	private static final String PERMISSION_PREFIX = "vwl";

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

        String startMSG = "&5By&6: &2Carde2"+"\n"+"&5For&6: &2Violett Project"+"\n"+"&5DS&6: &2https://discord.gg/MEBkvJbe4P";
        Bukkit.getConsoleSender().sendMessage(ChatColor.translateAlternateColorCodes('&', startMSG));
    }

    @Override
    public void onDisable() {
        Bukkit.getConsoleSender().sendMessage(ChatColor.translateAlternateColorCodes('&', "&8[&5DEVELOPER&8] &7Carde2&6: &dУдачи&6!"));
    }
}
