package engine.model;

import java.awt.Color;
import java.awt.Polygon;


public class Avatar {
	private Polygon p;
	private Color c;

	public Avatar(Polygon p, Color c) {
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
