package engine;

import java.util.Iterator;

import engine.model.Entity;
import engine.model.Player;
import engine.view.View;

public interface IModel {
	int ncols();

	int nrows();

	Player player();

	Iterator<Entity> entities();

	Entity entity(int r, int c);

	public class Config {
		public boolean tore;
	}

	Config config();

	void config(Config c);
	
	public int pxPerMeter(int px);
	
	public void setPlayer(Player p);
	public void setView(View v);
	public void mouse(int x, int y);
	public int mousex();
	public int mousey();
	
}