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
 * A print stream provides the ability to print 
 * primitive values, strings, and escaped byte sequences,
 * through a character stream. 
 */

public interface PrintStream {
  
  public interface Listener {
    void closed(PrintStream ps);
  }
  
  public void set(Listener l);
  
  /*
   * Closes this print stream, indicating that
   * it will no longer be used.
   */
  public void close();
  
  /*
   * Insert an escaped sequence of bytes in
   * the character output stream.
   * The escape character is CharInputStream.ESC.
   * The maximum length of the escaped sequence
   * is ESC_MAX_LENGTH (255).
   */
  public static final int ESC_MAX_LENGTH=255;
  public abstract void escape(byte bytes[]);
  public abstract void escape(byte bytes[], int offset, int length);

  /*
   * Prints either "true" or "false"
   */
  public abstract void print(boolean b);
  
  /*
   * Prints the string representation of the given argument.
   */
  public abstract void print(byte b);
  public abstract void print(short s);
  public abstract void print(int i);
  public abstract void print(long l);
  public abstract void print(float f);
  public abstract void print(double d);
  
  /*
   * Prints the given character 
   */
  public abstract void print(char c);
  
  /*
   * Prints the given string or "null" 
   * if the given reference is null.
   */
  public abstract void print(String s);
  
  /*
   * Prints the given string followed by '\n',
   * or "null\n" if the given reference is null.
   */
  public abstract void println(String s);
  
  /*
   * Prints the character '\n'
   */
  public abstract void println();
  
  
  /*
   * Prints either "true" or "false"
   * followed by the character '\n'
   */
  public abstract void println(boolean b);

  /*
   * Prints the string representation of the given argument.
   * followed by the character '\n'
   */
  public abstract void println(byte b);
  public abstract void println(short s);
  public abstract void println(int i);
  public abstract void println(long l);
  public abstract void println(float f);
  public abstract void println(double d);
  public abstract void println(char c);

}
