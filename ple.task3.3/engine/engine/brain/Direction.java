package engine.brain;

import engine.model.Entity;

public abstract class Direction {
	
	protected int angle;
	
	public static final Direction N; // north
	public static final Direction E; // east
	public static final Direction S; // south
	public static final Direction W; // west
	public static final Direction F; // forward
	public static final Direction B; // backward
	public static final Direction L; // left
	public static final Direction R; // right
	public static final Direction HERE;

	public abstract boolean isRelative();

	public abstract int degrees();

	public abstract boolean equals(Direction d);

	public abstract Direction rotate(int angle);

	public abstract Direction cardinalOf(Entity d);
	public abstract Direction cardinalOf(int dir);
	
	static {
		N = new Absolute(270);
		E = new Absolute(0);
		S = new Absolute(90);
		W = new Absolute(180);
		F = new Relative(0);
		B = new Relative(180);
		L = new Relative(270);
		R = new Relative(90);
		HERE = new Here(0) ;
		}
	
	protected Direction(int a) {
		angle = a;
	}
	

	// must be static
	// should be private
	private static class Absolute extends Direction {
		private Absolute(int n) {
			super(n);
		}

		@Override
		public boolean isRelative() {
			return false;
		}

		@Override
		public int degrees() {
			return angle;
		}

		@Override
		public boolean equals(Direction d) {
			if(d.getClass()==this.getClass()) {
				return degrees() == d.degrees();
			}
			return false;
		}

		@Override
		public Direction rotate(int angle) {
			return cardinalOf(angle+degrees());
		}

		@Override
		public Direction cardinalOf(Entity d) {
			if(degrees() == 0) {
				return E;
			}
			if(degrees() == 90) {
				return S;
			}
			if(degrees() == 180) {
				return W;
			}
			if(degrees() == 270) {
				return N;
			}
			return null;
			
		}
		

		@Override
		public Direction cardinalOf(int dir) {
			// TODO Auto-generated method stub
			return null;
		}
	}
	// must be static
	// should be private
	private static class Relative extends Direction {

		protected Relative(int a) {
			super(a);
		}

		@Override
		public boolean isRelative() {
			return true;
		}

		@Override
		public int degrees() {
			return angle;
		}

		@Override
		public boolean equals(Direction d) {
			if(d.getClass()==this.getClass()) {
				return degrees() == d.degrees();
			}
			return false;
		}

		@Override
		public Direction rotate(int angle) {
			return cardinalOf(angle+degrees());
		}

		@Override
		public Direction cardinalOf(Entity e) {
			int dir = (int) (e.orientation()+degrees());
			while(dir<0) {
				dir=270;
			}
			while(dir>270) {
				dir=0;
			}
			switch(dir) {
			case 0:
				return Direction.E;
			case 90:
				return Direction.S;
			case 180:
				return Direction.W;
			case 270:
				return Direction.N;
			}
			return Direction.N;
			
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
	}
	
	private static class Here extends Direction {

		protected Here(int a) {
			super(a);
		}

		@Override
		public boolean isRelative() {
			return true;
		}

		@Override
		public int degrees() {
			throw new IllegalStateException();
		}

		@Override
		public boolean equals(Direction d) {
			return d.getClass().getSimpleName() == "Here";
		}

		@Override
		public Direction rotate(int angle) {
			return null;
		}

		@Override
		public Direction cardinalOf(Entity d) {
			return this;
		}

		@Override
		public Direction cardinalOf(int dir) {
			return this;
		}}
}


	
	
	
	
	
	
