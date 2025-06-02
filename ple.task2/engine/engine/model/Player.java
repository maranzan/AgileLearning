package engine.model;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Polygon;
import java.awt.geom.AffineTransform;

import engine.IModel;
import engine.utils.Utils;
import engine.view.View;

public class Player extends Entity {
	double speedx = 0;
	double speedy = 0;
	

  public Player(Model m, int x, int y, int o) {
    super(m, x, y, o);
    m.setPlayer(this);
    gravity = 1;
    
  }
  
  
  @Override
  protected void subTick(int ms) {
  	//rien
  }
  
  public void subCollision(Entity e) {
	 // System.out.println("Aïe j'ai pri un gro "+e.getClass().getSimpleName()+" ca fé mal de ouf sa mere");
  }
  
  
  public void shoot() {
	  Bullet b = new Bullet(m_model,m_col,m_row,(int)m_orientation);
	  b.posX = posX;
	  b.posY = posY;
  }
  
  

@Override
public Avatar avatar() {
	avatar = new PlayerAvatar(m_model.view(),this);
    return (Avatar) avatar;
}

	private class PlayerAvatar extends Avatar {
		Polygon triangle;

		PlayerAvatar(View v, Entity e) {
			super(v, e);
			triangle = new Polygon();
			
			int cellsize = m_model.pxPerMeter();
		    int y1 = 0, x1 = cellsize/3;
		    int y2 = cellsize/3, x2 = -cellsize/3;
		    int y3 = -cellsize/3, x3 = -cellsize/3; 
		    
		   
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
			g.translate(posX*m_model.pxPerMeter()/zoom, posY*m_model.pxPerMeter()/zoom);
			g.rotate(rot);
			g.setColor(java.awt.Color.WHITE);
			g.fillPolygon(triangle);
			g.setTransform(saved);
			g.setColor(oldColor);
			
		}
		
	}








}
