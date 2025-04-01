package oop.utils;
import oop.streams.OutputStream;
import oop.streams.Stream;
import oop.streams.CharInputStream;
import oop.streams.CharOutputStream;
import oop.streams.InputStream;

public class Utf8InputStream extends Utf8Stream implements CharInputStream {
    InputStream is;
    Listener l;
    boolean isClose = false;
    boolean closed = false;
	
	public Utf8InputStream(InputStream is) {
		this.is = is;
    }

	@Override
	public byte read() {
		return is.read();
	}

	@Override
	public int read(byte[] bytes, int offset, int length) {
		int compt = 0;
		for(int i = offset ; i<length ; i++) {
			bytes[i] = read();
			compt++;
		}
		return compt;
	}

	@Override
	public void set(Listener l) {
		this.l = l;
		
	}

	@Override
	public void close() {
		closed = true;
		
	}

	@Override
	public boolean closed() {
		return closed();
	}

	@Override
	public boolean available() {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public char readChar() {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int readLength() {
		// TODO Auto-generated method stub
		return 0;
	}
	
	public class Utf8InputStreamListener implements Listener{

		@Override
		public void available(Stream s) {
			readChar();
			
		}

		@Override
		public void closed(Stream s) {
			isClose = true;
			
		}
		
	}
  }
