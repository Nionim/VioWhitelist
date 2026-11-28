package delta.vio.whitelist.wl;

import delta.vio.whitelist.VioWhitelist;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.FileConfiguration;

import java.util.List;
import java.util.Objects;

public class WLUtils {

    public static WLUtils instance = new WLUtils();
    private final List<String> whitelisted;
    public static FileConfiguration config;
    public static ConfigurationSection MSG;

    public WLUtils() {
        instance = this;
        // Conf
        config = VioWhitelist.getInstance().getConfig();
        MSG = config.getConfigurationSection("Messages");
        // List
        whitelisted = Objects.requireNonNull(config.getConfigurationSection("Whitelist")).getStringList("players");

    }
}
