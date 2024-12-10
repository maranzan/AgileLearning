package streams.task5.hm;

import java.io.IOException;
import java.util.Random;

import oop.streams.InputStream;
import oop.streams.OutputStream;

public class Game {

	 private PrintStream ps;
	 private Keyboard kbd;
	 private HangedMan hm;
	 private Random rand;

	public Game(String[] args,InputStream is, OutputStream out) throws IOException  {
		ps = new PrintStream(out);
        kbd = new Keyboard(System.in, System.out);
        hm = new HangedMan(args);
        rand = new Random();
		int n = rand.nextInt() % args.length;
		if(n<0) {n=-n;}
		hm.newGame(n);
	}
	
	public void play() throws IOException {
		while(!hm.won() && !hm.lost()) {
			ps.print("\nDevinez le mot ");
			String temp = hm.guessed();
			for(int i = 0; i < temp.length(); i++) {
				  ps.print("\n"+temp.charAt(i));
			  }
			ps.print("\nIl vous reste : " + hm.remainingTries() + " essais");
			char c = kbd.read("\nEntrez une lettre :");
			hm.play(c);
		}
		if(hm.won()) {
			ps.print("\nBravo, vous avez trouvé le mot : "+hm.guessed());
		}
		if(hm.lost()) {
			ps.print("\nVous avez perdu, le mot était : "+hm.current());
		}
	}
	}