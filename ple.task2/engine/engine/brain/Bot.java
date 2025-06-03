package engine.brain;

import engine.brain.IBrain.IBot;
import engine.model.Entity;
import engine.Category;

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
			d = e.bot.cardinalOf(d);
		}
		int c = e.col();
		int r = e.row();
		if(d.equals(Direction.E)) {
			return e.m_model.cell(r,c+1);
		}
		if(d.equals(Direction.S)) {
			return e.m_model.cell(r+1,c);
		}
		if(d.equals(Direction.W)) {
			return e.m_model.cell(r,c-1);
		}
		if(d.equals(Direction.N)) {
			return e.m_model.cell(r-1,c);
		}
		return null;
	}

	protected Entity cell(Direction d, Category c) {
		if(d.getClass().equals(Direction.F.getClass()) ) {
			d = e.bot.cardinalOf(d);
		}
		Entity e = cell(d);
		if(e.category().equals(c)) {
			return e;
		}
		return null;
	}
	
	public Direction cardinalOf(Direction d) {
		int dir = (int) (d.degrees() + e.orientation());
		while(dir<0) {
			dir=270;
		}
		while(dir>270) {
			dir=0;
		}
		switch(dir) {
		case 0:
			d=Direction.E;
			break;
		case 90:
			d=Direction.S;
			break;
		case 180:
			d=Direction.W;
			break;
		case 270:
			d=Direction.N;
			break;
		}
		return d;
	}
	public Direction cardinalOf(int dir) {
		Direction d = null;
		switch(dir) {
		case 0:
			d=Direction.E;
			break;
		case 90:
			d=Direction.S;
			break;
		case 180:
			d=Direction.W;
			break;
		case 270:
			d=Direction.N;
			break;
		}
		return d;
	}

	protected Entity closest(Category c) { return e.m_model.player(); }
}
