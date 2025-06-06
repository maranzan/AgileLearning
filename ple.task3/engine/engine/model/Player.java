package engine.model;


import Stunts.PlayerStunt;
import engine.Category;
import engine.brain.Brain;
import engine.brain.PlayerBot;

public class Player extends Entity {

	

	public Player(Model m, int x, int y, int o) {
		super(m, x, y, o);
		stunt = new PlayerStunt(m_model, this);
		m.setPlayer(this);
		gravity = 1;
		category = new PlayerCategory();
		bot = new PlayerBot(new Brain(),this);

	}
	
	public void move(int nrows, int ncols) {
		
		m_model.move(this, nrows, ncols);
	}

	@Override
	protected void subTick(int ms) {
		
			}

	public void subCollision(Entity e) {
		
		speed(0, 0);
		// System.out.println("Aïe j'ai pri un gro "+e.getClass().getSimpleName()+" ca fé mal de ouf sa mere");
	}

	public void shoot() {
		double rad = Math.toRadians(m_orientation);
		Bullet b = new Bullet(m_model,(int) (m_col+Math.sin(rad)),(int) (m_row+Math.cos(rad)), (int) m_orientation);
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
