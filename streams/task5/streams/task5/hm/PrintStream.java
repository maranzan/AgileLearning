package streams.task5.hm;

import oop.streams.OutputStream;

public class PrintStream {

	OutputStream P_ps;
	public PrintStream(OutputStream ps) {
		P_ps = ps;
	}
	
	public void print(String str) {
		char[] c = str.toCharArray();
		for(int i=0;i<str.length();i++) {
			P_ps.write((byte)c[i]);
		}
	}
	
}
