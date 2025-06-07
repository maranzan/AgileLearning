package engine.model.entities;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Polygon;
import java.awt.geom.AffineTransform;

import engine.brain.Direction;
import engine.view.Avatar;
import engine.view.View;

import engine.model.*;

public class Bullet extends Entity {
	
	protected Bullet(Model m, int c, int r, int o) {
		super(m, r, c, o, true);
		stunt = new BulletStunt(m_model, this);
		speedX = 1;
		speedY = 1;
	}
	
	@Override
	public void subCollision(Entity e) {
		e.die();
		speedX = 0;
		speedY = 0;
	}
	
	
	@Override
	protected void subTick(int ms) {
		double rad = Math.toRadians(m_orientation);
		m_model.move(this,speedX*Math.cos(rad),speedY*Math.sin(rad));
	}
	
	

	@Override
	public Stunt stunt() {
		return new BulletStunt(m_model,this);
	}

	private class BulletStunt extends Stunt {

		protected BulletStunt(Model m, Entity e) {
			super(m, e);
		}

		public boolean move(double nrows, double ncols) {
			return false;
			
		}

		@Override
		public void rotate(double angle) {
			// TODO Auto-generated method stub
			
		}

		@Override
		public void move(Direction e2) {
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
