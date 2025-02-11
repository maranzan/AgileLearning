package shell.task3.Commands;

import java.util.HashMap;
import java.util.Map;

import oop.utils.Environment;
import oop.utils.Shell;

public class Dicommand {
	Map<String, ICommands> dico = new HashMap<>();
	Clear clear = new Clear();
	CR7 cr7 = new CR7();
	Echo echo;
	History history = new History();
	Env env;
	public Set_name set_name;
	Cmd cmd = new Cmd(dico);
	Shell s;
	Unset unset;

	public Dicommand(Shell s) {
		this.s = s;

		dico.put("clear", clear);
		dico.put("CR7", cr7);
		echo = new Echo(s.env);
		dico.put("echo", echo);
		dico.put("history", history);

		env = new Env(s.env);
		dico.put("env", env);
		dico.put("cmd", cmd);

		set_name = new Set_name(s.env);
		dico.put("set", set_name);

		unset = new Unset(s.env);
		dico.put("unset", unset);
	}

	public ICommands getCmd(String s) {
		this.s.env = set_name.e;
		return dico.get(s);
	}

	public void setShell(Shell s) {
		this.s = s;
	}
}
