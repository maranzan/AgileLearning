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
		conf.gravity = 0;

		m_model = new Model(nrows, ncols);
		m_model.config(conf); // configure before adding entities

		m_view = new View0Player(canvas, m_model);

		m_controller = new Controller0(canvas, m_model, m_view);

		t = new Ticker(this);

		new Player(m_model, 1, 1, 0);
		for (int i = 0; i < m_model.ncols(); i++) {
			new Plot(m_model, 0, i, 0);
		}
		for (int y=0;y<5;y++) {
			for (int i = 0; i < m_model.ncols(); i++) {
				new Plot(m_model, m_model.nrows()-y-1, i, 0);
			}
		
		}

	}

	public void paint(Canvas canvas, Graphics2D g) {
		m_view.paint(canvas, g);
	}

	int ms = 0;

	private Utils Ut = new Utils();

	public void tick(int t) {
		ms += t;
		if (ms > period) {
			tickActions(ms);
			ms = 0;
		}
	}

	private void tickActions(int ms) {
		m_view.moveBySpeed(ms);
		Iterator i = m_model.entities();
		while (i.hasNext()) {
			Entity e = (Entity) i.next();
			e.tick(ms);
		}
	}

}
