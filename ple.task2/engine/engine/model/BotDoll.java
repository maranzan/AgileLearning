package engine.model;

import Stunts.BotStunt;
import engine.brain.Brain;
import engine.brain.WalkerBot;
import engine.brain.*;

public class BotDoll extends Entity{

	public BotDoll(Model m, int r, int c, int o, int b) {
		super(m, r, c, o);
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
		posX = m_col + 0.5;
		posY = m_row + 0.5;
		targetx = m_col;
		targety = m_row;
		speed(0, 0);
		
	}
	
	int delay = 1000;
	@Override
	protected void subTick(int ms) {
		delay-=ms;
		if(delay<0) {
			bot.think(ms);
			delay = 1000;
		}
		if (m_row == targety && m_col == targetx && (speedX != 0 || speedY != 0)) {
			posX = m_col + 0.5;
			posY = m_row + 0.5;
			speed(0, 0);
		}
		
	}
	
}
