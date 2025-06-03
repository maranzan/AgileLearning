package engine.brain;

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

	public abstract boolean isRelative();

	public abstract int degrees();

	public abstract boolean equals(Direction d);

	public abstract Direction rotate(int angle);

	public abstract Direction cardinalOf();
	
	static {
		N = new Absolute(270);
		E = new Absolute(0);
		S = new Absolute(90);
		W = new Absolute(180);
		F = new Relative(0);
		B = new Relative(180);
		L = new Relative(270);
		R = new Relative(90);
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
			this.angle+=angle;
			return cardinalOf();
		}

		@Override
		public Direction cardinalOf() {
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
			this.angle+=angle;
			return cardinalOf();
		}

		@Override
		public Direction cardinalOf() {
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
	}
}
	
	
	
	
	
	
