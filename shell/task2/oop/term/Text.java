package oop.term;

import oop.graphics.Canvas;
import oop.graphics.Font;
import oop.graphics.Graphics;
import oop.graphics.Color;

public class Text {
	
	StringBuilder[] text;
	Graphics g;
	Canvas canvas;
	Font font;
	Color textColor;
	int P_offset = 0;
	
	public Text(Canvas canvas) {
		this.canvas = canvas;
		
		//la taille de base du tableau doit alors combler au moins entierement la fenetre
		text = new StringBuilder[(canvas.getHeight())];
		for(int i=0; i<canvas.getHeight();i++) {
			text[i] = new StringBuilder();	
		}
	}
	
	
	public char delete(int x, int y) {
		char c = text[y].charAt(x);
		text[y].deleteCharAt(x);
		return c;
	}
	
	public void clear(int row) {
		if(row==-1) {
			text = new StringBuilder[(canvas.getHeight())];
			for(int i=0; i<canvas.getHeight();i++) {
				text[i] = new StringBuilder();
			}
		}
		else {
			text[row] = new StringBuilder();
		}
	}
	
	
	
	public void setGraphics(Graphics g) {
		this.g = g;
	}
	
	public void setColor(Color c) {
		textColor = c;
	}
	
	
	
	public void paint() {
		font = g.getFont();
		g.setColor(textColor);
		
		for (int i = 0; i < text.length; i++) {
			g.drawString(getLine(i).toString(), font.getWidth("$ "), font.getHeight() * (i+1-P_offset));
		}
	}
	
	public void setOffset(int p) {
		this.P_offset = p;
	}
	
	
	
	
	public String getLine(int row) {
		return text[row].toString();
	}
	
	
	
	
	public void insert(int col, int row, char c) {
		text[row].insert(col, c);
		
		boolean toLong = true;
		while(toLong) {
			if(font.getWidth(getLine(row)+font.getWidth("$ "))>canvas.getWidth()) {
				text[row+1].insert(0,text[row].charAt(text[row].length()-1));
				text[row].deleteCharAt(text[row].length()-1);
				}
			else {
				toLong=false;
			}
		}
		
		}
}
