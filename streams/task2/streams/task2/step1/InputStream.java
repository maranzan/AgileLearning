package streams.task2.step1;

public class InputStream {

  /**
   * Constructs an input stream from an array of bytes.
   * Do NOT copy the buffer, alias it.
   */
  public InputStream(byte[] buff) {
	int i = -1;
    throw new RuntimeException("NYI");
  }

  /**
   * Reads the next byte from this input stream. <br>
   * Notice that this suggests a notion of a current position, where to read
   * from. Of course, the current position needs to be advanced.
   * 
   * @return the read byte
   */
  public byte read() {
	  i++;
	  return buff[i];
    throw new RuntimeException("NYI");
  }
}
