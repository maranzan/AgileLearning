package engine.model;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

import engine.view.View;

public class Model {
  private int m_ncols, m_nrows;
  private Entity[][] m_grid;
  private Player m_player;
  private List<Entity> m_entities;
  private View m_view;
  private Config m_conf;

  public Model(int nr, int nc) {
    m_ncols = nc;
    m_nrows = nr;
    m_grid = new Entity[nr][nc];
    m_entities = new LinkedList<Entity>();
    m_player = new Player(this,0,0,0);
    addAt(m_player);
  }

  /* 
   * A callback from the constructor of an entity
   * to notify this model of a new entity to add
   * to this model.
   */
  void addAt(Entity e) {
    m_entities.add(e);
  }

  /*
   * Move the given entity from its current location
   * by adding the given number of rows and columns
   * to its current location.
   */
  void move(Entity e, int nrows, int ncols) {
	  int tempr = e.m_row + nrows;
	  int tempc = e.m_col + ncols;
	  
	  
	    if(config().tore) {
	    	tempr = normalize(tempr,nrows());
	    	tempc = normalize(tempc,ncols());
	    }
	    else {
	    	if(ncols()<=tempc) {
	    		tempc = ncols()-1;
	    	}
	    	if(nrows()<=tempr) {
	    		tempr = nrows()-1;
	    	}
	    	if(0>tempc) {
	    		tempc = 0;
	    	}
	    	if(0>tempr) {
	    		tempr = 0;
	    	}
	    }
	    if(m_grid[e.m_row][e.m_col] == null) {
			  e.m_col = tempc;
			  e.m_row = tempr;
		  }
	    
	  }

  /* 
   * Normalize a number back to the range [0,lengh[
   */
  private int normalize(int n, int length) {
	  while(n>=length) {
		   n-=length;
	   }
	   while(n<0) {
		   n+=length;
	   }
	   return n;
  }

  public Entity entity(int r, int c) {
    return m_grid[r][c];
  }

  public Iterator<Entity> entities() {
    return m_entities.iterator();
  }

  public Config config() {
    return m_conf;
  }
  
  public void config(Config c) {
    m_conf = c;
  }

  public Player player() {
    return m_player;
  }

  public int ncols() {
    return m_ncols;
  }

  public int nrows() {
    return m_nrows;
  }

}
