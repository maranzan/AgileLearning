package Stunts;

import engine.model.Entity;
import engine.model.Model;
import engine.model.Stunt;
import engine.brain.Direction;

public class BotStunt extends Stunt {

	public BotStunt(Model m, Entity e) {
		super(m, e);
		e.targetx = e.col();
		e.targety = e.row();
	}

	@Override
	public void move(double nrows, double ncols) {
		e.m_model.move(e, nrows, ncols);
//		if (!(e.row() == e.targetx && e.col() == e.targety)) {
//			e.speed(0, 0);
//		}

	}

	public void move(Direction d) {
		int dir = 0;
		d = d.cardinalOf(e);
		e.m_orientation = d.degrees();
		double o = Math.toRadians(e.orientation());
		moveDelayed((int)Math.cos(o),(int)Math.sin(o));
		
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
		// Auto-generated method stub

	}

}
