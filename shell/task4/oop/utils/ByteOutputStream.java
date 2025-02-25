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
package oop.utils;

import oop.streams.OutputStream;
import oop.streams.Stream.Listener;

public class ByteOutputStream extends ByteStream implements OutputStream {
	ByteInputStream is;
	int writtingSpace;
	
	public ByteOutputStream(int capacity) {
		super(new ByteRing(capacity));
		writtingSpace = capacity - 1;
	}

	@Override
	public void write(byte bits) {
		if (available()) {
			m_ring.push(bits);
			writtingSpace--;
			is.inc_unRead();
		} else {
			throw new IllegalStateException();
		}
		
	}

	@Override
	public int write(byte[] bytes, int offset, int length) {
		int writtenBytes = 0;
		for (int i = 0; i < length; i++) {
			if (available()) {
				write(bytes[i]);
				writtenBytes++;
			} else {
				throw new IllegalStateException();
			}
		}

		return writtenBytes;

	}

	@Override
	public boolean available() {
		return writtingSpace>0 && !m_ring.closed();
	}

	@Override
	public void set(Listener l) {
		this.l = l;
	}
	
	public void set(ByteInputStream is) {
		this.is = is;
	}
	
	public void inc_writtingSpace() {
		writtingSpace++;
		if(l!=null) {
			l.available(this);
		}
		
	}

}
