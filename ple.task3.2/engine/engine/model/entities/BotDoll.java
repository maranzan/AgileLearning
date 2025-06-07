package engine.model.entities;

import Stunts.BotStunt;
import engine.brain.Brain;
import engine.brain.WalkerBot;
import engine.model.Entity;
import engine.model.Model;
import engine.brain.*;

public class BotDoll extends Entity{

	public BotDoll(Model m, int r, int c, int o, int b) {
		super(m, r, c, o, false);
		switch(b) {
		case 0:
			bot = new WalkerBot(new Brain(), this);
			break;
		case 1:
			bot = new TrackerBot(new Brain(), this);
			break;
		}
		
		stunt = new BotStunt(m_model, this);


	}

	@Override
	public void subCollision(Entity e) {
		if(e.getClass().getSimpleName() == "Bullet") {
			die();
		}
	}
	
	int delay = 1000;
	@Override
	protected void subTick(int ms) {
		delay-=ms;
		if(delay<0) {
			bot.think(ms);
			delay = 1000;
		}
		
	}
	
}
