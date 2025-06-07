package game;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Polygon;
import java.awt.geom.AffineTransform;
import java.util.Iterator;
import java.util.LinkedList;

import Avatars.*;
import engine.IModel;
import engine.model.Entity;
import engine.view.Avatar;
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
		oX = -((Avatar)m_model.player().avatar).posX() * m_model.pxPerMeter() * zoom + m_canvas.getWidth() / 2;
		oY = -((Avatar) m_model.player().avatar).posY()* m_model.pxPerMeter() * zoom  + m_canvas.getHeight() / 2;

	}

	@Override
	public void birth(Entity e) {
		Avatar a = null;
		switch(e.getClass().getSimpleName()) {
		case "Player":
			a = new PlayerAvatar(this,e);
			break;
		case "Bullet":
			a = new BulletAvatar(this,e);
			break;
		case "BotDoll":
			a = new BotAvatar(this,e);
			break;
			
		}
		
		if(a != null) {
			listA.add(a);
			e.avatar = a;
		}
		
		
	}

	@Override
	public void death(Entity e) {
		System.out.println("je meurs"+e.getClass().getSimpleName());

		listA.remove(e.avatar);
		
	}

}
