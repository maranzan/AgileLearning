/*
 *  Copyright (C) Pr. Olivier Gruber <olivier dot gruber at acm dot org>
 *  
 *  This program is free software: you can redistribute it and/or modify
 *  it under the terms of the GNU General Public License as published by
 *  the Free Software Foundation, either version 3 of the License, or
 *  (at your option) any later version.
 *
 *  This program is distributed in the hope that it will be useful,
 *  but WITHOUT ANY WARRANTY; without even the implied warranty of
 *  MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 *  GNU General Public License for more details.
 *
 *  You should have received a copy of the GNU General Public License
 *  along with this program.  If not, see <http://www.gnu.org/licenses/>.
 *
 */
package shell.task1;

import oop.graphics.Canvas;
import oop.graphics.Graphics;
import oop.streams.VirtualKeyCodes;
import oop.tasks.Task;
import oop.graphics.Font;

public class TextLine {

	private Listener listener;
	private StringBuilder text;
	private int cursor_pos;
	private boolean cursor_vis = true;
	private int mouX, mouY;
	

/*
 * Listener to the evolution of this line of text. The methods must be invoked
 * on the task that set the listener.
 */
public interface Listener {
	/*
	 * Invoked when the given character is inserted at the given position in the
	 * current line of text. The valid position are within the range [0:length] with
	 * length being the current length of the line of text.
	 */
	void inserted(int pos, char c);

	/*
	 * Invoked when the given character is inserted at the given position in the
	 * current line of text. The valid position are within the range [0:length[ with
	 * length being the current length of the line of text.
	 */
	void deleted(int pos, char c);

	/*
	 * Invoked when the line of text is validated, which happens when the character
	 * '\n' has been typed. The line must not include that character '\n'.
	 */
	void validated(String line);}

	public void set(Listener l) {
		this.listener = l;
	}

	public TextLine(Canvas canvas) {
		text = new StringBuilder();
		cursor_pos = 0;
		cursor_vis = true;
		canvas.set(new PaintListener());
		canvas.set(new MouseListener());
		canvas.set(new KeyListener());
		canvas.repaint();
		Task task = Task.task();
		task.post(new Runnable() {
			public void run() {
		      cursor_vis = !cursor_vis;
		      canvas.repaint();
		      Task task = Task.task();
		      task.post(this, 500); // delay in milli-seconds
		    }
		  });
	}

	class KeyListener implements Canvas.KeyListener {

		@Override
		public void pressed(Canvas canvas, int keyCode, char keyChar) {
			// unused
		}

		@Override
		public void released(Canvas canvas, int keyCode, char keyChar) {
			if (VirtualKeyCodes.VK_ENTER == keyCode) {
				if (listener != null) {
					listener.validated(text.toString());
				}
				text.setLength(0);
				cursor_pos = 0;
				canvas.repaint();
				return;
			}
			if (keyCode == VirtualKeyCodes.VK_BACK_SPACE) {
				if (cursor_pos > 0) {
					char removed_char = text.charAt(cursor_pos - 1);
					text.deleteCharAt(cursor_pos - 1);
					cursor_pos--;
					if (listener != null) {
						listener.deleted(cursor_pos, removed_char);
					}
				}
			} else if (keyCode == VirtualKeyCodes.VK_DELETE) {
				if (cursor_pos < text.length()) {
					char removed_char = text.charAt(cursor_pos);
					text.deleteCharAt(cursor_pos);
					if (listener != null) {
						listener.deleted(cursor_pos, removed_char);
					}
				}
			} else if (keyCode == 37 && cursor_pos > 0) {
				cursor_pos--;
			} else if (keyCode == 39 && cursor_pos < text.length()) {
				cursor_pos++;
			}
			// System.out.println(keyCode);
			canvas.repaint();
		}

		@Override
		public void typed(Canvas canvas, char keyChar) {
			if (keyChar >= 32 && keyChar <= 126) {
				text.insert(cursor_pos, keyChar);
				if (listener != null) {
					listener.inserted(cursor_pos, keyChar);
				}
				cursor_pos++;
			}
			// System.out.println(keyChar);
			canvas.repaint();
		}
	}

	class MouseListener implements Canvas.MouseListener {

		@Override
		public void moved(Canvas canvas, int x, int y) {
			mouX = x;
			mouY = y;
			canvas.repaint();
		}

		@Override
		public void pressed(Canvas canvas, int bno, int x, int y) {
			// unused
		}

		@Override
		public void released(Canvas canvas, int bno, int x, int y) {
			// unused
		}
	}

	class PaintListener implements Canvas.PaintListener {

		@Override
		public void paint(Canvas canvas, Graphics g) {
			g.setColor(Graphics.Colors.black);
			g.fillRect(0, 0, canvas.getWidth(), canvas.getHeight());
			g.setColor(Graphics.Colors.white);
			g.drawString(text.toString(), mouX, mouY);
			Font font = g.getFont();
			
			if (text.length() > 0 && cursor_pos < text.length()) {
				if (cursor_vis) {
					g.setColor(Graphics.Colors.white);
					g.fillRect(cursor_pos_pix(text, cursor_pos, g) + mouX+1, mouY - 10, font.getWidth(text.charAt(cursor_pos)), 15);

					g.setColor(Graphics.Colors.black);
					StringBuilder c = new StringBuilder(1);
					c.append(text.charAt(cursor_pos));
					g.drawString(c.toString(), cursor_pos_pix(text, cursor_pos, g) + mouX, mouY);

				} else {
					g.setColor(Graphics.Colors.white);
					StringBuilder c = new StringBuilder(1);
					c.append(text.charAt(cursor_pos));
					g.drawString(c.toString(), cursor_pos_pix(text, cursor_pos, g) + mouX, mouY);
				}
			}
			else if(cursor_vis){
				g.setColor(Graphics.Colors.white);
				g.fillRect(cursor_pos_pix(text, cursor_pos, g) + mouX, mouY - 10, 10, 15);
			}
		}

		@Override
		public void visible(Canvas canvas) {
			// unused
		}

		@Override
		public void revoked(Canvas canvas) {
			// unused
		}

		public int cursor_pos_pix(StringBuilder text, int cursor_pos, Graphics g) {
			int res = 0;
			Font font = g.getFont();
			for (int i = 0; i < cursor_pos; i++) {
				res += font.getWidth(text.charAt(i));
			}
			return res;
		}


	}
}