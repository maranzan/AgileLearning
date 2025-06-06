package Stunts;

import engine.brain.Direction;
import engine.model.Entity;
import engine.model.Model;
import engine.model.Stunt;

public class PlayerStunt extends Stunt{

	public PlayerStunt(Model m, Entity e) {
		super(m, e);
	}
	
	@Override
	public boolean move(double nrows, double ncols) {
		return e.m_model.move(e,(int)nrows,(int)ncols);

	}

	private double normalize(double n, int length) {
		while (n >= length) {
			n -= length;
		}
		while (n < 0) {
			n += length;
		}
		return n;
	}

	@Override
	public void rotate(double angle) {
		e.m_orientation = angle;
	}

	@Override
	public void move(Direction d) {
		if(d.equals(Direction.E)) {
			move(1,0);
		}
		if(d.equals(Direction.S)) {
			move(0,1);		}
		if(d.equals(Direction.W)) {
			move(-1,0);		}
		if(d.equals(Direction.N)) {
			move(0,-1);		}
		
	}

}
