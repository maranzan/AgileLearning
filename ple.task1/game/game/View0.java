package game;

import java.awt.Graphics2D;
import java.awt.Polygon;
import java.awt.geom.AffineTransform;
import java.util.Iterator;

import engine.IModel;
import engine.model.Bullet;
import engine.model.Entity;
import engine.model.Player;
import engine.view.View;
import oop.graphics.Canvas;

public class View0 extends View{
	boolean followPlayer = false;
	public View0(Canvas canvas, IModel model) {
		super(canvas, model);
	}

	public void focus(int px, int py) {
		  super.px = px;
		  super.py = py;
	  }
	

	protected void paintEntity(Graphics2D g, Entity p, int x, int y, Polygon pg) {
	    int d = p.orientation();
	    double rot = Math.toRadians(d);
	    AffineTransform saved = g.getTransform();
	    g.translate(x, y);
	    g.rotate(rot);
	    g.fillPolygon(pg);
	    g.setTransform(saved);
	  }
	@Override
	  public void paint(Canvas canvas, Graphics2D g) {
		  g.setColor(java.awt.Color.GRAY);
		  g.fillRect(0, 0,canvas.getWidth(),canvas.getHeight());
		  int posXPlayer = 0;
		  int posYPlayer = 0;
		  if(followPlayer) {
			  oX = (int)m_model.player().col()-canvas.getWidth()/2;
			  oY = (int)m_model.player().row()-canvas.getHeight()/2;

			  //posXPlayer = distXpx((int)m_model.player().col())-canvas.getWidth()/2;
			  //posYPlayer = distYpx((int)m_model.player().row())-canvas.getHeight()/2;		    
		  }
		  super.paint(g, -(oX-posXPlayer), -(oY-posYPlayer), zoom);
		  debugMode(canvas, g);
		  
		  
	      g.setColor(java.awt.Color.WHITE);
	      p = m_model.player();
	      Iterator i = m_model.entities();
	      while(i.hasNext()) {
	    	  Entity e = (Entity) i.next();
	    	  paintEntity(g,e,(int)e.col(),(int)e.row(),e.skin());
	      }
	      if(followPlayer) {
			  super.paint(g, -posXPlayer+canvas.getWidth()/2, -posYPlayer+canvas.getHeight()/2, zoom);
		  }
	      super.paint(g, oX, oY, zoom);
	      
	  }




}
