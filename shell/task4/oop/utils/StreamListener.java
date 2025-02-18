package oop.utils;

import oop.streams.Stream;
import oop.streams.Stream.Listener;

public class StreamListener implements Listener{
	ByteStreamTest0 test;
	
	@Override
	public void available(Stream s) {
		test.write();
	}

	@Override
	public void closed(Stream s) {
		s.closed();
	}
	
	public void set(ByteStreamTest0 test) {
		this.test = test;
	}
	
}
