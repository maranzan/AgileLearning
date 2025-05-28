package engine.view;

import java.awt.Graphics2D;
import java.awt.Polygon;
import java.awt.geom.AffineTransform;

import engine.IModel;
import engine.IView;
import engine.model.Player;
import oop.graphics.Canvas;
import oop.graphics.Color;
import oop.tasks.Task;

public abstract class View implements IView{

  private Canvas m_canvas;
  protected IModel m_model;
  protected int px;
  protected int py;
  protected int cellsize;
  protected Player p;
  protected int zoom = 1;
  protected int oX = 0;
  protected int oY = 0;
  
  protected View(Canvas canvas, IModel model) {
    m_canvas = canvas;
    m_model = model;
    model.setView(this);
    Player p = m_model.player();
  }
  
  public abstract void focus(int px, int py);
  
  public abstract void paint(Canvas canvas, Graphics2D g);
  
  public void zoom(int zoom) {
	this.zoom+=zoom;
	
	if(this.zoom>5) {
		this.zoom = 5;
	}
	if(this.zoom<=1) {
		this.zoom=1;
	}
  }
  
  public void moveO(int x, int y) {
	  oX+=x;
	  oY+=y;
	  if(oX>0) {
		  oX=0;
	  }
	  if(oY>0) {
		  oY=0;
	  }
  }
  
  public int distXpx(int px) {
	  return (px/zoom-oX*zoom);
  }
  public int distYpx(int py) {
	  return (py/zoom-oY*zoom);
  }
  
  //donne la distance en px a l'origine d'une cellule
  public int distToO(int cell) {
	  return cell*cellsize*zoom+cellsize*zoom/2;
  }
  
  //donne la distance a l'origine d'une cellule en px
  public int cellsTo0(int cells, int o) {
	  return (cells+o*cellsize*zoom)*cellsize*zoom;
  }
  
  public void reset() {
	  zoom = 1;
	  oX=0;
	  oY=0;
  }
  
  public void paint(Graphics2D g, int x, int y, float zoom) {
	  g.translate(x, y);
	  g.scale(zoom,zoom);
	  }
  
  protected void debugMode(Canvas canvas, Graphics2D g) {
	  int ratio = 5;
	  int min;
	  boolean ro;
	  
	  g.setColor(java.awt.Color.GRAY);
	  g.fillRect(0, 0, canvas.getWidth(), canvas.getHeight());
	  g.setColor(java.awt.Color.BLACK);
	  
	  if(canvas.getHeight()<canvas.getWidth()) {
		  min = canvas.getHeight();
		  ro=false;
	  }
	  else {
		  min = canvas.getWidth();
		  ro=true;
	  }
	  
	  if(ro) {
		  cellsize = min/m_model.ncols();
	  }
	  else {
		  cellsize = min/m_model.nrows();
	  }
	  int ligne = (cellsize/ratio)/zoom;
	  min-=ligne;
	  for(int i = 0; i<=m_model.nrows();i++) {
		  g.fillRect(i*cellsize*zoom,0, ligne, cellsize*m_model.ncols()+ligne);
	  }
	  for(int i = 0; i<=m_model.ncols();i++) {
		  g.fillRect(0, i*cellsize*zoom, cellsize*m_model.nrows()+ligne, ligne);
	  }
  }
  
  
  

}
