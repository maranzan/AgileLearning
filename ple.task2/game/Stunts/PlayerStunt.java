package Stunts;

import engine.brain.Direction;
import engine.model.Entity;
import engine.model.Model;
import engine.model.Stunt;

public class PlayerStunt extends Stunt{

	public PlayerStunt(Model m, Entity e) {
		super(m, e);
		e.targetx = e.col();
		e.targety = e.row();
	}

	@Override
	public void move(double nrows, double ncols) {
		
//		if (nrows == 0 && ncols == 0) {
//			return;
//		}
//
//		if ((int) e.targety == (int) e.row() && (int) e.targetx == (int) e.col()) {
//			e.targetx += nrows;
//			e.targety += ncols;
//			e.targetx = normalize(e.targetx, e.m_model.ncols());
//			e.targety = normalize(e.targety, e.m_model.nrows());
//			e.m_orientation = e.m_model.orientationTo(0, 0, nrows, ncols);
//		}
//		e.speed(nrows, ncols);
//		if (!(e.row() == e.targetx && e.col() == e.targety)) {
//			e.speed(0, 0);
//		}
		e.m_orientation = e.m_model.orientationTo(0,0,nrows,ncols);
		move(nrows,ncols);	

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
