package engine.model;

import engine.brain.Bot;
import engine.brain.Direction;
import oop.tasks.Task;

public abstract class Stunt {
	protected Model m;
	protected Entity e;
	protected Runnable action;
	protected double progression;

	protected Stunt(Model m, Entity e) {
		this.e = e;
		this.m = m;
		e.stunt = this;
	}

	public boolean moveDelayed(int nrows, int ncols) {
		if (action == null) {
			this.action = new Motion(nrows, ncols, 100);
			return true;
		}
		return false;
	}
	
	
	public boolean rotateDelayed(int angle) {
		//e.m_orientation = angle;

		if (action == null) {
			int delta = (int) (e.orientation()-angle);
			while(delta>180) {
				delta -= 360;
			}
			while(delta<-180) {
				delta+= 360;
			}
			if(Math.abs(delta)>90) {
				this.action = new Rotation(angle, 200);
			}
			else {
				this.action = new Rotation(angle, 100);
			}
			
			return true;
		}
		return false;
	}

	public void tick(int elapsed) {
		if (action == null) {
			Bot bot = e.bot;
			bot.think(elapsed);
		}
	}
	
	public Runnable action() {
		return action;
	}
	
	

	abstract public boolean move(double nrows, double ncols);

	abstract public void rotate(double angle);

	public abstract void move(Direction e2);

	public class Motion implements Runnable {
		private int nrows, ncols, delay;
		boolean done;
		int frame = 50;
		int totalFrame = frame;
		boolean moved, fail;

		public Motion(int nrows, int ncols, int duration) {
			moved = false;
			fail = false;
			progression = 0;
			this.nrows = nrows;
			this.ncols = ncols;

			this.delay = duration / totalFrame; // half-duration
			Task.task().post(this, delay);
		}

		@Override
		public void run() {
			if(progression-progression%0.1 == (double)(totalFrame/2)/totalFrame && !moved) {
				moved = true;
				fail = move(nrows, ncols);
			}
			if (frame <= 0) {
				//System.out.println("fin");
				//move(nrows, ncols);
				action = null;
			} else {
				frame -= 1;
				progression += 1.0/totalFrame;
				Task.task().post(this, delay);
			}

		}
		public int getR() {
			return this.nrows;
		}
		public int getC() {
			return this.ncols;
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
				rotate(angle);
				action = null;
			} else {
				frame -= 1;
				progression += 1.0/totalFrame;
				Task.task().post(this, delay);
			}

		}

	}
}