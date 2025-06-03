package Avatars;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Polygon;
import java.awt.geom.AffineTransform;

import engine.brain.WalkerBot;
import engine.model.Entity;
import engine.view.Avatar;
import engine.view.View;

public class BotAvatar extends Avatar{
	public Color color;

	public BotAvatar(View v, Entity e) {
		super(v, e);
		e.avatar = this;
		color = java.awt.Color.BLUE;
		
	}

	double zoom;

	@Override
	public void render(Graphics2D g, float zoom) {
		if(e.bot.getClass().getSimpleName().equals("WalkerBot")) {
			color = java.awt.Color.CYAN;

		}
		if(e.bot.getClass().getSimpleName().equals("TrackerBot")) {
			color = java.awt.Color.GREEN;

		}
		this.zoom = zoom;
		double d = e.orientation();
		double rot = Math.toRadians(d);
		Color oldColor = g.getColor();
		AffineTransform saved = g.getTransform();
		g.translate(e.posX * e.m_model.pxPerMeter(), e.posY * e.m_model.pxPerMeter());
		g.rotate(rot);
		g.setColor(color);
		g.fillPolygon(triangle());
		g.setTransform(saved);
		g.setColor(oldColor);

	}

	private Polygon triangle() {
		Polygon triangle;

		triangle = new Polygon();

		int cellsize = e.m_model.pxPerMeter();
		int y1 = 0, x1 = cellsize / 3;
		int y2 = cellsize / 3, x2 = -cellsize / 3;
		int y3 = -cellsize / 3, x3 = -cellsize / 3;

		triangle.addPoint(x1, y1);
		triangle.addPoint(x2, y2);
		triangle.addPoint(x3, y3);

		return triangle;
	}
}
