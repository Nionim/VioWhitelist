package delta.vio.whitelist.command;

import java.util.ArrayList;
import java.util.List;

public abstract class AbstractCommand {

	private final String name;
	private final String permission;
	private final List<AbstractCommand> subCommands = new ArrayList<>();

	public AbstractCommand(final String name) {
		this.name = name;
		this.permission = "";
	}

}
