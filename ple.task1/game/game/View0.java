package game;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Polygon;
import java.awt.geom.AffineTransform;
import java.util.Iterator;

import engine.IModel;
import engine.model.Bullet;
import engine.model.Entity;
import engine.model.Player;
import engine.model.Avatar;
import engine.view.View;
import oop.graphics.Canvas;

public class View0 extends View {

	public View0(Canvas canvas, IModel model) {
		super(canvas, model);
	}

	public void focus(int px, int py) {
		super.px = px;
		super.py = py;
	}
	
	public void move(double x, double y) {
		oX -= x;
		oY -= y;
	}

	protected void paintEntity(Graphics2D g, Entity p, int x, int y, Avatar skin) {
		double d = p.orientation();
		double rot = Math.toRadians(d);
		Color oldColor = g.getColor();
		AffineTransform saved = g.getTransform();
		g.translate(x, y);
		g.rotate(rot);
		g.setColor(skin.color());
		g.fillPolygon(skin.polygon());
		g.setTransform(saved);
		g.setColor(oldColor);
	}

	public void subPaint(Graphics2D g, double x, double y, float zoom) {
		g.setColor(java.awt.Color.WHITE);
		p = m_model.player();
		Iterator i = m_model.entities();
		while (i.hasNext()) {
			
			Entity e = (Entity) i.next();
			paintEntity(g, e, (int) (e.posX() * m_model.pxPerMeter()), (int) (e.posY() * m_model.pxPerMeter()), e.skin());

		}

	}

	@Override
	public void tick(int ms) {
		//rien
		
	}

}
