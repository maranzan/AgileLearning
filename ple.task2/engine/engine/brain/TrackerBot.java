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
		Direction o = Direction.N.cardinalOf((int)target.orientation());
		if(o.equals(o)) {
			
		}
	}

	@Override
	public Entity entity() {
		return e;
	}
}
