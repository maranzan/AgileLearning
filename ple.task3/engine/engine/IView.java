package engine;

import java.awt.Graphics2D;

import engine.model.Entity;
import oop.graphics.Canvas;

public interface IView {
	void focus(int px, int py);

	public void paint(Canvas canvas, Graphics2D g);
	
	//ajoute x et y aux coordonees de la view
	public void move(double x, double y);
	
	//ajoute x a la valeur du zoom si 1<zoom+x<5
	//si zoom = 0 -> reset la view
	public void zoom(double x);
	
	//donne le nombre de pixel pour representer un metre a l'ecran
	public int pxPerMeter();
	
	//set la vitesse de la view
	 public void speed(double d, double e);
	
	//donne l'orientation pour viser x;y
	public double orientationTo(double ox, double oy,double x, double y);
	public double orientationTo(double ox, double oy,int px, int py);
	
	public void birth(Entity e);
	public void death(Entity e);
	
	
}