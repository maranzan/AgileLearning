package streams.task3;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

import streams.task2.step2.InputStream;

/**
 * This is an data input stream that wraps an input stream of bytes, allowing to
 * read different Java types such as integers, floats, and strings. The
 * companion class is the class DataOutputStream.
 * 
 * @author Pr. Olivier Gruber.
 */

public class DataInputStream {
	InputStream is;

	DataInputStream(InputStream is) {
		this.is = is;
	}

	/**
   * @return true if the end of the stream has been reached,
   *         false otherwise.
   */
  public boolean endOfStream() {
    // TODO
    if(is.available() <= 0) {
    	return true;
    }
    else {
    	return false;
    }
  }

	/**
	 * @return a double value that was encoded over 8-bytes, with big-endian
	 *         encoding.
	 */
	public double readDouble() {
		// TODO
		long l = readLong();
		double d = Double.longBitsToDouble(l);
		return d;
	}

	/**
	 * @return a float value that was encoded over 4-bytes, with big-endian
	 *         encoding.
	 */
	public float readFloat() {
		// TODO
		int i = readInt();
		float f = Float.intBitsToFloat(i);
		return f;
	}

	/**
	 * @return a long value that was encoded over 8-bytes, with big-endian encoding.
	 */
	public long readLong() {
		// TODO
		int i0 = readInt();
		int i1 = readInt();
		long l0 = ((i0 << 32) & 0xFF00);
	    long l1 = i1 & 0xFF;
	    long l = l0 | l1;
	    return l;
	}

	/**
	 * @returns a signed integer value that was encoded over 4-bytes, with
	 *          big-endian encoding.
	 */
	public int readInt() {
	    short s0 = readShort();
	    short s1 = readShort();

	    int i1 = s1 & 0xFFFF;
	    int i0 = (s0 << 16) & 0xFFFF0000;
	    return i0 | i1;
	}

	/**
	 * @returns a signed short value that was encoded over 2-bytes, with big-endian
	 *          encoding.
	 */
	public short readShort() {
		// TODO
		byte b0 = readByte();
		byte b1 = readByte();
		int i0 = ((b0 << 8) & 0xFF00);
	    int i1 = b1 & 0xFF;
	    int i = i0 | i1;
	    short s1 = (short) i;
	    return s1;
	}

	/**
	 * @returns a signed byte value
	 */
	public byte readByte() {
		// TODO
		byte b = is.read();
		return b;
	}

	/**
	 * @returns a boolean value. Encoded over 1-bytes.
	 */
	public boolean readBoolean() {
		// TODO
		byte b = is.read();
		if(b==0x00) {
			return false;
		}
		else {
			return true;
		}
	}

	/**
	 * Reads a UTF-8 encoded character
	 * 
	 * @return the read character
	 * @throws IllegalStateException if the next bytes cannot be decoded as a
	 *                               utf8-encoded character.
	 */
	public char readChar() {
		// TODO
		byte b = is.read();
		char c = (char)b;
		/*if((c & 0x80) == 0) {
			throw new IllegalStateException("Impossible de décoder les caractères UTF-8");
		}*/
		return c;
	}

	/**
	 * Reads a string of UTF-8 encoded characters.
	 * 
	 * @return the read string.
	 * @throws IllegalStateException if the next bytes cannot be decoded as a
	 *                               utf8-encoded character.
	 */
	public String readUTF() throws IllegalStateException{
		// TODO
		int i=0;
		byte[] s;
		byte[] s2;
		s = new byte[0];
		byte c = readByte();
		while(c!='\0') {
			if(s.length<=i) {
				s2 = new byte[i+1];
				for(int j=0;j<s.length;j++) {
					s2[j] = s[j];
				}
				s = s2;
			}
			s[i] = c;
	    	c = readByte();
	    	i++;
	    }
		String str = new String(s, StandardCharsets.ISO_8859_1);

		return str;
	}

}
