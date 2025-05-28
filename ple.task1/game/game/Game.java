package game;

import java.awt.Graphics2D;
import java.util.Iterator;

import engine.IModel;
import engine.IModel.Config;
import engine.controller.Controller;
import engine.model.Entity;
import engine.model.Model;
import engine.model.Player;
import engine.model.Plot;
import engine.utils.Utils;
import engine.view.View;
import oop.graphics.Canvas;

public class Game {
	private Canvas m_canvas;
	private Model m_model;
	private View m_view;
	private Controller m_controller;
	private Ticker t;
	private int period = 1000 / 30;
	private int ticks = 0;

	Game(Canvas canvas, int nrows, int ncols) {
		this.m_canvas = canvas;

		Config conf = new Config();
		conf.tore = true;

		m_model = new Model(nrows, ncols);
		m_model.config(conf); // configure before adding entities

		

		m_view = new View0(canvas, m_model);
		
		new Player(m_model, 5, 5, 0, true);
		new Plot(m_model, 100,100,0,false);
		
		
		m_controller = new Controller0(canvas, m_model, m_view);

		t = new Ticker(this);
		ticks -= period;
	}

	public void paint(Canvas canvas, Graphics2D g) {
		m_view.paint(canvas, g);
	}

	int ms = 0;
	
	private Utils Ut = new Utils();
	public void tick(int t) {
		ms += t;
		if (ms > period) {
			Iterator i = m_model.entities();
			while(i.hasNext()) {
				Entity e = (Entity) i.next();
				e.moveEntity(ms, 100);
			}
			
			aim(Ut, m_model.player());
			ms = 0;
		}
	}
	protected void aim(Utils Ut, Entity p) {
		p = m_model.player();
		int orientation = Ut.theta((float)(m_view.distXpx(m_model.mousex()) - (int)p.col()),
				(float)(m_view.distYpx(m_model.mousey()) - (int)p.row()));
		p.face(orientation);
	}

}
