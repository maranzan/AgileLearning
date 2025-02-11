package shell.task3.Commands;

import oop.shell.IShell;
import oop.shell.ITerminal;
import oop.utils.Environment;

public class Echo implements ICommands {
	Environment e;

	public Echo(Environment e) {
		this.e = e;
	}

	public void execute(IShell s, ITerminal t, String[] Args) {
		t.down();
		for (int j = 1; j < Args.length; j++) {
			t.insert(' ');
			if (Args[j].charAt(0) == '$') {
				String cmd = Args[j];
				cmd = cmd.substring(1);
				if (e.dico.containsKey(cmd)) {
					String value = e.get(cmd);
					for (int i = 0; i < value.length(); i++) {
						t.insert(value.charAt(i));
					}
				}
			} else {
				for (int i = 0; i < Args[j].length(); i++) {
					t.insert(Args[j].toCharArray()[i]);
				}

			}
			
		}
		t.down();
	}
}
