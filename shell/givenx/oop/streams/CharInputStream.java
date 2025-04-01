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
package oop.streams;

/*
 * This class represents streams of characters, 
 * with the possibility of embedded byte sequences
 * after an escape character. By default, a character
 * stream is in character mode, reading characters.
 * 
 * In character mode, this stream
 * is available if at least one character is available
 * to read. Of course, one character may be encoded
 * over more than one byte. Note that in character mode,
 * it is illegal to read individual bytes, resulting
 * in an illegal-state exception being thrown.
 * 
 * This stream goes in byte mode once a escape character has
 * been read. In byte mode, this stream
 * is available if at least one byte is available
 * to read. The escaped byte sequence is at most 255 byte long.
 * Once all the bytes in the escaped sequence 
 * have been read, the stream switches back to character mode
 * automatically.
 */

public interface CharInputStream extends InputStream {
  
  public static final char ESC = 0x1B;

  /*
   * Reads the next available character.
   * This method must only be invoked if this
   * stream is available, that is, if the method
   * available() returns true. 
   * Otherwise, invoking this method throws
   * an illegal-state exception.
   */
  char readChar();
  
  /*
   * This method may only be called if the last
   * invocation of "readChar" returns the escape 
   * character (ESC). In that case, this method
   * returns the length of the byte sequence.
   * Otherwise, invoking this method throws
   * an illegal-state exception.
   */
  int readLength();

}
