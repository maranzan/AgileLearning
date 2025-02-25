package oop.utils;

public class Chunk {
	Chunk next;
	byte[] value;
	int writtenBytes = 0; //nombre de bits ecrit dans value
	int readBytes = 0;		//nombre de bits lu dans value
	
	public Chunk(int capacity) {
		value = new byte[capacity];
	}
	
	public void write(byte bits) {
		value[writtenBytes] = bits;
		writtenBytes++;
	}
}
