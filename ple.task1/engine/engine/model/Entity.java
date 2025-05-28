package engine.model;

import java.awt.Polygon;

public abstract class Entity {
  protected Model m_model;
  protected double m_row, m_col;
  protected int m_orientation;
  protected boolean continuous;

  protected Entity(Model m, int r, int c, int o, boolean cont) {
    m_model = m;
    m_row = r;
    m_col = c;
    m_orientation = normalize(o);
    m_model.addAt(this);
    continuous = cont;
  }
  
  public abstract void moveEntity(int ms, int nerf);
  
  public abstract Polygon skin();
  
  // Normalize an angle back to the range [0:360[
  private int normalize(int angle) {
   while(angle>=360) {
	   angle-=360;
   }
   while(angle<0) {
	   angle+=360;
   }
   return angle;
  }

  /*
   * Rotate the entity by the given angle
   */
  public void rotate(int theta) {
    m_orientation += theta;
    m_orientation = normalize(m_orientation);
  }

  /*
   * Get the entity to face the orientation 
   * match the given angle
   */
  public void face(int theta) {
    m_orientation = theta;
    m_orientation = normalize(m_orientation);
  }

  public int orientation() {
    return m_orientation;
  }

  public double row() {
    return m_row;
  }

  public double col() {
    return m_col;
  }
  
  public boolean continuous() {
	  return continuous;
  }
  
  public int gridX() {
	  return (int) (m_col/m_model.pxPerMeter(1));
  }
  
  public int gridY() {
	  return (int) (m_row/m_model.pxPerMeter(1));
  }

  /*
   * Move this entity in the model by the given
   * count of rows and columns.
   */
  public void move(double nrows, double ncols) {
    m_model.move(this, nrows, ncols);
  }
  
}
