package game;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Polygon;
import java.awt.geom.AffineTransform;
import java.util.Iterator;
import java.util.LinkedList;

import engine.IModel;
import engine.model.Entity;
import engine.model.Avatar;
import engine.view.View;
import oop.graphics.Canvas;

public class View0 extends View {
	
	LinkedList<Avatar> listA;

	public View0(Canvas canvas, IModel model) {
		super(canvas, model);
		listA = new LinkedList();
	}

	public void focus(int px, int py) {
		super.px = px;
		super.py = py;
	}

	public void move(double x, double y) {
		// pas de mouvement venant des touches
	}

	

	public void subPaint(Graphics2D g, double x, double y, float zoom) {
		g.setColor(java.awt.Color.WHITE);
		p = m_model.player();
		Iterator i = listA.iterator();
		g.scale(zoom, zoom);
		while (i.hasNext()) {
			Avatar a = (Avatar) i.next();
			if(a != null) {
				a.render(g, zoom);
			}
			
		}
		

	}

	@Override
	public void tick(int ms) {
		oX = -m_model.player().posX() * m_model.pxPerMeter() + m_canvas.getWidth() / 2;
		oY = -m_model.player().posY() * m_model.pxPerMeter() + m_canvas.getHeight() / 2;

	}

	@Override
	public void birth(Entity e) {
		listA.add(e.avatar());
		
	}

	@Override
	public void death(Entity e) {
		// TODO Auto-generated method stub
		
	}

}
