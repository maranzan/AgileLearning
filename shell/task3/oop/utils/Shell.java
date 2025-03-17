/*
 *  Copyright (C) Pr. Olivier Gruber <olivier dot gruber at acm dot org>
 *  
 *  This program is free software: you can redistribute it and/or modify
 *  it under the terms of the GNU General Public License as published by
 *  the Free Software Foundation, either version 3 of the License, or
 *  (at your option) any later version.
 *
 *  This program is distributed in the hope that it will be useful,
 *  but WITHOUT ANY WARRANTY; without even the implied warranty of
 *  MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 *  GNU General Public License for more details.
 *
 *  You should have received a copy of the GNU General Public License
 *  along with this program.  If not, see <http://www.gnu.org/licenses/>.
 *
 */
package oop.utils;

import oop.shell.IRegistry;
import oop.shell.IShell;
import oop.shell.ITerminal;
import oop.streams.VirtualKeyCodes;
import oop.tasks.Task;
import shell.task3.Commands.*;

public class Shell implements IShell {
	ITerminal m_term;
	String m_history[];
	String prompt = "$ ";
	Listener listener;
	int PosX = 0;
	int PosY = 0;
	StringBuilder line = new StringBuilder();
	public Environment env = new Environment();
	Dicommand dicommand = new Dicommand(this);
	int upAble = 0;
	int uped = 0;
	int hist_pos = 0;

	/*
	 * DO NOT MODIFY THE SIGNATURE OF THIS CONSTRUCTOR
	 */
	public Shell(ITerminal term, int capacity) {
		m_history = new String[capacity];
		m_term = term;
		Task task3 = Task.task();
		task3.post(new Runnable() {
		    public void run() { 
		    	typed('$');
				typed(' ');
		    }
		  }, 10);
	}

	@Override
	public void pressed(int keyCode, char keyChar) {
		switch (keyCode) {
		case VirtualKeyCodes.VK_BACK_SPACE:
			if (upAble > 0 || PosX > 2) {
				m_term.backspace();
				if (PosX > 2) {
					line.deleteCharAt(PosX - 1);
					PosX = m_term.column();

				}
				PosX = m_term.column();
				PosY = m_term.row();
			}
			break;

		case VirtualKeyCodes.VK_DELETE:
			m_term.delete();
			if (PosX < line.length()) {
				line.deleteCharAt(PosX);
			}
			PosX = m_term.column();
			PosY = m_term.row();
			break;

		case VirtualKeyCodes.VK_ENTER:
			m_term.enter();
			for (int i = m_history.length - 1; i > 0; i--) {
				m_history[i] = m_history[i - 1];
			}
			StringBuilder lineTemp = line;
			lineTemp.delete(0, 2);
			m_history[0] = lineTemp.toString();
			line = new StringBuilder();
			executeCmd(m_history[0]);
			env = dicommand.set_name.getE();
			hist_pos = 0;
			uped = 0;
			PosX = m_term.column();
			PosY = m_term.row();
			upAble = 0;
			typed('$');
			typed(' ');
			break;
		case VirtualKeyCodes.VK_DOWN:
			char[] cha;
			if (uped > 0) {
				uped--;
				m_term.down();
				typed('$');
				typed(' ');
				PosX = m_term.column();
				PosY = m_term.row();
			}
			else if(hist_pos-2>=0 && m_history[hist_pos-2]!=null){
				
				m_term.clear(PosY);
				PosX = m_term.column();
				line.delete(0, line.length());
				if(hist_pos>0) {
					hist_pos--;
					cha = m_history[hist_pos-1].toCharArray();
				}
				else {
					cha = new char[0];
				}
				
				m_term.insert('$');
				line.append('$');
				m_term.insert(' ');
				line.append(' ');
				for(int i = 0; i<cha.length; i++) {
					m_term.insert(cha[i]);
					line.append(cha[i]);
				}
			}
			else {
				m_term.clear(PosY);
				PosX = m_term.column();
				line.delete(0, line.length());
				cha = new char[0];
				m_term.insert('$');
				line.append('$');
				m_term.insert(' ');
				line.append(' ');
				for(int i = 0; i<cha.length; i++) {
					m_term.insert(cha[i]);
					line.append(cha[i]);
				}
			}
			PosX = m_term.column();
			break;
		case VirtualKeyCodes.VK_UP:
			if (upAble-uped > 0) {
				uped++;
				m_term.up();
				PosX = m_term.column();
				PosY = m_term.row();
			}
			else if(m_history[hist_pos]!=null){
				m_term.clear(PosY);
				line.delete(0, line.length());
				cha = m_history[hist_pos].toCharArray();
				hist_pos++;
				m_term.insert('$');
				line.append('$');
				m_term.insert(' ');
				line.append(' ');
				for(int i = 0; i<cha.length; i++) {
					m_term.insert(cha[i]);
					line.append(cha[i]);
				}
			}

			break;
		case VirtualKeyCodes.VK_RIGHT:
			if (PosX == line.length()) {
				upAble++;
			}
			m_term.right();
			PosX = m_term.column();
			PosY = m_term.row();
			break;
		case VirtualKeyCodes.VK_LEFT:
			if (PosX > 0) {
				m_term.left();
				PosX = m_term.column();
				PosY = m_term.row();
			} else if (upAble > 0) {
				upAble--;
				m_term.left();
				PosX = m_term.column();
				PosY = m_term.row();
			}
			break;
		case VirtualKeyCodes.VK_HOME:
			m_term.setCursor(PosY, 2);
			PosX = 0;
			PosY = m_term.row();
			break;
			
		case VirtualKeyCodes.VK_END:
			m_term.setCursor(PosY, line.length());
			PosX = m_term.column();
			PosY = m_term.row();
		}

	}

	@Override
	public void released(int keyCode, char keyChar) {
		//
	}

	@Override
	public void typed(char keyChar) {
		line.insert(PosX, keyChar);
		m_term.insert(keyChar);
		PosX = m_term.column();
		if (PosX == 0) {
			upAble++;
		}

	}

	@Override
	public String prompt(String prompt) {
		String previous = prompt();
		this.prompt = prompt;
		return previous;
	}

	@Override
	public String prompt() {
		return prompt;
	}

	@Override
	public String[] history() {
		return m_history;
	}

	@Override
	public String line() {
		return line.toString();
	}

	@Override
	public String valueOf(String name) {
		return env.get(name);
	}

	@Override
	public void set(Listener l) {
		listener = l;
	}

	@Override
	public void set(IRegistry reg) {
		// Empty implementation is ok for now,
		// this is ignored in task3
	}

	public void executeCmd(String cmd) {
		String[] Args = cmd.split(" ");
		ICommands c = dicommand.getCmd(Args[0]);
		if (!(c == null)) {
			c.execute(this, m_term, Args);
		} else {
			c = new Unknown();
			c.execute(this, m_term, Args);
		}
		PosX = m_term.column();
		PosY = m_term.row();
	}

}
