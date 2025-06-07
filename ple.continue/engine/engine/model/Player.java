package engine.model;

import java.awt.Polygon;

import engine.IModel;
import engine.utils.Utils;
import engine.view.Avatar;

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


  









}
