package engine.model;

import java.awt.Polygon;

import engine.IModel;
import engine.utils.Utils;

public class Player extends Entity {
	double speedx = 0;
	double speedy = 0;
	boolean targetMode = false;

  public Player(Model m, int x, int y, int o, boolean cont) {
    super(m, x, y, o, cont);
    m.setPlayer(this);
  }

  
  public void speed(int x,int y) {
	  speedx = x;
	  speedy = y;
  }
  
  public void moveEntity(int ms, int nerf) {
	  double sy = speedy*ms/nerf*m_model.pxPerMeter(1);
	  double sx = speedx*ms/nerf*m_model.pxPerMeter(1);
	  if(targetMode) {
		  sy = (Math.sin(m_orientation)*ms*m_model.pxPerMeter(1)/500);
		  sx = (Math.cos(m_orientation)*ms*m_model.pxPerMeter(1)/500);

	  }
	  System.out.println(gridX()+" : "+gridY());
	  super.move(sy,sx);
  }
  public void shoot() {
	  new Bullet(m_model,(int)m_row,(int)m_col,m_orientation,true);
  }
  
  public void target(boolean tar) {
	  targetMode = tar;
  }
  
  

@Override
public Polygon skin() {
	Polygon triangle = new Polygon();
	
	int cellsize = m_model.pxPerMeter(1);
    int y1 = 0, x1 = cellsize/3;
    int y2 = cellsize/3, x2 = -cellsize/3;
    int y3 = -cellsize/3, x3 = -cellsize/3; 
    
   
    triangle.addPoint(x1, y1);
    triangle.addPoint(x2, y2);
    triangle.addPoint(x3, y3);
    return triangle;
}

}
