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
import shell.task2.KeyListener;
import shell.task2.MouseListener;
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

  /*
   * DO NOT MODIFY THE SIGNATURE OF THIS CONSTRUCTOR
   */
  public Shell(ITerminal term, int capacity) {
    m_history = new String[capacity];
    m_term = term;
    
  }

  @Override
  public void pressed(int keyCode, char keyChar) {
	  if(keyCode == VirtualKeyCodes.VK_BACK_SPACE) {
	    	if(PosX>0) {
	    		PosX = m_term.column();
	    		line.deleteCharAt(PosX-1);
	    		
	    	}
	    }
	    else if(keyCode == VirtualKeyCodes.VK_DELETE) {
	    	if(PosX<line.length()) {
	    		line.deleteCharAt(PosX);
	    	}
	    }
	    else if(keyCode == VirtualKeyCodes.VK_ENTER) {
	    	for(int i = m_history.length -1 ;i>0 ;i--) {
	    		m_history[i]=m_history[i-1];
	    	}
	    	m_history[0] = line.toString();
	    	line = new StringBuilder();
	    	executeCmd(m_history[0]);
	    	env = dicommand.set_name.getE();
	    	PosX = m_term.column();
	    }
	  PosX = m_term.column();
	  PosY = m_term.row();
  }

  
  @Override
  public void released(int keyCode, char keyChar) {
	  //
	  }

  @Override
  public void typed(char keyChar) {
	  line.insert(PosX, keyChar);
	  PosX = m_term.column();
    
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
	  if(!(c == null)) {
		  c.execute(this, m_term, Args);
	  }
	  else {
		  c = new Unknown();
		  c.execute(this, m_term, Args);
	  }
	  PosX = m_term.column();
	  PosY = m_term.row();
  }


}
