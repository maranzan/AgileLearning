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

		if(d.getClass().equals(Direction.F.getClass()) ) {
			d = e.bot.cardinalOf(d);
		}
		e.m_orientation = d.degrees();
		if (Direction.E.degrees() == d.degrees()) {
			move(1, 0);
		}
		if (Direction.S.equals(d)) {
			move(0, 1);
		}
		if (Direction.N.equals(d)) {
			move(0, -1);
		}
		if (Direction.W.equals(d)) {
			move(-1, 0);
		}
		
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
