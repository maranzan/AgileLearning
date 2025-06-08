package engine.model.entities;



import Stunts.BulletStunt;
import engine.model.*;

public class Bullet extends Entity {
	
	public Bullet(Model m, double r, double c, double o) {
		super(m, r-0.5, c-0.5, o);
		stunt = new BulletStunt(m_model, this);
		speedX = 1;
		speedY = 1;
	}
	
	@Override
	public void subCollision(Entity e) {
		//e.die();
		speedX = 0;
		speedY = 0;
	}
	
	
	@Override
	protected void subTick(int ms) {
	}
	
	

	@Override
	public Stunt stunt() {
		return stunt;
	}

	

	
	
}
