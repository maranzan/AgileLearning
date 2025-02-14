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
package oop.term;

import oop.graphics.Canvas;
import oop.graphics.Graphics;
import oop.graphics.Color;
import oop.graphics.Font;
//import oop.graphics.Graphics.Colors;
import oop.shell.ITerminal;
import oop.tasks.Task;

public class Terminal implements ITerminal {

	Canvas canvas;
	Graphics g;
	Text text;
	Cursor cursor;
	String fontName;
	int fontSize;
	Listener listener;
	Font font;
	public boolean[] isInput;
	public int P_offset = 0;
    Color BackgroundColor = Graphics.Colors.black;
    Color textColor = Graphics.Colors.green;
    

	
  public Terminal(Canvas canvas, String fontName, int fontSize) {
	  
    this.canvas = canvas;
    this.fontName = fontName;
    this.fontSize = fontSize;
    
    isInput = new boolean[canvas.getHeight()];
    isInput[0]=true;
    for(int i=1;i<canvas.getHeight();i++) {
    	isInput[i]=false;
    }
    
    
    //debut d'initialisation du cursor, fin dans paint
    cursor = new Cursor(0, 0);
    cursor.setCanvas(canvas);
    
    text = new Text(canvas);
    text.setColor(textColor);
    
    cursor.setText(text);
    cursor.setColor(textColor, BackgroundColor);
    
    text = new Text(canvas);
    text.setColor(textColor);
    
  //affiche le curseur dès que possible
	Task task = Task.task();
	task.post(new Runnable() {
		public void run() {
			cursor.visible = !cursor.visible;
			canvas.repaint();
			Task.task().post(this, 500);
		}
	});
	Task task2 = Task.task();
	task2.post(new Runnable() {
		public void run() {
			isInput[cursor.CordY]=true;
			Task.task().post(this, 1);
		}
	});
	


    
  }
  
  /*
   * Sets the cursor at the given coordinates,
   * coordinates given in pixels on the canvas. 
   * To translate (x,y) in (row,column), one 
   * needs to use the font used to display 
   * the characters, because each characters has 
   * its own width, for a given font.
   */
  public void clicked(int x, int y) {
	  cursor.Goto_pix(x, y);
	  canvas.repaint();
	  }
  
  /*
   * Request this terminal to repaint itself
   * on the given canvas with the given graphics.
   */

  public void paint(Canvas canvas, Graphics g) {
	  
	this.g = g;
	cursor.setGraphics(g);
	text.setGraphics(g);
	
	font = g.getFont(fontName, Font.PLAIN, fontSize);
	
	
	//Fond de couleur BackgroundColor
	g.setColor(BackgroundColor);
	g.fillRect(0, 0, canvas.getWidth(), canvas.getHeight());
	g.setFont(font);
	
	text.setOffset(P_offset);
	text.paint();
	for(int i = 0; i<canvas.getHeight(); i++) {
		if(isInput[i]) {
			g.setColor(textColor);
			g.drawString("$ ", 0, font.getHeight()*(i+1-P_offset));
		}
	}
	
	cursor.setOffset(P_offset);
	cursor.setText(text);
	cursor.setGraphics(g);
	cursor.setColor(textColor, BackgroundColor);
	cursor.paint();
	
	
  }

  @Override
  public int ncols() {
    return 0;
  }

  @Override
  public int nrows() {
    return 0;
  }

  @Override
  public void setCursor(int row, int col) {
    cursor.CordX = col;
    cursor.CordY = row;
  }

  @Override
  public int column() {
    return cursor.CordX;
  }

  @Override
  public int row() {
    return cursor.CordY;
  }

  @Override
  public void left() {
    cursor.Move(-1,0);
    scrollDown();
  }

  @Override
  public void right() {
	  cursor.Move(1,0);
	  scrollDown();
  }

  @Override
  public void up() {
	  cursor.Move(0,-1);
	  scrollDown();
  }

  @Override
  public void down() {
	  cursor.Move(0,1);
	  scrollDown();
  }

  @Override
	public void delete() {
		if (cursor.CordX < text.getLine(cursor.CordY).length()) {
			char removed_char = text.delete(cursor.CordX, cursor.CordY);
			if (listener != null) {
				listener.deleted(cursor.CordX, cursor.CordY, removed_char);
			}
		}
		scrollDown();
		canvas.repaint();
	}

  @Override
	public void backspace() {
	  cursor.Move(-1, 0);
	  delete();
	  scrollDown();
		
	}

  @Override
  public void clear() {
    text.clear(-1);	//le -1 indique a text.clear de tout clear
    cursor.CordX = 0;
    cursor.CordY = 0;
    isInput[0]=true;
    for(int i=1;i<canvas.getHeight();i++) {
    	isInput[i]=false;
    }
    P_offset = 0;
    canvas.repaint();
  }

  @Override
  public void clear(int row) {
    text.clear(row);
    cursor.CordX = 0;
  }

  @Override
  public void enter() {
	  
	// System.out.println(text.getLine(cursor.CordY));
	 //cursor.Move(0,1);
	  scrollDown();
  }

  @Override
  public void insert(char c) {
    text.insert(column(), row(), c);
    cursor.Move(1, 0);
    scrollDown();
  }

  @Override
  public void set(Listener l) {
    this.listener = l;
  }
  
  void scrollDown() {
	  if(cursor.CordY-P_offset > (canvas.getHeight())/font.getHeight()-1) {
			P_offset++;
		}
  }
}
