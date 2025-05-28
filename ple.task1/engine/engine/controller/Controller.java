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
	
	
	
	class KeyListener implements Canvas.KeyListener {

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
		    	if(m_control) {
		    		m_view.moveO(1,0);
		    		break;
		    	}
		    case oop.graphics.VirtualKeyCodes.VK_RIGHT:
		    case oop.graphics.VirtualKeyCodes.VK_KP_RIGHT:
		    	if(m_control) {
		    		m_view.moveO(-1,0);
		    		break;
		    	}
		    case oop.graphics.VirtualKeyCodes.VK_UP:
		    case oop.graphics.VirtualKeyCodes.VK_KP_UP:
		    	if(m_control) {
		    		m_view.moveO(0,1);
		    		break;
		    	}
		    case oop.graphics.VirtualKeyCodes.VK_DOWN:
		    case oop.graphics.VirtualKeyCodes.VK_KP_DOWN:
		    	if(m_control) {
		    		m_view.moveO(0,-1);
		    		break;
		    	}
		    default:
		    	Controller.this.pressed(canvas,keyCode,keyChar);
			}
		}

		@Override
		public void released(Canvas canvas, int keyCode, char keyChar) {
			switch (keyCode) {
			case oop.graphics.VirtualKeyCodes.VK_SHIFT:
		    	m_shift = false;
		    	break;
			case oop.graphics.VirtualKeyCodes.VK_CONTROL:
		    	m_control = false;
		    	break;
			case oop.graphics.VirtualKeyCodes.VK_ALT:
		    	m_alt = false;
		    	break;
		    default:
		    	Controller.this.released(canvas,keyCode,keyChar);
			}
			
			
		}

		@Override
		public void typed(Canvas canvas, char keyChar) {
			switch(keyChar) {
			case '+':
		    	m_view.zoom(1);
		    	break;
			case '-':
				m_view.zoom(-1);
		    	break;
			case '=':
				m_view.reset();
		    	break;
		    default:
		    	Controller.this.typed(canvas,keyChar);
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
			Controller.this.pressed(canvas,bno,x,y);
		}

		@Override
		public void released(Canvas canvas, int bno, int x, int y) {
			Controller.this.released(canvas,bno,x,y);
		}
	}
}