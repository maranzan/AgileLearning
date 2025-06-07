package engine.model;

import java.awt.Polygon;

public class Plot extends Entity {

	public Plot(Model m, int r, int c, int o) {
		super(m, r, c, o);
		gravity = 0;
	}

	@Override
	public Avatar skin() {
		Polygon square = new Polygon();

		// Define the side length of the square
		int sideLength = m_model.pxPerMeter();

		// Calculate the coordinates of the vertices
		int halfSide = sideLength / 2;
		int[] xPoints = { -halfSide, halfSide, halfSide, -halfSide };
		int[] yPoints = { -halfSide, -halfSide, halfSide, halfSide };

		// Add the vertices to the polygon
		for (int i = 0; i < xPoints.length; i++) {
			square.addPoint(xPoints[i], yPoints[i]);
		}
		return new Avatar(square,java.awt.Color.green);
	}

	@Override
	protected void subTick(int ms) {
		// rien

	}

	public void subCollision(Entity e) {
		// rien
	}

}
