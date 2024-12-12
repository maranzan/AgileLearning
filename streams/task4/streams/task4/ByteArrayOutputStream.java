package streams.task4;

import oop.streams.OutputStream;

public class ByteArrayOutputStream implements OutputStream {
	byte[] buff;
	int position;
	int longueur;
	
	public ByteArrayOutputStream(byte buffer[], int offset, int length){
		this.buff = buffer;
		position = offset;
		longueur = length;
		
	}
	
	public ByteArrayOutputStream(byte buffer[]) {
		position = 0;
		this.buff = buffer;
		longueur = buff.length;
	}
	
	
	/**
     * Returns an array containing the bytes
     * written to this output stream.
     */
    public byte[] getBytes() {
    	//position = 0;
    	return buff;
    }

    /**
     * Fills up the given array, starting at the given offset,
     * with the bytes contained in this stream.
     */
    public void getBytes(byte bytes[], int offset) {
    	for(int i = offset; i<buff.length; i++) {
    		bytes[i] = buff[position++];
    	}
    }

    /**
     * @return the current size of this output stream,
     * that is, the number of bytes that have been written.
     */
    public int getSize() {
    	return position;
    }
    
    public void write(byte value) {
        // TODO
    	while(available() == 0) {
    	}
    	  if(available()>0) {
    		  buff[position++] = value;
    	}
    	  else {
    		  throw new IllegalStateException("End of stream");
    	  }
      }
    
    public int available() {
        // TODO
    	  if(position<buff.length) { 
    		  return buff.length - position;
    	  }
    	  else {
    		  return -1;
    	  }
      }
}
