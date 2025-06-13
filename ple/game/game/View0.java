package game;

import java.awt.Graphics2D;

import Avatars.AvatarPNJ;
import Avatars.AvatarPlayer;
import engine.IModel;
import engine.model.Entity;
import engine.model.PNJ;
import engine.model.Player;
import engine.view.Avatar;
import engine.view.View;
import oop.graphics.Canvas;

public class View0 extends View {

	public View0(Canvas canvas, IModel model) {
		super(canvas, model);
	}

	@Override
	public void paint(Canvas canvas, Graphics2D g) {
		super.paint(canvas, g);

		for (Avatar a : m_visibleAvatars)
			a.render(g);

	}

//		if (px >= 0 && py >= 0) {
//			drawFocusRectangle(g);
//		}

	@Override
	public void zoomIn() {
//		int oldZoom = zoom;
		zoom += 1;
		if (zoom > MAX_ZOOM)
			zoom = MAX_ZOOM;

//		if (oldZoom != zoom)
//			centerOnPlayer();
	}

	@Override
	public void zoomOut() {
//		int oldZoom = zoom;
		zoom -= 1;
		if (zoom <= 1)
			resetZoom();
//		else if (oldZoom != zoom)
//			centerOnPlayer();
	}

	@Override
	public void birth(Entity e) {
		if (e instanceof Player)
			new AvatarPlayer(this, (Player) e);

		else if (e instanceof PNJ)
			new AvatarPNJ(this, e);

		m_visibleAvatars.add((Avatar) e.avatar);
	}

	// --------------------------- Private methods ---------------------------

	@SuppressWarnings("unused")
	private void drawFocusRectangle(Graphics2D g) {
		int bgHeight = g.getFontMetrics().getAscent();
		int bgWidth = g.getFontMetrics().stringWidth("Hello");

		g.setColor(java.awt.Color.BLUE);
		g.fillRect(px, py, bgWidth, bgHeight);
		g.setColor(java.awt.Color.YELLOW);
		g.drawString("Hello", px, py + bgHeight);
	}

	private void centerOnPlayer() {
		// TODO : fix this method
		Player p = m_model.player();
		if (p != null) {
			int playerPixelX, playerPixelY;

			// Determine player position based on configuration
			if (m_model.config().continuous) {
				playerPixelX = (int) toMetricPixel(p.x());
				playerPixelY = (int) toMetricPixel(p.y());
			} else {
				playerPixelX = (int) toPixel(p.col());
				playerPixelY = (int) toPixel(p.row());
			}

			// Calculate the center of the screen
			int centerX = m_canvas.getWidth() / 2;
			int centerY = m_canvas.getHeight() / 2;

			// Adjust x and y to center on player
			x = centerX - (playerPixelX * zoom);
			y = centerY - (playerPixelY * zoom);

		}
	}
}
