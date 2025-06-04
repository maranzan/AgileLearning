package engine.model;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Polygon;
import java.awt.geom.AffineTransform;

import engine.Category;
import engine.brain.Direction;
import engine.view.Avatar;
import engine.view.View;

public class Bullet extends Entity {
	int deathTimer = 100000;
	boolean targetMode = false;
	

	public Bullet(Model m, int x, int y, int o) {
		super(m, x, y, o);
		posX = x;
		posY = y;
		double angleInRadians = Math.toRadians(m_orientation - 90);
		speedX = -Math.sin(angleInRadians);
		speedY = Math.cos(angleInRadians);
		gravity = 1;
		stunt = new BulletStunt(m_model, this);
		category = new BulletCategory();
	}

	@Override
	protected void subTick(int ms) {
		deathTimer -= ms;
		if (deathTimer < 0) {
			die();
			// m_model.removeAt(this);
		}
	}

	public void subCollision(Entity e) {
		/*
		 * if(!e.getClass().equals(getClass())) { die(); }
		 */
		die();

	}

	public void die() {
		speedX = 0;
		speedY = 0;
	}

	public void speed(int x, int y) {
		// vitesse constante
	}


	@Override
	public Stunt stunt() {
		return new BulletStunt(m_model,this);
	}

	private class BulletStunt extends Stunt {

		protected BulletStunt(Model m, Entity e) {
			super(m, e);
		}

		public void move(double nrows, double ncols) {
			// TODO Auto-generated method stub
			
		}

		@Override
		public void rotate(double angle) {
			// TODO Auto-generated method stub
			
		}

		@Override
		public void move(Direction e2) {
			// TODO Auto-generated method stub
			
		}

		@Override
		protected void move(int nrows, int ncols) {
			// TODO Auto-generated method stub
			
		}
	}
	
	private class BulletCategory extends Category{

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
