package oop.utils;


public class Producer2 {
	
	static int numBytes;
	public byte[] producedData;
	int index = 0;
	BufferedByteOutputStream bos;
	
	public Producer2(BufferedByteOutputStream bos, int n) {
		this.bos = bos;
		numBytes = n;
		producedData = new byte[numBytes];
	for(int i = 0; i<numBytes; i++) {
		producedData[i] = (byte)i;
	}
	}
	
	public void write() {
		while(bos.available() && !finished()) {
			bos.write(producedData[index]);
			if(index == 98) {
				int i = 0;
				i++;
			}
			System.out.println("Byte produced : "+index);
			index++;	
		}
		
	}
	
	public boolean finished() {
		return index == numBytes;
	}
}


