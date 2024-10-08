package hello.greetings;

import java.io.PrintStream;
import java.io.InputStream;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class HalGreetings {
	public static void main(String[] args) {
		String[] fullname;
		System.out.println("Hello, I am Hal, and you are?");
		fullname = readFullName(System.in);
		echoGreetings(System.out, fullname);
	}

	private static String[] readFullName(InputStream in) {
		String[] names = new String[0];
		try {
			BufferedReader reader = new BufferedReader(new InputStreamReader(in));
			String fullName = reader.readLine();
			names = fullName.split("\\s+");
		} catch (IOException e) {
			System.out.println("Erreur");
		}

		return names;
	}

	private static void echoGreetings(PrintStream ps, String[] names) {
		ps.printf("Greetings");
		for (int i = 0; i < names.length; i++) {
			ps.printf(" %s", names[i]);
		}
		ps.printf(" !");
	}

}