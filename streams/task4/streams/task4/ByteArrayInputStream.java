package streams.task4;

import oop.streams.InputStream;

public class ByteArrayInputStream implements InputStream  {
	byte[] buff;
	int off;
	int taille;
	int position;
	
	
    public ByteArrayInputStream(byte buffer[], int offset, int length) {
    	this.buff = buffer;
    	off = offset;
    	taille = length;
    	position = off;
    }
    
    public ByteArrayInputStream(byte buffer[]) {
    	this.buff = buffer;
    	off = 0;
    	position = off;
    	taille = buff.length;
    }
    public ByteArrayInputStream(ByteArrayOutputStream s) {
    	buff = s.getBytes();
    	off = 0;
    	taille = s.getSize();
    	position = off;
    }
    

    public int available() {
    	  if(position<=taille) { 
    		  return taille - position;
    	  }
    	  else {
    		  return -1;
    	  }
      }
    
    	public byte read() {
		    if (available() > 0) {
		    	byte n_byte = buff[position++];
		        return n_byte;
		    } else {
		        throw new IllegalStateException("Aucun octet disponible à lire.");
	    }
	}
}
