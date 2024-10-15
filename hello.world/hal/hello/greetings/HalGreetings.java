package hello.greetings;

import java.io.PrintStream;
import java.io.InputStream;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class HalGreetings {
	
    public static void main(String[] args) {
        String[] fullname;
        if (args == null || args.length==0) {
            System.out.println("Hello, I am Hal, and you are?");
            fullname = readFullName(System.in, args);
        } else {
            System.out.println("Hello, I am Hal.");
            fullname = args;
        }
        echoGreetings(System.out, fullname);
    }
    
    static public void greetings(PrintStream ps, String[] args) {
		echoGreetings(ps,args);
	}
    
    private static void echoGreetings(PrintStream ps, String[] names) {
        ps.print("Greetings ");
        for(int i=0; i<names.length; i++) {
        	if(i<names.length-1) {
        		ps.print(names[i]+" ");
        	} else {
        		ps.print(names[i]+"!");
        	}
        }
    }

    private static String[] readFullName(InputStream in, String[] args) {
        String[] names = null;
        BufferedReader reader = new BufferedReader(new InputStreamReader(in));
        try {
            String fullName = reader.readLine();
            String[] splitNames = fullName.split(" ");
            names = new String[splitNames.length];
            for(int i=0; i<splitNames.length; i++) {
                names[i] = splitNames[i];
            }
        } catch (IOException e) {
            System.out.println("Nom Prenom");
        }
        return names;
    }
}