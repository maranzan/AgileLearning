package engine.model;

import engine.brain.Bot;
import engine.brain.Direction;
import engine.model.Stunt.Rotation;
import engine.model.entities.Bullet;
import oop.tasks.Task;

public abstract class Stunt {
	protected Model m;
	protected Entity e;
	protected Runnable action;
	protected double progression;
	protected double SPEEDNERF = 600;
	protected double ACCNERF = 60;
	protected double SPEEDLOSS = 0;
	protected double moving = 0.0;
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
		new Bullet(e.m_model, e.x, e.y, e.m_orientation);

	}

	public boolean rotate(double d) {
			if (action == null) {
				int delta = (int) (e.orientation()-d);
				while(delta>180) {
					delta -= 360;
				}
				while(delta<-180) {
					delta+= 360;
				}
				if(Math.abs(delta)>90) {
					this.action = new Rotation((int)d, 200);
				}
				else {
					this.action = new Rotation((int)d, 100);
				}
				
				return true;
			}
			return false;
		}
	
	public void rotate2(double d) {
		e.rotate(d);
	}
		//e.m_orientation = e.normalize(e.m_orientation + d);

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
		// ralenti avec le temps
		e.speedX = e.speedX * (1 - SPEEDLOSS * ms);
		e.speedY = e.speedY * (1 - SPEEDLOSS * ms);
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
		r2 = r2.cardinalOf(e);
		if (e.m_orientation != r2.degrees()) {
			recenter();
		}
		e.m_orientation = r2.degrees();
	}

	private void recenter() {
		e.x = e.m_row + 0.5;
		e.y = e.m_col + 0.5;

	}

	public void move(Direction d, int i) {
		for(int j = 0; j<i; j++) {
			move(d);
		}
	}
	
	public class Rotation implements Runnable {
		private int nrows, ncols, delay;
		int frame;
		int totalFrame;
		int angle;
		
		public Rotation(int angle, int duration) {
			progression = 0;
			this.angle = angle;
			frame = 100;
			totalFrame = frame;

			this.delay = duration / totalFrame;
			Task.task().post(this, delay);
		}
		
		public int getR() {
			return this.angle;
		}

		@Override
		public void run() {
			if (frame <= 0) {
				rotate2(angle);
				action = null;
			} else {
				frame -= 1;
				progression += 1.0/totalFrame;
				Task.task().post(this, delay);
			}

		}

	}

}