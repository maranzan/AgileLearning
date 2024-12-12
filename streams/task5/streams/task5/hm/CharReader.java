package streams.task5.hm;

import java.nio.charset.StandardCharsets;

import oop.streams.InputStream;

public class CharReader {
	InputStream C_is;

	public CharReader(InputStream is) {
		C_is = is;
	}

	/*
	 * Reads a line, that is, a sequence of characters terminated with a '\n', but
	 * the '\n' is not included in the returned string.
	 */
	public String readLine() {
		int i = 0;
		char c = 0;
		byte[] text = new byte[1];
		byte[] text2 = text;
		c = (char) C_is.read();
		while (c != '\n') {
			if(i>=text.length) {
				text2 = new byte[text.length+1];
				for(int j=0;j<text.length;j++) {
					text2[j] = text[j];
				}
				text = text2;
			}
			text[i] = (byte) c;
			c = (char) C_is.read();
			i++;
		}
		String str = new String(text, StandardCharsets.ISO_8859_1); // force la creation d'un string avec un octet par
																	//char

		return str;
	}

	/*
	 * Read a char that is not '\n'.
	 */
	public char readChar() {
		return (char) C_is.read();
	}
}