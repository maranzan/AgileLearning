package engine.brain;

import engine.brain.IBrain.IBot;
import engine.model.Category;
import engine.model.Entity;

public abstract class Bot implements IBot {
	protected Brain b;
	protected Entity e;

	protected Bot(Brain b, Entity e) {
		this.b = b;
		this.e = e;
		e.bot = this;
	}

	abstract public void think(int ms);


	protected void turn(Direction d) { e.m_orientation = d.degrees(); }

	protected Entity cell(Direction d) {
		if(d.getClass().equals(Direction.F.getClass()) ) {
			d = d.cardinalOf(e);
		}
		int c = e.col();
		int r = e.row();
		if(d.equals(Direction.E)) {
			return e.m_model.cell(r+1,c);
		}
		if(d.equals(Direction.S)) {
			return e.m_model.cell(r,c+1);
		}
		if(d.equals(Direction.W)) {
			return e.m_model.cell(r-1,c);
		}
		if(d.equals(Direction.N)) {
			return e.m_model.cell(r,c-1);
		}
		return null;
	}

	protected Entity cell(Direction d, Category c) {
		if(d.getClass().equals(Direction.F.getClass()) ) {
			d = d.cardinalOf(e);
		}
		Entity e = cell(d);
		if(e.category().equals(c)) {
			return e;
		}
		return null;
	}
	
	

	protected Entity closest(Category c) { return e.m_model.player(); }
}
