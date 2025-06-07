package engine.model;

import engine.brain.Bot;
import engine.brain.Direction;
import oop.tasks.Task;

public abstract class Stunt {
	protected Model m;
	protected Entity e;
	protected Runnable action;
	protected double progression;
	protected double SPEEDNERF = 600;
	protected double ACCNERF = 60;
	protected double SPEEDLOSS = 0;
	protected double moving = 0;
	protected Direction dir = Direction.E;

	protected Stunt(Model m, Entity e) {
		this.e = e;
		this.m = m;
		e.stunt = this;
	}

	public void move(double x, double y) {
		e.m_model.move(e, x, y);
	}

	public void shoot() {
		double rad = Math.toRadians(e.m_orientation);
		// Bullet b = new Bullet(e.m_model, (e.x + Math.sin(rad)), (e.y +
		// Math.cos(rad)), e.m_orientation);
	}

	public void rotate(double d) {
		e.m_orientation = e.normalize(e.m_orientation + d);

	}

	public void tick(int ms) {
//		System.out.println(e.getClass().getSimpleName());
//		System.out.println(e.stunt.getClass().getSimpleName());

		e.accX = R + L;
		e.accY = F + B;
		
//		e.speedX = R + L;
//		e.speedY = F + B;

		if (e.speedX < 5 && e.accX > 0) {
			e.speedX += e.accX * ms / ACCNERF;
		}
		if (e.speedX > -5 && e.accX < 0) {
			e.speedX += e.accX * ms / ACCNERF;
		}
		if (e.speedY < 5 && e.accY > 0) {
			e.speedY += e.accY * ms / ACCNERF;
		}
		if (e.speedY > -5 && e.accY < 0) {
			e.speedY += e.accY * ms / ACCNERF;
		}
		//ralenti avec le temps
		e.speedX = e.speedX*(1-SPEEDLOSS*ms);
		e.speedY = e.speedY*(1-SPEEDLOSS*ms);
		move(e.speedX * ms / SPEEDNERF, e.speedY * ms / SPEEDNERF);
	}

	public Runnable action() {
		return action;
	}

	protected int F, R, B, L = 0;

	public void F(int f) {
		F = f;
	}

	public void R(int r) {
		R = r;
	}

	public void B(int b) {
		B = b;
	}

	public void L(int l) {
		L = l;
	}

	public void move(Direction r2) {
		if(moving<=0) {
			moving = 1;
			dir = r2.cardinalOf(e);
		}
	

	}

}