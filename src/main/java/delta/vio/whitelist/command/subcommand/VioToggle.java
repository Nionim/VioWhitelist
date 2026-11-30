package delta.vio.whitelist.command.subcommand;

import delta.vio.whitelist.Utils.Senders;
import delta.vio.whitelist.VioWhitelist;
import delta.vio.whitelist.command.AbstractCommand;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.ConfigurationSection;

import java.util.Objects;

import static delta.vio.whitelist.wl.WLUtils.MSG;
import static delta.vio.whitelist.wl.WLUtils.config;

public class VioToggle extends AbstractCommand {

	public VioToggle() {
		super("toggle", "violet.whitelist.toggle");
	}

	@Override
	protected void execute(CommandSender sender, String[] args) {
		if (args.length == 2 && (args[1].equalsIgnoreCase("enable") || args[1].equalsIgnoreCase("disable"))) {
			String status = args[1].toLowerCase();
			config.set("enable_disable", status);

			VioWhitelist.getInstance().saveConfig();
			VioWhitelist.getInstance().reloadConfig();
			Senders.send(sender, MSG.getString("Status-Changed") + status);
		} else Senders.state(sender);
	}
}
