package oop.games.hm;

import java.io.IOException;
import java.io.PrintStream;
import java.util.Random;

public class Game {

	 private PrintStream ps;
	 private Keyboard kbd;
	 private HangedMan hm;
	 private Random rand;

	public Game(String[] args, PrintStream ps) throws IOException  {
		
		this.ps = ps;
        this.kbd = new Keyboard(System.in, System.out);
        this.hm = new HangedMan(args);
        this.rand = new Random();
		
		int n = rand.nextInt() % args.length;
		if(n<0) {n=-n;}
		hm.newGame(n);
	}
	
	public void play() throws IOException {
		while(!hm.won() && !hm.lost()) {
			ps.print("\nDevinez le mot ");
			String temp = hm.guessed();
			for(int i = 0; i < temp.length(); i++) {
				  ps.printf("%c ", temp.charAt(i));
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