package Stunts;

import engine.brain.Direction;
import engine.model.Entity;
import engine.model.Model;
import engine.model.Stunt;

public class PlayerStunt extends Stunt{
	

	public PlayerStunt(Model m, Entity e) {
		super(m, e);
		SPEEDLOSS = 0.001;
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
	
	

}
