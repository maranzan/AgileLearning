package engine.view;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Polygon;

import engine.model.Entity;

public abstract class Avatar {
	View v;
	protected Entity e;
	protected double posX;
	protected double posY;

	protected Avatar(View v, Entity e) {
		this.v = v;
		this.e = e;
		e.avatar = this;
	}
	
	public double posX() {
		return posX;
	}
	
	public double posY() {
		return posY;
	}

	public abstract void render(Graphics2D g, float zoom);

}
