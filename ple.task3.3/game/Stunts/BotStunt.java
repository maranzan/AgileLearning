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
		if (moving > 0) {
			if (dir.equals(Direction.N)) {
				e.speedX = 0;
				e.speedY = -1.0 / MOVINGTIME;
				moving -= (double) ms / MOVINGTIME;
			}
			if (dir.equals(Direction.E)) {
				e.speedX = 1.0 / MOVINGTIME;
				e.speedY = 0;
				moving -= (double) ms / MOVINGTIME;
			}
			if (dir.equals(Direction.S)) {
				e.speedX = 0;
				e.speedY = 1.0 / MOVINGTIME;
				moving -= (double) ms / MOVINGTIME;
			}
			if (dir.equals(Direction.W)) {
				e.speedX = -1.0 / MOVINGTIME;
				e.speedY = 0;
				moving -= (double) ms / MOVINGTIME;
			}
		}
		//move(e.speedX * ms / SPEEDNERF, e.speedY * ms / SPEEDNERF);
	}

}
