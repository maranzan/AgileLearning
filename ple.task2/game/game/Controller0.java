package game;

import engine.IModel;
import engine.controller.Controller;
import engine.model.Player;
import engine.utils.Utils;
import engine.view.View;
import oop.graphics.Canvas;
import oop.tasks.Task;

public class Controller0 extends Controller {
	private Canvas m_canvas;
	private View m_view;
	private IModel m_model;
	private boolean posted = false;
	private int px;
	private int py;

	public Controller0(Canvas canvas, IModel model, View view) {
		super(canvas, model, view);
		m_canvas = canvas;
		m_model = model;
		m_view = view;

	}

	protected int left = 0;
	protected int right = 0;
	protected int down = 0;
	protected int up = 0;

	@Override
	protected void pressed(Canvas canvas, int keyCode, char keyChar) {
		switch (keyCode) {

		case oop.graphics.VirtualKeyCodes.VK_T:
			m_model.player().target(true);
			break;

		case oop.graphics.VirtualKeyCodes.VK_SPACE:
			m_model.player().shoot();
			break;
		case oop.graphics.VirtualKeyCodes.VK_LEFT:
		case oop.graphics.VirtualKeyCodes.VK_KP_LEFT:
			if (m_shift) {
				m_model.player().stunt().rotateDelayed((int) Utils.theta(-1, 0));
			} else {
				m_model.player().stunt().moveDelayed(-1, 0);
			}
			break;
		case oop.graphics.VirtualKeyCodes.VK_RIGHT:
		case oop.graphics.VirtualKeyCodes.VK_KP_RIGHT:
			if (m_shift) {
				m_model.player().stunt().rotateDelayed((int) Utils.theta(1, 0));
			} else {
				m_model.player().stunt().moveDelayed(1, 0);
			}
			break;
		case oop.graphics.VirtualKeyCodes.VK_UP:
		case oop.graphics.VirtualKeyCodes.VK_KP_UP:
			if (m_shift) {
				m_model.player().stunt().rotateDelayed((int) Utils.theta(0, -1));
			} else {
				m_model.player().stunt().moveDelayed(0, -1);
			}
			break;
		case oop.graphics.VirtualKeyCodes.VK_DOWN:
		case oop.graphics.VirtualKeyCodes.VK_KP_DOWN:
			if (m_shift) {
				m_model.player().stunt().rotateDelayed((int) Utils.theta(0, 1));
			} else {
				m_model.player().stunt().moveDelayed(0, 1);
			}
			break;
		}
	}

	@Override
	protected void released(Canvas canvas, int keyCode, char keyChar) {
		switch (keyCode) {
		case oop.graphics.VirtualKeyCodes.VK_T:
			m_model.player().target(false);
			break;
		}

	}

	@Override
	protected void typed(Canvas canvas, char keyChar) {
		// TODO Auto-generated method stub

	}

	@Override
	protected void pressed(Canvas canvas, int bno, int x, int y) {
		switch (bno) {
		case 1:
			m_model.player().shoot();
			break;
		case 3:
			m_model.player().target(true);
			break;
		}

	}

	@Override
	protected void released(Canvas canvas, int bno, int x, int y) {
		switch (bno) {
		case 1:
			//
			break;
		case 3:
			m_model.player().target(false);
			break;
		}

	}

	@Override
	protected void moved(Canvas canvas, int px, int py) {
		m_model.mouse(px, py);

	}

}
