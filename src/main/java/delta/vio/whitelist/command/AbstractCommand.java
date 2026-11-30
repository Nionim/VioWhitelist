package delta.vio.whitelist.command;

import org.bukkit.command.CommandSender;
import java.util.ArrayList;
import java.util.List;

public abstract class AbstractCommand {

	private final String name;
	private final String permission;
	private final boolean consoleOnly;
	private final List<AbstractCommand> subCommands = new ArrayList<>();

	public AbstractCommand(final String name) {
		this.name = name;
		this.permission = "";
		this.consoleOnly = false;
	}

	public AbstractCommand(final String name, final String permission) {
		this.name = name;
		this.permission = permission;
		this.consoleOnly = false;
	}

	public AbstractCommand(final String name, final boolean consoleOnly) {
		this.name = name;
		this.permission = "";
		this.consoleOnly = consoleOnly;
	}

	public AbstractCommand(final String name, final String permission, final boolean consoleOnly) {
		this.name = name;
		this.permission = permission;
		this.consoleOnly = consoleOnly;
	}

	public String commandName() {
		return this.name;
	}

	public boolean hasPermission(CommandSender sender) {
		if (permission.isEmpty()) return true;
		return sender.hasPermission(permission);
	}

	protected abstract void execute(CommandSender sender, String[] args);

	public void run(CommandSender sender, String[] args) {
		if (this.hasPermission(sender)) this.execute(sender, args);
		else sender.sendMessage("No permissions for that! <"+this.permission+">");
	}

}
