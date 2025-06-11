package Avatars;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Polygon;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;
import java.awt.image.ImageObserver;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;

import engine.model.Entity;
import engine.model.Stunt.Rotation;
import engine.view.Avatar;
import engine.view.View;

public class PlayerAvatar extends Avatar {
	public Color color;


	public PlayerAvatar(View v, Entity e) {
		super(v, e);
	}

	double zoom;

	@Override
	public void render(Graphics2D g, float zoom) {
		posY = e.col() + 0.5;
		posX = e.row() + 0.5;
		double d = e.orientation();
		if (e.stunt.action() instanceof Rotation) {
			int angle = ((Rotation) e.stunt().action()).getR();
			int delta = (int) (e.orientation() - angle);
			while (delta > 180) {
				delta -= 360;
			}
			while (delta < -180) {
				delta += 360;
			}

			double prog = e.progression();
			d = e.orientation() - prog * delta;

		}
		this.zoom = zoom;
		double rot = Math.toRadians(d);
		Color oldColor = g.getColor();
		AffineTransform saved = g.getTransform();
		g.translate(posX * e.m_model.m_view.pxPerMeter(), posY * e.m_model.m_view.pxPerMeter());
		g.rotate(rot);
		g.setColor(java.awt.Color.WHITE);
		g.fillPolygon(triangle());
		g.setTransform(saved);
		g.setColor(oldColor);
	}

	private Polygon triangle() {
		Polygon triangle;

		triangle = new Polygon();

		int cellsize = e.m_model.m_view.pxPerMeter();
		int y1 = 0, x1 = cellsize / 3;
		int y2 = cellsize / 3, x2 = -cellsize / 3;
		int y3 = -cellsize / 3, x3 = -cellsize / 3;

		triangle.addPoint(x1, y1);
		triangle.addPoint(x2, y2);
		triangle.addPoint(x3, y3);

		return triangle;
	}
}
