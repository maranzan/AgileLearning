package streams.task4;

import oop.streams.OutputStream;

public class DynamicByteArrayOutputStream extends ByteArrayOutputStream {
    private int delta;
    private int position;

    public DynamicByteArrayOutputStream(int capacity, int delta) {
        super(new byte[capacity]);
        this.delta = delta;
    }

    @Override
    public int available() {
    	if(longueur - this.position<0) {
    		return -1;
    	}
        return longueur - this.position;
    }

    @Override
    public void write(byte value) {
        buff[this.position++] = value;
        if (available() == 0) {
            byte[] newArray = new byte[buff.length + delta];
            System.arraycopy(buff, 0, newArray, 0, buff.length);
            buff = newArray;
            longueur = buff.length;
        }
    }
    
    @Override
    public int getSize() {
    	return this.position;
    }
}
