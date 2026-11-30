package delta.vio.whitelist.command.subcommand;

import delta.vio.whitelist.command.AbstractCommand;
import org.bukkit.command.CommandSender;

import static delta.vio.whitelist.Utils.Senders.info;

public class VioHelp extends AbstractCommand {

	public VioHelp() {
		super("help", "violet.whitelist.help");
	}

	@Override
	protected void execute(CommandSender sender, String[] args) {
		info(sender, "&8>> &5/&fviowl - Main command\n\n" +
			"&8>> &5/&fviowl status <enable|disable>\n" +
			"&8>> &5/&fviowl add <player>\n" +
			"&8>> &5/&fviowl remove <player>\n" +
			"&8>> &5/&fviowl help\n" +
			"&8>> &5/&fviowl reload");
	}
}
