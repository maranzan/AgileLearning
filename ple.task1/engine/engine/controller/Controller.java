package engine.controller;

import engine.IController;
import engine.IModel;
import engine.IView;
import engine.controller.Controller.KeyListener;
import engine.controller.Controller.MouseListener;
import engine.model.Model;
import engine.view.View;
import oop.graphics.Canvas;

public abstract class Controller implements IController {
	protected Canvas m_canvas;
	protected IView m_view;
	protected IModel m_model;
	protected boolean m_shift;
	protected boolean m_control;
	protected boolean m_alt;

	public Controller(Canvas canvas, IModel model, View view) {
		m_canvas = canvas;
		m_model = model;
		m_view = view;
		canvas.set(new MouseListener());
		canvas.set(new KeyListener());
	}

	protected abstract void pressed(Canvas canvas, int keyCode, char keyChar);

	protected abstract void released(Canvas canvas, int keyCode, char keyChar);

	protected abstract void typed(Canvas canvas, char keyChar);

	protected abstract void pressed(Canvas canvas, int bno, int x, int y);

	protected abstract void released(Canvas canvas, int bno, int x, int y);

	protected abstract void moved(Canvas canvas, int px, int py);
	
	public abstract void arrow(double x, double y);

	class KeyListener implements Canvas.KeyListener {

		double Left = 0;
		double Right = 0;
		double Up = 0;
		double Down = 0;
		
		@Override
		public void pressed(Canvas canvas, int keyCode, char keyChar) {
			switch (keyCode) {
			case oop.graphics.VirtualKeyCodes.VK_SHIFT:
				m_shift = true;
				break;
			case oop.graphics.VirtualKeyCodes.VK_CONTROL:
				m_control = true;
				break;
			case oop.graphics.VirtualKeyCodes.VK_ALT:
				m_alt = true;
				break;

			case oop.graphics.VirtualKeyCodes.VK_LEFT:
			case oop.graphics.VirtualKeyCodes.VK_KP_LEFT:
				Left = -1;
				break;
			case oop.graphics.VirtualKeyCodes.VK_RIGHT:
			case oop.graphics.VirtualKeyCodes.VK_KP_RIGHT:
				Right = 1;
				break;
			case oop.graphics.VirtualKeyCodes.VK_UP:
			case oop.graphics.VirtualKeyCodes.VK_KP_UP:
				Up = -1;
				break;
			case oop.graphics.VirtualKeyCodes.VK_DOWN:
			case oop.graphics.VirtualKeyCodes.VK_KP_DOWN:
				Down = 1;
				break;
			default:
				Controller.this.pressed(canvas, keyCode, keyChar);
			}
			if(m_control) {
				m_view.speed(Left + Right, Up + Down);
			}
			else {
				arrow(Left + Right, Up + Down);
			}
		}

		@Override
		public void released(Canvas canvas, int keyCode, char keyChar) {
			switch (keyCode) {
			case oop.graphics.VirtualKeyCodes.VK_SHIFT:
				m_shift = false;
				break;
			case oop.graphics.VirtualKeyCodes.VK_CONTROL:
				Left = 0;
				Right = 0;
				Up = 0;
				Down = 0;
				m_control = false;
				break;
			case oop.graphics.VirtualKeyCodes.VK_ALT:
				m_alt = false;
				break;
			case oop.graphics.VirtualKeyCodes.VK_LEFT:
			case oop.graphics.VirtualKeyCodes.VK_KP_LEFT:
					Left = 0;
					break;
			case oop.graphics.VirtualKeyCodes.VK_RIGHT:
			case oop.graphics.VirtualKeyCodes.VK_KP_RIGHT:
					Right = 0;
					break;
			case oop.graphics.VirtualKeyCodes.VK_UP:
			case oop.graphics.VirtualKeyCodes.VK_KP_UP:
					Up = 0;
					break;
			case oop.graphics.VirtualKeyCodes.VK_DOWN:
			case oop.graphics.VirtualKeyCodes.VK_KP_DOWN:
					Down = 0;
					break;
			default:
				Controller.this.released(canvas, keyCode, keyChar);
			}
			if(m_control) {
				m_view.speed(Left + Right, Up + Down);
				arrow(0,0);
			}
			else {
				m_view.speed(0,0);
				arrow(Left + Right, Up + Down);
			}
		}

		@Override
		public void typed(Canvas canvas, char keyChar) {
			switch (keyChar) {
			case '+':
				m_view.zoom(1);
				break;
			case '-':
				m_view.zoom(-1);
				break;
			case '=':
				m_view.zoom(0);
				break;
			default:
				Controller.this.typed(canvas, keyChar);
			}

		}
	}

	class MouseListener implements Canvas.MouseListener {

		@Override
		public void moved(Canvas canvas, int px, int py) {
			Controller.this.moved(canvas, px, py);
		}

		@Override
		public void pressed(Canvas canvas, int bno, int x, int y) {
			Controller.this.pressed(canvas, bno, x, y);
		}

		@Override
		public void released(Canvas canvas, int bno, int x, int y) {
			Controller.this.released(canvas, bno, x, y);
		}
	}
}