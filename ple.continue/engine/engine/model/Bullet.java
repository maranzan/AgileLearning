package engine.model;

import java.awt.Polygon;

import engine.view.Avatar;

public class Bullet extends Entity {
	int deathTimer = 100000;
	boolean targetMode = false;

  public Bullet(Model m, int x, int y, int o) {
    super(m, x, y, o);
    posX = x;
    posY = y;
    double angleInRadians = Math.toRadians(m_orientation-90);
    speedX = -Math.sin(angleInRadians);
    speedY = Math.cos(angleInRadians);
    gravity = 1;
  }
  
  @Override
  protected void subTick(int ms) {
  	deathTimer -= ms;
  	if(deathTimer < 0) {
  		die();
  		//m_model.removeAt(this);
  	}
  }
  
  public void subCollision(Entity e) {
	  /*if(!e.getClass().equals(getClass())) {
		  die();
	  }*/
	  die();
	  
  }
  
  public void die(){
	  speedX = 0;
	  speedY = 0;
  }

  
  public void speed(int x,int y) {
	  //vitesse constante
  }
  


}
