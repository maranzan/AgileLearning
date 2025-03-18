package oop.utils;

import oop.streams.InputStream;
import oop.streams.Stream;
import oop.streams.Stream.Listener;

public class Consumer {
	
	static int numBytes;
	int delay;
	ConsumerListener l = new ConsumerListener();
	public byte[] consumedData;
	int index = 0;
	boolean l_set = false;
	InputStream is;
	
	public Consumer(InputStream is, int n, int delay) {
		this.delay = delay;
		is.set(l);
		this.is = is;
		numBytes = n;
		consumedData = new byte[numBytes];
	for(int i = 0; i<numBytes; i++) {
		consumedData[i] = (byte)i;
	}
	}
	
	public void read() {
		try {
            Thread.sleep(delay);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("Producer was interrupted");
        }
		while(is.available() && !finished()) {
			consumedData[index] = is.read();
			System.out.println("Byte consumed : "+index);
			index++;	
		}
		if(!l_set) {
			is.set(l);
			l_set = true;
		}
		
	}
	
	public boolean finished() {
		return index == numBytes;
	}
		
	public class ConsumerListener implements Listener{
		
		@Override
		public void available(Stream s) {
			read();
		}

		@Override
		public void closed(Stream s) {
			s.closed();
		}
		
	}
}


