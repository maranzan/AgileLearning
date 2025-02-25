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
import oop.streams.Stream;
import oop.streams.Stream.Listener;

/*
 * An instance of this class wraps an output stream
 * and offers a buffered output stream, that is, 
 * an output stream that always accepts to write all 
 * the given bytes, buffering them if necessary.
 * 
 * The buffering scheme is a list of chunks, each chunk
 * being of the capacity given to the constructor. The 
 * written bytes are buffered until they can be written
 * through the wrapped output stream.
 */

public class BufferedByteOutputStream implements OutputStream {
	Chunk c_head;
	Chunk c_tail;
	OutputStream os;
	ProducerListener l = new ProducerListener();
	Listener l2;
	int buffered = 0;
	int capacity;

	/*
	 * The given capacity is the size of each chunk, that is, the length of the byte
	 * array used by each chunk to buffer written bytes until they can be written to
	 * the given output stream.
	 */
	public BufferedByteOutputStream(int capacity, OutputStream os) {
		this.capacity = capacity;
		c_head = new Chunk(capacity);
		c_tail = c_head;
		this.os = os;
	}

	@Override
	public void set(Listener l) {
		this.l2 = l;
	}

	@Override
	public void close() {
		// do nothing
	}

	@Override
	public boolean closed() {
		return false;
	}

	@Override
	public boolean available() {
		return true; // an output stream that always accepts to write all the given bytes, buffering
						// them if necessary.
	}

	@Override
	public void write(byte bits) {
		if (c_tail.writtenBytes + 1 >= capacity) { // rajoute de la place si plein
			Chunk c_temp = new Chunk(capacity);
			c_tail.next = c_temp;
			c_tail = c_temp;
		}
		c_tail.write(bits); // met sur file d'attente les bits. place disponible pour sûr
		buffered++;
		push();
		
		
	}
	
	public void push() {
		while (os.available() && buffered > 0) { // vide la file d'attente si possible
			if(c_head.readBytes >= c_head.writtenBytes && c_head.next != null) {
				c_head = c_head.next;
			}
			if (c_head.readBytes < c_head.writtenBytes) {
				os.write(c_head.value[c_head.readBytes]);
				c_head.readBytes++;
				buffered--;
		}
		}
		if(buffered > 0) {
			os.set(l);
		}
		
	}

	@Override
	public int write(byte[] bytes, int offset, int length) {
		for (int i = offset; i < length; i++) {
			write(bytes[i]);
		}
		return length - offset; // ne refuse jamais d'ecrire
	}
	
public class ProducerListener implements Listener{
		
		@Override
		public void available(Stream s) {
			push();
		}

		@Override
		public void closed(Stream s) {
			s.closed();
		}
		
	}

}
