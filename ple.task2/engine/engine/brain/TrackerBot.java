package engine.brain;

import Categories.PlayerCategory;
import engine.model.Entity;

public class TrackerBot extends Bot {
	public TrackerBot(Brain b, Entity e) {
		super(b, e);
	}

	public void think(int elapsed) {
		Entity target = closest(new PlayerCategory());
		if (target == null)
			return;
		Direction d = cardinalOf(((int)e.m_model.orientationTo(e, target))-((int)e.m_model.orientationTo(e, target))%90);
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
