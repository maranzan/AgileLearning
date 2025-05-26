package engine.view;

import java.awt.Graphics2D;
import java.awt.Polygon;
import java.awt.geom.AffineTransform;

import engine.model.Model;
import engine.model.Player;
import oop.graphics.Canvas;
import oop.graphics.Color;
import oop.tasks.Task;

public class View {

  private Canvas m_canvas;
  private Model m_model;
  private int px;
  private int py;
  public View(Canvas canvas, Model model) {
    m_canvas = canvas;
    m_model = model;
  }

  public void mouse(int px, int py) {
    this.px = px;
    this.py = py;
  }
  
  public void focus(int px, int py) {
	  //
  }

  public void paint(Canvas canvas, Graphics2D g) {
    
    // paint the grid with black lines 
    // and grey background.
    
    // paint the string "Hello", with yellow ink 
    // on a blue background, where the left-lower corner
    // of the blue background is at the mouse position
    
    // then paint the player's entity.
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
	  int cellsize;
	  if(ro) {
		  cellsize = min/m_model.ncols();
	  }
	  else {
		  cellsize = min/m_model.nrows();
	  }
	  int ligne = cellsize/ratio;
	  min-=ligne;
	  for(int i = 0; i<=m_model.ncols();i++) {
		  g.fillRect(i*cellsize, 0, ligne, cellsize*m_model.ncols()+ligne);
	  }
	  for(int i = 0; i<=m_model.ncols();i++) {
		  g.fillRect(0, i*cellsize, cellsize*m_model.nrows()+ligne, ligne);
	  }
	  g.setColor(java.awt.Color.BLUE);
	  g.fillRect(px,py-cellsize, 2*cellsize, cellsize);
	  g.setColor(java.awt.Color.YELLOW);
	  g.drawString("Hello", px, py);
	  g.setColor(java.awt.Color.WHITE);
	  Player p = m_model.player();
	  
	  Polygon triangle = new Polygon();
	  
	  int offset = cellsize/8;

      int x1 = 0, y1 = -cellsize/3;
      int x2 = -cellsize/3, y2 = cellsize/3;
      int x3 = cellsize/3, y3 = cellsize/3; 
      
     
      triangle.addPoint(x1, y1);
      triangle.addPoint(x2, y2);
      triangle.addPoint(x3, y3);
      
	  paintPlayer(g,p,p.col()*cellsize+(cellsize/2)+cellsize/10,p.row()*cellsize+(cellsize/2),triangle);
  }
  
  private void paintPlayer(Graphics2D g, Player p, int x, int y, Polygon pg) {
    int d = p.orientation();
    double rot = Math.toRadians(d);
    AffineTransform saved = g.getTransform();
    g.translate(x, y);
    g.rotate(rot);
    g.fillPolygon(pg);
    g.setTransform(saved);
  }

}
