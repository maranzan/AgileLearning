package engine.brain;

import engine.model.Entity;

public class WalkerBot extends Bot {

	public WalkerBot(Brain b, Entity e) {
		super(b, e);

	}

	public void think(int ms) {
		if (cell(Direction.F) == null) {
			e.stunt().move(Direction.F);
			return;
		}
		if (cell(Direction.R) == null) {
			e.stunt().move(Direction.R);
			return;
		}
		if (cell(Direction.B) == null) {
			e.stunt().move(Direction.B);
			return;
		}
		if (cell(Direction.L) == null) {
			e.stunt().move(Direction.L);
			return;
		}
	}

	@Override
	public Entity entity() {
		return e;
	}
}