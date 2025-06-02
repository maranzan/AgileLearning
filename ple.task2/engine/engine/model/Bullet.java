package engine.model;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Polygon;
import java.awt.geom.AffineTransform;
import engine.view.View;

public class Bullet extends Entity {
	int deathTimer = 100000;
	boolean targetMode = false;

	public Bullet(Model m, int x, int y, int o) {
		super(m, x, y, o);
		posX = x;
		posY = y;
		double angleInRadians = Math.toRadians(m_orientation - 90);
		speedX = -Math.sin(angleInRadians);
		speedY = Math.cos(angleInRadians);
		gravity = 1;
		avatar = new BulletAvatar(m_model.view(),this);
	}

	@Override
	protected void subTick(int ms) {
		deathTimer -= ms;
		if (deathTimer < 0) {
			die();
			// m_model.removeAt(this);
		}
	}

	public void subCollision(Entity e) {
		/*
		 * if(!e.getClass().equals(getClass())) { die(); }
		 */
		die();

	}

	public void die() {
		speedX = 0;
		speedY = 0;
	}

	public void speed(int x, int y) {
		// vitesse constante
	}

	@Override
	public Avatar avatar() {
		avatar = new BulletAvatar(m_model.view(),this);
		return (Avatar) avatar;
	}

	private class BulletAvatar extends Avatar {
		Polygon triangle;

		BulletAvatar(View v, Entity e) {
			super(v, e);
			Polygon triangle = new Polygon();

			int cellsize = m_model.pxPerMeter();
			int y1 = 0, x1 = cellsize / 5;
			int y2 = cellsize / 5, x2 = -cellsize / 5;
			int y3 = -cellsize / 5, x3 = -cellsize / 5;

			triangle.addPoint(x1, y1);
			triangle.addPoint(x2, y2);
			triangle.addPoint(x3, y3);
		}

		@Override
		public void render(Graphics2D g, float zoom) {
			double d = orientation();
			double rot = Math.toRadians(d);
			Color oldColor = g.getColor();
			AffineTransform saved = g.getTransform();
			g.translate(posX, posY);
			g.rotate(rot);
			g.setColor(java.awt.Color.RED);
			g.fillPolygon(triangle);
			g.setTransform(saved);
			g.setColor(oldColor);

		}
	}
}
