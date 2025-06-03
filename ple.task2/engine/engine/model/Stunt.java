package engine.model;

import engine.brain.Direction;

public abstract class Stunt {
	protected Model m;
	protected Entity e;

	protected Stunt(Model m, Entity e) {
		this.e = e;
		this.m = m;
		e.stunt = this;
	}

	abstract public void move(double nrows, double ncols);

	abstract public void rotate(double angle);

	public abstract void move(Direction e2);
}