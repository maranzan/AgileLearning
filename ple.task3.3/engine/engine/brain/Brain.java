package engine.brain;

import java.util.Iterator;
import java.util.LinkedList;

import engine.model.Entity;
import engine.model.Player;
import engine.model.entities.Bullet;
import engine.model.entities.Robot;

public class Brain {
	LinkedList<Bot> listB;

	public Brain() {
		listB = new LinkedList();
	}

	public void think(int ms) {

		Iterator<Bot> i = listB.iterator();
		while (i.hasNext()) {
			Bot b = i.next();
			b.think(ms);
		}
	}

	public void add(Entity e) {
		Bot b = null;
		if (e instanceof Player) {

			b = new PlayerBot(this, e);
		}
		if (e instanceof Robot) {
			switch (((Robot) e).botType()) {
			case 0:
				b = new WalkerBot(this, e);
			}
		}
		if (e instanceof Bullet) {
			b = new PlayerBot(this, e);
		}

		listB.add(b);
	}
}
