package streams.task4;

import oop.streams.OutputStream;

public class DynamicByteArrayOutputStream extends ByteArrayOutputStream {
    private int delta;

    public DynamicByteArrayOutputStream(int capacity, int delta) {
        super(new byte[capacity]);
        this.delta = delta;
    }

    @Override
    public int available() {
    	if(longueur - position<0) {
    		return -1;
    	}
        return longueur - position;
    }

    @Override
    public void write(byte value) {
        buff[position++] = value;
        if (available() == 0) {
            byte[] newArray = new byte[buff.length + delta];
            System.arraycopy(buff, 0, newArray, 0, buff.length);
            buff = newArray;
            longueur = buff.length;
        }
    }
}
