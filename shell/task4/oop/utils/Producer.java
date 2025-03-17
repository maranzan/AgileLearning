package oop.utils;

import oop.streams.OutputStream;
import oop.streams.Stream;
import oop.streams.Stream.Listener;

public class Producer {
	
	static int numBytes;
	ProducerListener l = new ProducerListener();
	public byte[] producedData;
	int index = 0;
	boolean l_set = false;
	OutputStream os;
	
	public Producer(OutputStream os, int n) {
		this.os = os;
		numBytes = n;
		producedData = new byte[numBytes];
	for(int i = 0; i<numBytes; i++) {
		producedData[i] = (byte)i;
	}
	}
	
	public void write() {
		while(os.available() && !finished()) {
			os.write(producedData[index]);
			System.out.println("Byte produced : "+index);
			index++;	
		}
		if(!l_set) {
			os.set(l);
			l_set = true;
		}
		
		
	}
	
	public boolean finished() {
		return index == numBytes;
	}
	
	public class ProducerListener implements Listener{
		
		@Override
		public void available(Stream s) {
			write();
		}

		@Override
		public void closed(Stream s) {
			s.closed();
		}
		
	}
}


