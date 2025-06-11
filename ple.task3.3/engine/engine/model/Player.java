package engine.model;


import Stunts.PlayerStunt;
import engine.brain.Category;
import engine.brain.PlayerBot;

public class Player extends Entity {

	

	public Player(Model m, int x, int y, int o) {
		super(m, x, y, o);
		stunt = new PlayerStunt(m_model, this);
		m.setPlayer(this);
		category = new PlayerCategory();

	}
	
	public void move(double x, double y) {
		m_model.move(this, x, y);
	}

	
	protected void subTick(int ms) {
		//
	}

	public void subCollision(Entity e) {
		// System.out.println("Aïe j'ai pri un gro "+e.getClass().getSimpleName()+" ca fé mal de ouf sa mere");
	}

	
	
	private class PlayerCategory extends Category{

		@Override
		public boolean equals(Category c) {
			if(c.getClass()==this.getClass()) {
				return true;
			}
			return false;
		}

		@Override
		public boolean specializes(Category c) {
			return false;
		}
		
	}



	


	
}
