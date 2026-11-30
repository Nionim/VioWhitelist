package delta.vio.whitelist.command;

import delta.vio.whitelist.command.subcommand.*;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;

import static delta.vio.whitelist.Utils.Senders.noCMD;

public class WlCommand implements CommandExecutor, TabCompleter {

	private final List<AbstractCommand> subCommands = new ArrayList<>();

	public WlCommand() {
		subCommands.add(new VioHelp());
		subCommands.add(new VioAdd());
		subCommands.add(new VioRemove());
		subCommands.add(new VioReload());
		subCommands.add(new VioToggle());
	}

	@Override
	public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
		if (args.length > 0) {
			for (AbstractCommand subCommand : subCommands) {
				if (!args[0].equalsIgnoreCase(subCommand.commandName())) continue;
				subCommand.run(sender, args);
				return true;
			}
		}

		noCMD(sender);
		return true;
	}

	@Override
	public List<String> onTabComplete(@NotNull CommandSender sender, @NotNull Command command, @NotNull String alias, @NotNull String[] args) {
		List<String> completions = new ArrayList<>();

		if (args.length == 1) {
			for (AbstractCommand subCommand : subCommands) {
				if (!(subCommand.hasPermission(sender))) continue;
				if (!subCommand.commandName().toLowerCase().startsWith(args[0].toLowerCase())) continue;
				completions.add(subCommand.commandName());
			}
		} else if (args.length == 2) {
			if (args[0].equalsIgnoreCase("add") || args[0].equalsIgnoreCase("remove"))
				completions.add("<nickname>");
			else if (args[0].equalsIgnoreCase("toggle"))
				completions.add("<enable/disable>");
		}

		return completions;
	}
}
