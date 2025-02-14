package shell.task3.Commands;

import oop.shell.IShell;
import oop.shell.ITerminal;

public interface ICommands {
	
	void execute(IShell s, ITerminal t, String[] Args);
}
