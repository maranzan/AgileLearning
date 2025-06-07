package engine.model;

import engine.brain.Bot;

public abstract class Entity {
	public Model m_model;
	protected int m_row, m_col;
	protected double speedX = 0, speedY = 0;
	public double m_orientation;
	boolean targetMode = false;
	public Object avatar;
	public Stunt stunt;
	public Bot bot;
	protected Category category;
	protected boolean cont;
	protected double x, y;

	protected Entity(Model m, int r, int c, int o, boolean cont) {
		this.cont = cont;
		m_model = m;
		m_row = r;
		m_col = c;
		if (cont) {
			x = r;
			y = r;
		}
		m_orientation = normalize(o);
		m_model.addAt(this);
	}

	public Stunt stunt() {
		return stunt;
	}

	// e est l'entite rencontree
	public abstract void subCollision(Entity e);

	public void collision(Entity e) {
		subCollision(e);
	}

	// Normalize an angle back to the range [0:360[
	private double normalize(double angle) {
		while (angle >= 360) {
			angle -= 360;
		}
		while (angle < 0) {
			angle += 360;
		}
		return angle;
	}

	/*
	 * Rotate the entity by the given angle
	 */
	public void rotate(double theta) {
		m_orientation += theta;
		m_orientation = normalize(m_orientation);
	}

	/*
	 * Get the entity to face the orientation match the given angle
	 */
	public void face(double theta) {
		m_orientation = theta;
		m_orientation = normalize(m_orientation);
	}

	public double orientation() {
		return m_orientation;
	}

	public int row() {
		return m_row;
	}

	public int col() {
		return m_col;
	}

	public double progression() {
		return stunt.progression;
	}

	protected abstract void subTick(int ms);

	public void tick(int ms) {

		subTick(ms);
	}

	public Category category() {
		return category;
	}

	public void die() {
		m_model.death(this);
	}

}
