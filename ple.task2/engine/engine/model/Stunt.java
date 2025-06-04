package engine.model;

import engine.brain.Bot;
import engine.brain.Direction;
import oop.tasks.Task;

public abstract class Stunt {
	protected Model m;
	protected Entity e;
	protected Runnable action;

	protected Stunt(Model m, Entity e) {
		this.e = e;
		this.m = m;
		e.stunt = this;
	}

	public boolean moveDelayed(int nrows, int ncols) {
		if (action == null) {
			this.action = new Motion(nrows, ncols, 1000);
			return true;
		}
		return false;
	}
	
	
	public boolean rotate(int angle) {
		if (action == null) {
			this.action = new Rotation(angle, 1000);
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

	abstract public void move(double nrows, double ncols);

	abstract public void rotate(double angle);

	public abstract void move(Direction e2);

	public class Motion implements Runnable {
		private int nrows, ncols, delay;
		boolean done;
		int frame;

		public Motion(int nrows, int ncols, int duration) {
			done = false;
			this.nrows = nrows;
			this.ncols = ncols;
			frame = 10;

			this.delay = duration / 10; // half-duration
			Task.task().post(this, delay);
		}

		@Override
		public void run() {
			if (frame <= 0) {
				System.out.println("fin");
				move(ncols, nrows);
				action = null;
			} else {
				frame -= 1;
				Task.task().post(this, delay);
			}

		}

	}
	public class Rotation implements Runnable {
		private int nrows, ncols, delay;
		boolean done;
		int frame;

		public void RotationDelayed(int angle, int duration) {
			done = false;
			this.nrows = nrows;
			this.ncols = ncols;
			frame = 10;

			this.delay = duration / 10; // half-duration
			Task.task().post(this, delay);
		}

		@Override
		public void run() {
			if (frame <= 0) {
				System.out.println("fin");
				move(nrows, ncols);
				action = null;
			} else {
				frame -= 1;
				Task.task().post(this, delay);
			}

		}

	}
}