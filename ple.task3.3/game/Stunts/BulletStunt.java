package Stunts;

import engine.model.Entity;
import engine.model.Model;
import engine.model.Stunt;

public class BulletStunt extends Stunt {

	private double MOVINGTIME = 10.0;

	public BulletStunt(Model m, Entity e) {
		super(m, e);
		SPEEDNERF = 100;
	}

	@Override
	public void tick(int ms) {
		double rad = Math.toRadians(e.m_orientation);
		e.speedX = Math.cos(rad);
		e.speedY = Math.sin(rad);
		move(e.speedX * ms / SPEEDNERF, e.speedY * ms / SPEEDNERF);
	}

}
