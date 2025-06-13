package engine.view;

import java.awt.Graphics2D;
import java.util.LinkedList;
import java.util.List;

import engine.IModel;
import engine.IView;
import engine.model.Entity;
import oop.graphics.Canvas;

public abstract class View implements IView {

	protected Canvas m_canvas;
	protected IModel m_model;
	protected int px;
	protected int py;
	protected double x = 0;
	protected double y = 0;
	protected double speedX = 0;
	protected double speedY = 0;
	protected int zoom;
	protected int CellWidth;
	protected double pixelsPerMetricCell;

	protected boolean debug = false;
	protected List<Avatar> m_visibleAvatars;

	protected static final int MAX_ZOOM = 15;

	public View(Canvas canvas, IModel model) {
		m_canvas = canvas;
		m_model = model;
		x = 0;
		y = 0;
		zoom = 1;
		m_visibleAvatars = new LinkedList<Avatar>();
		m_model.register(this);
	}

	@Override
	public void focus(int px, int py) {
		this.px = px;
		this.py = py;
	}

	/**
	 * Paints the view on the canvas.
	 * 
	 * @warning if you override this method, make sure to call super.focus(px, py)
	 */
	@Override
	public void paint(Canvas canvas, Graphics2D g) {
		// apply the zoom and translation
		CellWidth = Math.max(m_canvas.getWidth() / m_model.ncols(), m_canvas.getHeight() / m_model.nrows());
		CellWidth *= zoom;
		pixelsPerMetricCell = CellWidth / m_model.metric();
		// draw the gray background
		g.setColor(java.awt.Color.GRAY);
		g.fillRect(0, 0, canvas.getWidth(), canvas.getHeight());

		if (debug) {
			drawGrid(g, CellWidth);
		}

		zoomTranslate(g);
	}

	@Override
	public void scrollLeft() {
		double newX = x + CellWidth / zoom;

		if (newX > 0)
			newX = 0;

		x = newX;
	}

	@Override
	public void scrollRight() {
		double newX = x - CellWidth / zoom;
		int minX = m_canvas.getWidth() * (1 - zoom);

		if (minX > 0)
			minX = 0;

		if (newX < minX)
			newX = minX;

		x = newX;
	}

	@Override
	public void scrollUp() {
		double newY = y + CellWidth / zoom;
		if (newY > 0)
			newY = 0;
		y = newY;
	}

	@Override
	public void scrollDown() {
		double minY = m_canvas.getHeight() * (1 - zoom);
		double newY = y - CellWidth / zoom;

		if (minY > 0)
			minY = 0;

		if (newY < minY)
			newY = minY;

		y = newY;
	}

	@Override
	public void zoomIn() {
		zoom += 1;
		if (zoom > MAX_ZOOM)
			zoom = MAX_ZOOM;
	}

	@Override
	public void zoomOut() {
		zoom -= 1;
		if (zoom <= 1)
			resetZoom();
	}

	@Override
	public void resetZoom() {
		zoom = 1;
		x = 0;
		y = 0;
	}

	@Override
	public int px() {
		return px;
	}

	@Override
	public int py() {
		return py;
	}

	@Override
	public double toPixel(double x) {
		return x * CellWidth / zoom;
	}

	@Override
	public double toMetricPixel(double x) {
		return x * pixelsPerMetricCell;
	}

	@Override
	public double mouseViewportX() {
		return (px - x) / zoom;
	}

	@Override
	public double mouseViewportY() {
		return (py - y) / zoom;
	}

	@Override
	public void debug() {
		debug = !debug;
	}

	@Override
	public void death(Entity e) {
		e.avatar = null;
	}

	public int getCellWidth() {
		return CellWidth;
	}

	protected void zoomTranslate(Graphics2D g) {
		g.translate(x, y);
		g.scale(zoom, zoom);
	}

	// ---------------------------- Private methods ---------------------------
	private void drawGrid(Graphics2D g, int CellWidth) {
		// FIXME : doesn't work well with zoom
		g.setColor(java.awt.Color.BLACK);
		for (int i = 0; i < m_model.ncols(); i++) {
			int x = i * CellWidth;
			g.drawLine(x, 0, x, m_canvas.getHeight());
		}

		for (int i = 0; i <= m_model.nrows(); i++) {
			int y = i * CellWidth;
			g.drawLine(0, y, m_canvas.getWidth(), y);
		}
	}
}
