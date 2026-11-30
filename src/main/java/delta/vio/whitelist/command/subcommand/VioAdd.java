package delta.vio.whitelist.command.subcommand;

import delta.vio.whitelist.Utils.Senders;
import delta.vio.whitelist.VioWhitelist;
import delta.vio.whitelist.command.AbstractCommand;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.ConfigurationSection;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import static delta.vio.whitelist.wl.WLUtils.MSG;
import static delta.vio.whitelist.wl.WLUtils.config;

public class VioAdd extends AbstractCommand {

	public VioAdd() {
		super("add", "violet.whitelist.add");
	}

	@Override
	protected void execute(CommandSender sender, String[] args) {
		if (args.length < 2 || args[1].isEmpty()) {
			Senders.send(sender, MSG.getString("Type-PName"));
			return;
		}

		String player = args[1].toLowerCase();
		ConfigurationSection playersList = config.getConfigurationSection("Whitelist");
		List<String> players = Objects.requireNonNull(playersList).getStringList("players")
			.stream()
			.map(String::toLowerCase)
			.collect(Collectors.toList());

		if (!players.contains(player)) {
			players.add(player);
			playersList.set("players", players);
			VioWhitelist.getInstance().saveConfig();
			VioWhitelist.getInstance().reloadConfig();
			Senders.send(sender, Objects.requireNonNull(MSG.getString("Success-add")).replace("{player}", player));
		} else Senders.send(sender, Objects.requireNonNull(MSG.getString("Error-add")).replace("{player}", player));
	}
}
