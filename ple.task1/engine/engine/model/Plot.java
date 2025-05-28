package engine.model;

import java.awt.Polygon;

public class Plot extends Entity{

	public Plot(Model m, int r, int c, int o, boolean cont) {
		super(m, r, c, o, cont);
	}

	@Override
	public void moveEntity(int ms, int nerf) {
		// cant move
		
	}

	@Override
	public Polygon skin() {
		Polygon square = new Polygon();

        // Define the side length of the square
        int sideLength = m_model.pxPerMeter(1);

        // Calculate the coordinates of the vertices
        int halfSide = sideLength / 2;
        int[] xPoints = {-halfSide, halfSide, halfSide, -halfSide};
        int[] yPoints = {-halfSide, -halfSide, halfSide, halfSide};

        // Add the vertices to the polygon
        for (int i = 0; i < xPoints.length; i++) {
            square.addPoint(xPoints[i], yPoints[i]);
        }
        return square;
	}

}
