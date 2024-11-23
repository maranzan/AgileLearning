package streams.task3;

import streams.task2.step2.OutputStream;

/**
 * This is an data output stream that wraps an output stream of bytes,
 * allowing to write different Java types such as integers, floats,
 * and strings. The companion class is the class DataInputStream.
 * 
 * @author Pr. Olivier Gruber.
 */

public class DataOutputStream {
  OutputStream os;
  
  public DataOutputStream(OutputStream os) {
    this.os = os;
  }

  /**
   * Writes the given double value.
   * Encoded over 8-bytes, with big-endian encoding.
   */
  public void writeDouble(double value) {
    // TODO
	long l = Double.doubleToLongBits(value);
	writeLong(l);
  }

  /**
   * Writes the given float value.
   * Encoded over 4-bytes, with big-endian encoding.
   */
  public void writeFloat(float value) {
    // TODO
	  int i = Float.floatToIntBits(value);
	  writeInt(i);
  }

  /**
   * Writes the given long value.
   * Encoded over 8-bytes, with big-endian encoding.
   */
  public void writeLong(long value) {
    // TODO
	  int i0 = (int) ((value >> 32) & 0xFF);
	  int i1 = (int) ((value >> 0) & 0xFF);
	  writeInt(i0);
	  writeInt(i1);
  }

  /**
   * Writes the given integer value
   * Encoded over 4-bytes, with big-endian encoding.
   */
  public void writeInt(int value) {
    // TODO
	  short s0 = (short) ((value & 0xFFFF0000) >> 16 );
	  short s1 = (short) ((value) & 0xFFFF);
	  writeShort(s0);
	  writeShort(s1);
  }
  
  /**
   * Writes the given short value
   * Encoded over 2-bytes, with big-endian encoding.
   */
  public void writeShort(short value) {
    // TODO
	  byte b0 = (byte) ((value >> 8) & 0xFF);
	  byte b1 = (byte) ((value >> 0) & 0xFF);
	  writeByte(b0);
	  writeByte(b1);
  }

  /**
   * Writes the given byte value
   */
  public void writeByte(byte value) {
    // TODO
    os.write(value);
  }

  /**
   * Writes the given boolean value
   * Encoded over 1-bytes.
   */
  public void writeBoolean(boolean value) {
    // TODO
	byte b;
    if (value) {
    	b=0x01;
    }
    else {
    	b=0x00;
    }
    os.write(b);
  }

  /**
   * Writes the given character as UTF-8 encoded character. 
   */
  public void writeChar(char c) {
    // TODO
	byte b = (byte)c;
	os.write(b);
  }

  /**
   * Writes the given string as a sequence of 
   * UTF-8 encoded characters. 
   */
  public void writeUTF(String s) {
    // TODO
    for(int i = 0; i<s.length();i++ ) {
    	writeChar(s.charAt(i));
    }
   writeChar('\0');
  }

}
