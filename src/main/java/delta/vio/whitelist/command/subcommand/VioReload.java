package delta.vio.whitelist.command.subcommand;

import delta.vio.whitelist.Utils.CmdUtil;
import delta.vio.whitelist.Utils.Senders;
import delta.vio.whitelist.VioWhitelist;
import delta.vio.whitelist.wl.WLUtils;
import org.bukkit.command.CommandSender;

import static delta.vio.whitelist.Utils.Senders.send;
import static delta.vio.whitelist.wl.WLUtils.MSG;

public class VioReload implements CmdUtil {

    @Override
    public String Name() { return "reload";}

    @Override
    public boolean hasPerm(CommandSender sender) {return sender.hasPermission("viowl.Reload");}

    @Override
    public void CmdUse(CommandSender sender, String[] args) {
        if (sender.hasPermission("viowl.Reload")) {
            VioWhitelist.getInstance().reloadConfig();
            send(sender, MSG.getString("Reloaded"));
            WLUtils.instance = null;
            WLUtils.instance = new WLUtils();
        } else {
            Senders.noPerms(sender);
        }
    }
}
