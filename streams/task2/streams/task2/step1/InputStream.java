package streams.task2.step1;

public class InputStream {
	
	private int position;
	private byte[] buffer;
  /**
   * Constructs an input stream from an array of bytes.
   * Do NOT copy the buffer, alias it.
   */
  public InputStream(byte[] buff) {
    // TODO
	  position = 0;
	  this.buffer = buff;
  }

  /**
   * Reads the next byte from this input stream. <br>
   * Notice that this suggests a notion of a current position, where to read
   * from. Of course, the current position needs to be advanced.
   * 
   * @return the read byte
   */
  public byte read() {
    // TODO
	  byte oct = buffer[position];
	  position++;
	  return oct;
	  
  }
}
