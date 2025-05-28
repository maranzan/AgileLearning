package engine.model;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

import engine.IModel;
import engine.view.View;

public class Model implements IModel{
	private int m_ncols, m_nrows;
	private Entity[][] m_grid;
	private Player m_player;
	private List<Entity> m_entities;
	private View m_view;
	private Config m_conf;
	private int mouseX;
	private int mouseY;

	public Model(int nr, int nc) {
		m_ncols = nc;
		m_nrows = nr;
		m_grid = new Entity[nr][nc];
		m_entities = new LinkedList<Entity>();
		//m_player = new Player(this, 0, 0, 0, true);
		//addAt(m_player);
	}

	/*
	 * A callback from the constructor of an entity to notify this model of a new
	 * entity to add to this model.
	 */
	protected void addAt(Entity e) {
		m_entities.add(e);
	}
	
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
	protected void move(Entity e, double nrows, double ncols) {
		double tempr = e.m_row + nrows;
		double tempc = e.m_col + ncols;

		if (config().tore) {
			tempr = normalize(tempr, nrows()*pxPerMeter(1));
			tempc = normalize(tempc, ncols()*pxPerMeter(1));
			
		} else {
			if (ncols() <= tempc) {
				tempc = ncols() - 1;
			}
			if (nrows() <= tempr) {
				tempr = nrows() - 1;
			}
			if (0 > tempc) {
				tempc = 0;
			}
			if (0 > tempr) {
				tempr = 0;
			}
		}
		if (!e.continuous() && m_grid[(int)tempr][(int)tempc] == null) {
			m_grid[(int)e.m_row][(int)e.m_col] = null;
			m_grid[(int)tempr][(int)tempc] = e;
			e.m_col = tempc;
			e.m_row = tempr;
			
		}
		if(e.continuous()) {
			e.m_col = tempc;
			e.m_row = tempr;
		}
		

	}

	/*
	 * Normalize a number back to the range [0,lengh[
	 */
	private double normalize(double n, int length) {
		while (n >= length) {
			n -= length;
		}
		while (n < 0) {
			n += length;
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
	
	public int pxPerMeter(int cells) {
		return m_view.cellsTo0(cells,0);
	}
	
	public void mouse(int x, int y) {
		mouseX=x;
		mouseY=y;
	}
	public int mousex() {
		return mouseX;
	}
	public int mousey() {
		return mouseY;
	}

}
