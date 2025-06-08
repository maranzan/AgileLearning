package game;

import java.awt.Graphics2D;
import java.util.Iterator;

import engine.IModel.Config;
import engine.controller.Controller;
import engine.model.entities.Bullet;
import engine.model.entities.Robot;
import engine.model.Entity;
import engine.model.Model;
import engine.model.Player;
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

		m_model = new Model(ncols, nrows);
		m_model.config(conf); // configure before adding entities

		m_view = new View0(canvas, m_model);

		m_controller = new Controller0(canvas, m_model, m_view);
		
		new Player(m_model, 1, 1, 0);
		
		new Robot(m_model, 10,3,180,0);
		
		new Bullet(m_model, 10, 10, 0);
		
		t = new Ticker(this);

		

		
//		for(int i = 0;i<1;i++) {
//			new BotDoll(m_model, 11, i, 0, 1);
//		}

	}

	public void paint(Canvas canvas, Graphics2D g) {
		m_view.paint(canvas, g);
	}


	private Utils Ut = new Utils();

	public void tick(int t) {
		m_model.tick(t);
	}


}
