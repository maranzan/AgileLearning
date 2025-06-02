package engine.model;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Polygon;

import engine.view.View;

public abstract class Avatar {
	View v;
	Entity e;

	Avatar(View v, Entity e) {
		this.v = v;
		this.e = e;
		e.avatar = this;
	}

	public abstract void render(Graphics2D g, float zoom);

}
