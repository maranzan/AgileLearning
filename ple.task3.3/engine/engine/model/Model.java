package engine.model;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

import engine.IModel;
import engine.IView;
import engine.brain.Brain;
import engine.view.View;

public class Model implements IModel {
	private int m_ncols, m_nrows;
	private Entity[][] m_grid;
	private Player m_player;
	private List<Entity> m_entities;
	public View m_view;
	private Config m_conf;
	public Brain brain; //TODO
	
	public Model(int nr, int nc) {
		m_nrows = nr;
		m_ncols = nc;
		brain = new Brain();
		m_grid = new Entity[nr][nc];
		m_entities = new LinkedList<Entity>();
	}
	
	public void tick(int ms) {
		brain.think(ms);
		m_view.moveBySpeed(ms);
		for (Entity e : m_entities)
			e.tick(ms);
	}

	/*
	 * A callback from the constructor of an entity to notify this model of a new
	 * entity to add to this model.
	 */
	protected void addAt(Entity e) {
		m_entities.add(e);
		brain.add(e);
		m_view.birth(e);
		m_grid[e.m_row][e.m_col] = e;
	}

	/*
	 * protected void removeAt(Entity e) { m_grid[e.m_row][e.m_col] = null;
	 * m_entities.remove(e); }
	 */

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
	public void move(Entity e, double x, double y) {
		
		double tempr = x + e.x;
		double tempc = y + e.y;
		
		tempc = normalize(tempc, ncols());
		tempr = normalize(tempr, nrows());
		
		boolean left = (e.x%1>0 && e.x%1<0.2);
		boolean right = (e.x%1>0.8);
		boolean up = (e.y%1>0 && e.y%1<0.2);
		boolean down = (e.y%1>0.8);
		if(up) {
			if(y<0) {
				if (cell((int)e.x, (int)e.y-1) != null) {
					e.collision(cell((int)e.x, (int)e.y-1));
					tempc = e.y;
					e.speedY = 0;
				}
				if(left) {
					if (cell((int)e.x-1, (int)e.y-1) != null) {
						e.collision(cell((int)e.x-1, (int)e.y-1));
						tempc = e.y;
						e.speedY = 0;
					}
				}
				if(right) {
					if (cell((int)e.x+1, (int)e.y-1) != null) {
						e.collision(cell((int)e.x+1, (int)e.y-1));
						tempc = e.y;
						e.speedY = 0;
					}
				}
			}
		}
		if(down) {
			if(y>0) {
				if (cell((int)e.x, (int)e.y+1) != null) {
					e.collision(cell((int)e.x, (int)e.y+1));
					tempc = e.y;
					e.speedY = 0;
				}
				if(left) {
					if (cell((int)e.x-1, (int)e.y+1) != null) {
						e.collision(cell((int)e.x-1, (int)e.y+1));
						tempc = e.y;
						e.speedY = 0;
					}
				}
				if(right) {
					if (cell((int)e.x+1, (int)e.y+1) != null) {
						e.collision(cell((int)e.x+1, (int)e.y+1));
						tempc = e.y;
						e.speedY = 0;
					}
				}
			}
		}
		if(right) {
			if(x>0) {
				if (cell((int)e.x+1, (int)e.y) != null) {
					e.collision(cell((int)e.x+1, (int)e.y));
					tempr = e.x;
					e.speedX = 0;
				}
				if(up) {
					if (cell((int)e.x+1, (int)e.y-1) != null) {
						e.collision(cell((int)e.x+1, (int)e.y-1));
						tempr = e.x;
						e.speedX = 0;

					}
				}
				if(down) {
					if (cell((int)e.x+1, (int)e.y+1) != null) {
						e.collision(cell((int)e.x+1, (int)e.y+1));
						tempr = e.x;
						e.speedX = 0;

					}
				}
			}
		}
		if(left) {
			if(x<0) {
				if (cell((int)e.x-1, (int)e.y) != null) {
					e.collision(cell((int)e.x-1, (int)e.y));
					tempr = e.x;
					e.speedX = 0;

				}
				if(up) {
					if (cell((int)e.x-1, (int)e.y-1) != null) {
						e.collision(cell((int)e.x-1, (int)e.y-1));
						tempr = e.x;
						e.speedX = 0;

					}
				}
				if(down) {
					if (cell((int)e.x-1, (int)e.y+1) != null) {
						e.collision(cell((int)e.x-1, (int)e.y+1));
						tempr = e.x;
						e.speedX = 0;

					}
				}
			}
		}
		
		m_grid[(int)e.x][(int)e.y] = null;
		m_grid[(int)tempr][(int)tempc] = e;
		e.x = tempr;
		e.y = tempc;
	}

	public Entity cell(int xn, int yn) {
		return m_grid[(int) normalize(xn, nrows())][(int) normalize(yn, ncols())];
	}

	
	public double normalize(double n, int length) {
		if (m_conf.tore) {
			if (n >= length) {
				n = 0;
			}
			if (n < 0) {
				n = length - 1;
			}
		} else {
			while (n > length -1) {
				n = length - 1;
			}
			while (n < 0) {
				n = 0;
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


	public View view() {
		return m_view;
	}

	@Override
	public void register(IView v) {
		m_view = (View) v;

	}

	@Override
	public void unregister(IView v) {
		// TODO Auto-generated method stub

	}

	public void death(Entity entity) {
		m_grid[entity.m_row][entity.m_col] = null;
		m_entities.remove(entity);
		m_view.death(entity);
	}
}
