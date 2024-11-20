package streams.task2.step2;

/*
 * This is an implementation of an output stream that
 * is based on the use of a byte array to hold the 
 * bytes that will be written via the method "write" on this stream. 
 * The method "write" must never fail, meaning the internal array
 * must be grown as necessary.
 * The close operation has not effect on this implementation,
 * it is a non-operation (no-op). 
 * 
 * @author Pr. Olivier Gruber.
 */

public class OutputStream {
	
	byte[] array;
	int del;
	int compteur = 0;
  
  /**
   * Constructs an output stream with an initial capacity
   * of the given number of bytes.
   * 
   * @param capacity is the initial length of the byte array
   * @param delta is the number of bytes to grow the array by.
   */
  public OutputStream(int capacity, int delta) {
    // TODO
	  array = new byte[capacity];
	  del = delta;
  }
  
  /**
   * Returns an array containing the bytes
   * written to this output stream.
   */
  public byte[] getBytes() { 
    // TODO
	  return array;
  }

  /**
   * @return the number of bytes written
   * to this output stream,
   */
  public int getSize() {
    // TODO
    return compteur;
  }

  /**
   * Writes the given byte into this stream.
   * This method must never fail, the array
   * must be grown if full, by adding 64 bytes
   * each time the array is grown.
   */
  public void write(byte value) {
    // TODO
	  if(compteur<array.length) {
		  array[compteur] = value;
		  compteur++;
	  }
	  else {
		  byte[] array2 = new byte[array.length + del];
		  for(int i = 0; i<array.length; i++) {
			  array2[i] = array[i];
		  }
		  this.array = array2;
		  array[compteur] = value;
		  compteur++;
	  }
  }
}
