package engine.model;

import java.awt.Polygon;

import engine.Category;
import engine.brain.Bot;
import engine.brain.IBrain.IBot;
import engine.utils.Utils;
import engine.view.Avatar;

public abstract class Entity {
	public Model m_model;
	protected int m_row, m_col;
	public double posX = -1;
	public double posY = -1;
	protected double speedX = 0, speedY = 0;
	public double m_orientation;
	protected boolean continuous;
	private int REPLACINGDELAY = 1000;
	private Utils Ut;
	boolean targetMode = false;
	public int gravity;
	protected int hangingTime = 0;
	public Object avatar;
	public Stunt stunt;
	public Bot bot;
	public double targetx = m_col;
	public double targety = m_row;
	protected Category category;

	protected Entity(Model m, int r, int c, int o) {
		m_model = m;
		m_row = r;
		m_col = c;
		m_orientation = normalize(o);
		m_model.addAt(this);
		Ut = new Utils();
	}

	public Stunt stunt() {
		return stunt;
	}
	
	//e est l'entite rencontree
	public abstract void subCollision(Entity e);
	
	public void collision(Entity e) {
		hangingTime = 0;
		subCollision(e);
	}
	
	public int hangingTime() {
		return hangingTime;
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
	
	public double posX() {
		return posX;
	}

	public double posY() {
		return posY;
	}


	public boolean continuous() {
		return continuous;
	}
	
	public void speed(double x,double y) {
		if(!relocating) {
			speedX = x/3;
			speedY = y/3;
		}
		  
	  }

	
	public void move(int ms) {
		if(posX >= 0 && posY >= 0) {
			m_col = (int) posX;
			m_row = (int) posY;
			m_model.move(this, speedX*ms/50, speedY*ms/50);
		}
		//stunt.move(speedX*ms/50,  speedY*ms/50);
		
	}
	
	private int replacingDelay = 0;
	private boolean relocating = false;
	
	protected abstract void subTick(int ms);
	
	public void tick(int ms) {
		if(gravity>0 && hangingTime<4000) {
			hangingTime+=ms;
		}
		if(targetMode) {
			m_orientation = m_model.orientationToMouse(this);
		}
		if(speedX == 0 && speedY == 0) {
			replacingDelay -= ms;
			if(replacingDelay<0 && !relocating && (Math.abs(posX-m_col+0.5)>0.01 && Math.abs(posY-m_row+0.5)>0.01)) {
				relocating = true;
				relocate();
				replacingDelay = REPLACINGDELAY;
			}
		}
		else {
			replacingDelay = REPLACINGDELAY;
		}
		move(ms);
		subTick(ms);
	}
	
	private boolean firstRelocate = true;
	
	
	private void relocate() {
		firstRelocate = true;
		if(firstRelocate) {
			posX = m_col;
			posY = m_row;
			posX+=0.5;
			posY+=0.5;
			firstRelocate = false;
		}
		else {
			moveTowards((float)(m_col + 0.5),(float)(m_row + 0.5));
			
		}
		relocating = false;
		
	}
	
	public void moveTowards(double x, double y) {
		while(Math.abs(posX-x)>0.01 && Math.abs(posY-y)>0.01) {
			double angle = Ut.theta((float)(x - posX),(float)(y - posY));
			double angleInRadians = Math.toRadians(angle);
			speedX = Math.sin(angleInRadians);
			speedY = Math.cos(angleInRadians);
		}
	}
	
	public void target(boolean tar) {
		  targetMode = tar;
	  }
	
	public Category category() {
		return category;
	}


	
	
	

}
