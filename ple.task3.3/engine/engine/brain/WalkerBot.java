package engine.brain;

import engine.model.Entity;

public class WalkerBot extends Bot {

	public WalkerBot(Brain b, Entity e) {
		super(b, e);

	}

	public void think(int ms) {
		//System.out.println(e.x() + " " + e.y());
//		System.out.println((int)e.row() + " " + (int)e.col());
//		System.out.println(cell(Direction.F));
		if((e.x()%1 > 0.6 || e.x()%1 < 0.4 || e.y()%1 > 0.6 || e.y()%1 < 0.4)) {
			return;
		}
		if (cell(Direction.F) == null) {
			e.stunt().move(Direction.F,1);
			return;
		}
		if (cell(Direction.R) == null) {
			e.stunt().move(Direction.R,1);
			return;
		}
		if (cell(Direction.B) == null) {
			e.stunt().move(Direction.B,1);
			return;
		}
		if (cell(Direction.L) == null) {
			e.stunt().move(Direction.L,1);
			return;
		}
	}

	@Override
	public Entity entity() {
		return e;
	}
}