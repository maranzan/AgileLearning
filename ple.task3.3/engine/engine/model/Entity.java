package engine.model;

import engine.brain.Bot;
import engine.brain.Category;
import engine.brain.Direction;
import engine.model.entities.Bullet;
import engine.view.Avatar;

public abstract class Entity {
	public Model m_model;
	protected int m_row, m_col;

	protected double x, y;
	public double speedX = 0;
	public double speedY = 0;
	protected double accX = 0, accY = 0;

	public double m_orientation;

	protected Category category;
	public Bot bot;
	public Avatar avatar;
	public Stunt stunt;

	protected Entity(Model m, double r, double c, double o) {
		m_model = m;
		x = r + 0.5;
		y = c + 0.5;
		m_row = (int) x;
		m_col = (int) y;
		m_orientation = normalize(o);

		m_model.addAt(this);
	}

	protected abstract void subTick(int ms);

	public void tick(int ms) {
		m_row = (int) (x-0.1);
		m_col = (int) (y-0.1);
		subTick(ms);
		stunt.tick(ms);
	}

	// e est l'entite rencontree
	public abstract void subCollision(Entity e);

	public void collision(Entity e) {
		subCollision(e);
	}

	public void die() {
		m_model.death(this);
	}

	// Normalize an angle back to the range [0:360[
	protected double normalize(double angle) {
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

	public Stunt stunt() {
		return stunt;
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

	public Category category() {
		return category;
	}

	public double x() {
		return x;
	}

	public double y() {
		return y;
	}
	
	

}
