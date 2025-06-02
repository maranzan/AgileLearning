package engine.model;

import java.awt.Color;
import java.awt.Polygon;


public class Skin {
	private Polygon p;
	private Color c;

	public Skin(Polygon p, Color c) {
		this.p = p;
		this.c = c;
	}
	
	public Polygon polygon() {
		return p;
	}
	
	public Color color() {
		return c;
	}
}
