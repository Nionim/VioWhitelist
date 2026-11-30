package delta.vio.whitelist.command;

import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.bukkit.permissions.Permission;
import org.bukkit.permissions.PermissionDefault;
import org.bukkit.plugin.PluginManager;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public abstract class AbstractCommand {

	private final String name;
	private final String permission;
	private final boolean consoleOnly;
	private final List<AbstractCommand> subCommands = new ArrayList<>();

	public AbstractCommand(final String name) {
		this(name, "", false);
	}

	public AbstractCommand(final String name, final String permission) {
		this(name, permission, false);
	}

	public AbstractCommand(final String name, final boolean consoleOnly) {
		this(name, "", consoleOnly);
	}

	public AbstractCommand(final String name, final String permission, final boolean consoleOnly) {
		this.name = name;
		this.permission = permission;
		this.consoleOnly = consoleOnly;

		if (!this.permission.isEmpty())
			registerPermission(this.permission);
	}

	public String commandName() {
		return this.name;
	}

	private void registerPermission(String permission) {
		PluginManager manager = Bukkit.getPluginManager();

		if (manager.getPermission(permission) == null)
			manager.addPermission(new Permission(permission, PermissionDefault.OP));

		String current = permission;
		int dotIndex;
		while ((dotIndex = current.lastIndexOf('.')) != -1) {
			String node = current.substring(0, dotIndex) + ".*";
			Permission nodePermission = manager.getPermission(node);

			if (nodePermission == null) {
				Map<String, Boolean> children = new HashMap<>();
				children.put(permission, true);
				manager.addPermission(new Permission(node, PermissionDefault.OP, children));
			} else {
				nodePermission.getChildren().put(permission, true);
				nodePermission.recalculatePermissibles();
			}

			current = current.substring(0, dotIndex);
		}
	}


	public boolean hasPermission(CommandSender sender) {
		if (permission.isEmpty()) return true;
		return sender.hasPermission(permission);
	}

	protected abstract void execute(CommandSender sender, String[] args);

	public void run(CommandSender sender, String[] args) {
		if (this.hasPermission(sender)) this.execute(sender, args);
		else if (this.consoleOnly) sender.sendMessage("This command only for console!");
		else sender.sendMessage("No permissions for that! <"+this.permission+">");
	}

}
