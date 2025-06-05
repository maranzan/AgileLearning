package engine.brain;

import Categories.PlayerCategory;
import engine.model.Entity;

public class SafeHunterBot extends Bot {
	private static final int Flee = 0;
	private static final int Track = 1;
	private int state;

	public SafeHunterBot(Brain b, Entity e) {
		super(b, e);
	}

	public void think(int ms) {
		
		if (PlayerIsWatching()) {
			state = Flee;
		} else {
			state = Track;
		}
		switch (state) {

		case Flee:
			flee();
			break;
		case Track:
			track();
			break;
		}
	}
	
	private boolean PlayerIsWatching() {
		Entity p = closest(new PlayerCategory());
		Direction Po = Direction.N.cardinalOf(((int) p.orientation()));
		//System.out.println("regarde :"+Po.degrees());
		Direction hostile = Direction.N.cardinalOf((int)e.m_model.orientationTo(p, e)-(int)e.m_model.orientationTo(p, e)%90);
		//System.out.println("hostile"+hostile.degrees());
		return Po.degrees() == hostile.degrees();
	}

	private void flee() {
		Entity target = closest(new PlayerCategory());
		if (target == null)
			return;
		Direction d = Direction.N.cardinalOf(
				((int) e.m_model.orientationTo(e, target)) - ((int) e.m_model.orientationTo(e, target)) % 90);
		if (d == Direction.N)
			e.stunt().move(Direction.S);
		if (d == Direction.E)
			e.stunt().move(Direction.W);
		if (d == Direction.S)
			e.stunt().move(Direction.N);
		if (d == Direction.W)
			e.stunt().move(Direction.E);
	}

	private void track() {
		Entity target = closest(new PlayerCategory());
		if (target == null)
			return;
		Direction d = Direction.N.cardinalOf(
				((int) e.m_model.orientationTo(e, target)) - ((int) e.m_model.orientationTo(e, target)) % 90);
		if (d == Direction.N)
			e.stunt().move(Direction.N);
		if (d == Direction.E)
			e.stunt().move(Direction.E);
		if (d == Direction.S)
			e.stunt().move(Direction.S);
		if (d == Direction.W)
			e.stunt().move(Direction.W);
	}

	@Override
	public Entity entity() {
		return e;
	}
}
