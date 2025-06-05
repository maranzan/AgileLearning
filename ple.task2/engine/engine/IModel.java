package engine;

import java.util.Iterator;

import engine.model.*;
import engine.view.View;

public interface IModel {
	//int orientationTo(double ox, double oy, double x, double y);
	int ncols();

	int nrows();

	Player player();

	Iterator<Entity> entities();

	Entity entity(int r, int c);
	
	void setView(View view);

	public class Config {
		public boolean tore;
		public double gravity = 0;
	}

	Config config();

	void config(Config c);

	void mouse(int px, int py);
	
	int pxPerMeter();
	
	public double orientationTo(Entity self,Entity target);
	public double orientationTo(Entity self,double x, double y);
	public double orientationToMouse(Entity self);
	
	public void register(IView v);
	public void unregister(IView v);

	
}