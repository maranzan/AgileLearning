package engine;

import java.awt.Graphics2D;
import oop.graphics.Canvas;

public interface IView {
	void focus(int px, int py);

	public void paint(Canvas canvas, Graphics2D g);
	
	public void zoom(int zoom);
	
	public void moveO(int x, int y);
	
	public void reset();
	
	void paint(Graphics2D g, int x, int y, float zoom);
}