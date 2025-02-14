package oop.term;

import oop.graphics.Canvas;
import oop.graphics.Color;
import oop.graphics.Font;
import oop.graphics.Graphics;

public class Cursor {
	
	int CordX;
	int CordY;
	Graphics g;
	Text text;
	Canvas canvas;
	Font font;
	Color color;
	Color BackgroundColor;
	boolean visible = false;
	int P_offset = 0;
	
	
	public Cursor(int x, int y) {
		CordX = x;
		CordY = y;
		
	}
	
	public void Move(int x, int y) {
		
		if(CordY+y>=0 && text.getLine(CordY+y).length()<CordX) {
			CordX = text.getLine(CordY+y).length();
			CordY += y;
			}
		else if(CordY+y>=0) {
			CordY = CordY+y;
		}
		else {
			CordY = 0;
		}
		
		
		
		if(CordX>=text.getLine(CordY).length() && x == 1) {
			CordX = 0;
			CordY += 1;
		}
		else if(CordX == 0 && x == -1 && CordY>0) {
			CordY--;
			CordX=text.getLine(CordY).length();
		}
		else if(CordX+x>=0) {
			CordX = CordX+x;
		}
		else {
			CordX = 0;
		}
		
		canvas.repaint();
	}
	
	public void paint() {
		String s = text.getLine(CordY);
		if(visible) {
			g.setColor(color);
			
			//si le curseur est en bout de ligne
			if (s.length() <= CordX) {
				g.fillRect(font.getWidth(s+"$ "), (CordY-P_offset) * font.getHeight(), font.getWidth('F'), font.getHeight());
			}
			else {
				g.fillRect(cursor_pos_pix(text.getLine(CordY))+font.getWidth("$ "), (CordY-P_offset) * font.getHeight(), font.getWidth(s.charAt(CordX)), font.getHeight());
				g.setColor(BackgroundColor);
				StringBuilder c = new StringBuilder(1);
				c.append(s.charAt(CordX));
				g.drawString(c.toString(), cursor_pos_pix(text.getLine(CordY))+font.getWidth("$ "),(CordY+1-P_offset) * font.getHeight());
				
			}
		}
	}
	
	
	public void setGraphics(Graphics g) {
		this.g = g;
		font = g.getFont();
	}
	
	public void setText(Text t) {
		this.text = t;
	}
	
	public void setOffset(int p) {
		this.P_offset = p;
	}
	
	public void setCanvas(Canvas canvas) {
		this.canvas = canvas;
	}
	
	public void setColor(Color textColor, Color BackgroundColor) {
		color = textColor;
		this.BackgroundColor = BackgroundColor;
		
	}
	
	public int cursor_pos_pix(String text) {
		int res = 0;
		Font font = g.getFont();
		for (int i = 0; i < CordX; i++) {
			res += font.getWidth(text.charAt(i));
		}
		return res;
	}
	
	public void Goto_pix(int x, int y) {
		CordY = y/font.getHeight()+P_offset;
		CordX = 0;
		String s = text.getLine(CordY);
		
		while(cursor_pos_pix(s)<x-font.getWidth('c') && CordX<s.length()) {	
			  CordX++;
		}
		CordX-=2;
		if(CordX<0) {
			CordX = 0;
		}
	}
}
