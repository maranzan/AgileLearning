package Stunts;

import engine.model.Entity;
import engine.model.Model;
import engine.model.Stunt;
import engine.brain.Direction;

public class BotStunt extends Stunt {
	
	private int MOVINGTIME = 5;
	public BotStunt(Model m, Entity e) {
		super(m, e);
	}

	@Override
	public void tick(int ms) {
		if(moving>0) {
			if(dir.equals(Direction.N)) {
				e.speedY = -1.0/MOVINGTIME;
				moving -= ms/1000;
			}
			if(dir.equals(Direction.E)) {
				e.speedX = 1.0/MOVINGTIME;
				moving -= ms/1000;
			}
			if(dir.equals(Direction.S)) {
				e.speedY = 1.0/MOVINGTIME;
				moving -= ms/1000;
			}
			if(dir.equals(Direction.W)) {
				e.speedX = -1.0/MOVINGTIME;
				moving -= ms/1000;
			}
		}
		//move(e.speedX * ms / SPEEDNERF, e.speedY * ms / SPEEDNERF);
	}

}
