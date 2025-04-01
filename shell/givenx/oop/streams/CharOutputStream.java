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
 * with the possibility of embedding byte sequences
 * after an escape character. By default, a character
 * stream is in character mode, writing characters.
 * 
 * In character mode, this stream is available if 
 * it is possible to write at least one character,
 * Note that in character mode, it is illegal to write
 * individual bytes, resulting in an illegal-state exception 
 * being thrown.
 * 
 * This stream goes in byte mode once a escape character has
 * been written. In byte mode, this stream
 * is available if it has room to write at least one byte.
 * Once all the bytes in the escaped sequence 
 * have been written, invoking writeChar will switch the
 * mode back to character stream. The maximum length
 * for a byte sequence is 255.
 */

public interface CharOutputStream extends OutputStream {
  
  public static final char ESC = CharInputStream.ESC;

  /*
   * Writes the next character in this stream.
   * This method must only be invoked if this
   * stream is available, that is, if the method
   * available() returns true. 
   * Otherwise, invoking this method throws
   * an illegal-state exception.
   */
  void writeChar(char c);
}
