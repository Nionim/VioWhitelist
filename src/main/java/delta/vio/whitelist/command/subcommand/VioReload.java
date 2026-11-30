package delta.vio.whitelist.command.subcommand;

import delta.vio.whitelist.VioWhitelist;
import delta.vio.whitelist.command.AbstractCommand;
import delta.vio.whitelist.wl.WLUtils;
import org.bukkit.command.CommandSender;

import static delta.vio.whitelist.Utils.Senders.send;
import static delta.vio.whitelist.wl.WLUtils.MSG;

public class VioReload extends AbstractCommand {

	public VioReload() {
		super("reload", "violet.whitelist.reload");
	}

	@Override
	protected void execute(CommandSender sender, String[] args) {
		VioWhitelist.getInstance().reloadConfig();
		send(sender, MSG.getString("Reloaded"));
		WLUtils.instance = new WLUtils();
	}
}
