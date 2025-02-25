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

import oop.streams.InputStream;
import oop.streams.OutputStream;
import oop.streams.Stream.Listener;

public class ByteInputStream extends ByteStream implements InputStream {
	ByteOutputStream os;
	int unRead = 0;

  public ByteInputStream(ByteOutputStream os) {
    super(os.m_ring);
    this.os = os;
    this.os.set(this);
  }

  @Override
  public byte read() {
	  byte b = m_ring.pull();
    	os.inc_writtingSpace();
    	unRead--;
    	return b;
    
  }

  @Override
  public int read(byte[] bytes, int offset, int length) {
	  int readBytes = 0;
		for (int i = 0; i < length; i++) {
			if (available()) {
				bytes[i]=read();
				readBytes++;
			} else {
				throw new IllegalStateException();
			}
		}

		return readBytes;
  }
  
  @Override
  public boolean available() {
	  return unRead>0 && !m_ring.closed();
  }
  
  @Override
	public void set(Listener l) {
		this.l = l;
	}
  
  public void inc_unRead() {
	  unRead++;
	  l.available(os);
  }
}
