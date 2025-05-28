package engine.model;

import java.awt.Polygon;

public class Bullet extends Entity {
	double speedx = 10;
	double speedy = 10;
	int deathTimer = 1000;
	boolean targetMode = false;

  public Bullet(Model m, int x, int y, int o, boolean cont) {
    super(m, x, y, o, cont);
  }

  
  public void speed(int x,int y) {
	  speedx = x;
	  speedy = y;
  }
  @Override
  public void moveEntity(int ms, int nerf) {
	  deathTimer-=ms;
	  double angleInRadians = Math.toRadians(m_orientation);

      // Calculer les composantes de mouvement
      double sy = Math.sin(angleInRadians) * ms * m_model.pxPerMeter(1) / 500;
      double sx = Math.cos(angleInRadians) * ms * m_model.pxPerMeter(1) / 500;
		  if (deathTimer<0) {
	  			//sy=0;
	  			//sx=0;
	  		}
		  super.move(sy*speedy,sx*speedx);
  }
  
  @Override
  public Polygon skin() {
  	Polygon triangle = new Polygon();
  	
  	int cellsize = m_model.pxPerMeter(1);
      int y1 = 0, x1 = cellsize/5;
      int y2 = cellsize/5, x2 = -cellsize/5;
      int y3 = -cellsize/5, x3 = -cellsize/5; 
      
     
      triangle.addPoint(x1, y1);
      triangle.addPoint(x2, y2);
      triangle.addPoint(x3, y3);
      return triangle;
  }

}
