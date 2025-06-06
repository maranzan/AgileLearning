package engine.model;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

import engine.IModel;
import engine.IView;
import engine.view.View;

public class Model implements IModel {
	private int m_ncols, m_nrows;
	private Entity[][] m_grid;
	private Player m_player;
	private List<Entity> m_entities;
	private View m_view;
	private Config m_conf;
	private int mouseX;
	private int mouseY;
	protected boolean gravity = false;

	public Model(int nr, int nc) {
		m_ncols = nc;
		m_nrows = nr;
		m_grid = new Entity[nr][nc];
		m_entities = new LinkedList<Entity>();
	}

	/*
	 * A callback from the constructor of an entity to notify this model of a new
	 * entity to add to this model.
	 */
	protected void addAt(Entity e) {
		m_entities.add(e);
		m_view.birth(e);
	}
	
	/*protected void removeAt(Entity e) {
		m_grid[e.m_row][e.m_col] = null;
		m_entities.remove(e);
	}*/

	public void setPlayer(Player p) {
		m_player = p;
	}

	public void setView(View v) {
		m_view = v;
	}

	/*
	 * Move the given entity from its current location by adding the given number of
	 * rows and columns to its current location.
	 */
	public boolean move(Entity e, double nrows, double ncols) {
	    int tempc = (int) ncols + e.m_col;
	    int tempr = (int) nrows + e.m_row;
	    tempc = (int) normalize(tempc, ncols());
	    tempr = (int) normalize(tempr, nrows());
		if(cell(tempr,tempc) != null) {
			e.collision(cell(tempr,tempc));
			return false;
		}
		m_grid[e.row()][e.col()] = null;
		m_grid[tempr][tempc] = e;
	    e.m_col = tempc;
	    e.m_row = tempr;
	    e.posX = e.m_row;
		e.posY = e.m_col;
		e.posX += 0.5;
		e.posY += 0.5;
		return true;
	}

	
	public Entity cell(int x, int y) {
		return m_grid[(int) normalize(x,nrows())][(int) normalize(y,ncols())];
	}

	/*
	 * Normalize a number back to the range [0,lengh[
	 */
	private double normalize(double n, int length) {
		if(m_conf.tore) {
			if(n>=length) {
				n= 0;
			}
			if(n<0) {
				n= length - 1;
			}
		}
		else {
			while (n >= length) {
				n -= length;
			}
			while (n < 0) {
				n += length;
			}
		}
		
		return n;
	}

	@Override
	public Entity entity(int r, int c) {
		return m_grid[r][c];
	}

	@Override
	public Iterator<Entity> entities() {
		return m_entities.iterator();
	}

	@Override
	public Config config() {
		return m_conf;
	}

	@Override
	public void config(Config c) {
		m_conf = c;
	}

	@Override
	public Player player() {
		return m_player;
	}

	@Override
	public int ncols() {
		return m_ncols;
	}

	@Override
	public int nrows() {
		return m_nrows;
	}

	public int pxPerMeter() {
		return m_view.pxPerMeter();
	}

	public void mouse(int x, int y) {
		mouseX = x;
		mouseY = y;
	}

	public int mousex() {
		return mouseX;
	}

	public int mousey() {
		return mouseY;
	}
	
	public View view() {
		return m_view;
	}
	
	
	
	public double orientationTo(Entity e,double x, double y) {
		return m_view.orientationTo(e.posX,e.posY,x, y);
	}
	public double orientationTo(Entity self,Entity target) {
		return m_view.orientationTo(self.posX,self.posY,target.posX, target.posY);
	}
	public double orientationTo(double ox, double oy,double x, double y) {
		return m_view.orientationTo(ox,oy,x, y);
	}
	public double orientationToMouse(Entity self) {
		return m_view.orientationTo(self.posX,self.posY,mouseX,mouseY);
	}

	@Override
	public void register(IView v) {
		m_view = (View) v;
		
	}

	@Override
	public void unregister(IView v) {
		// TODO Auto-generated method stub
		
	}
}
