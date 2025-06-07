package engine.brain;

import engine.model.Entity;

public class PlayerBot extends Bot{

	public PlayerBot(Brain b, Entity e) {
		super(b, e);
		e.bot = this;
	}

	@Override
	public Entity entity() {
		return e;
	}

	@Override
	public void think(int ms) {
		// TODO Auto-generated method stub
		
	}

}
