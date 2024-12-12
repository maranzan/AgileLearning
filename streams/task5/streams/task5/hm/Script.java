package streams.task5.hm;

import java.io.IOException;

import oop.streams.InputStream;
import oop.streams.OutputStream;

public class Script {
	HangedMan hm;
	WordReader wr;
	PrintStream ps;
	Game g;
	String[] mots;
	String test = "OK: PASSED";

	/*
	 * words: the array of secret words. is: the input stream that provides the
	 * player's moves. os: the output stream to print to.
	 */
	public Script(String words[], InputStream is, OutputStream os) {
		wr = new WordReader(is);
		hm = new HangedMan(words);
		ps = new PrintStream(os);
		try {
			g = new Game(words, is, os);
		} catch (IOException e) {
			throw new IllegalStateException();
		}
		mots = wr.parseScript();
	}

	/*
	 * Plays the script.
	 */
	public void play() throws IOException {
		for (int i = 0; i < mots.length; i++) {
			int nb_tries = (int) mots[i].toCharArray()[mots[i].length() - 1] - 48; // recupere le dernier caractere de
																					// chaque mot et le transforme en
																					// int
			int i_word = (int) mots[i].toCharArray()[mots[i].length() - 3] - 48; // recupere l'avant avant dernier
																					// caractere de chaque mot et le
																					// transforme en int
			hm.newGame(i_word, nb_tries);
			
			while (!mots[i].equals("win".toString()) && !mots[i].equals("loss".toString())) {
				if (i != 0) {
					char c = mots[i].toCharArray()[mots[i].length() - 1]; // recupere le dernier char de la ligne
					ps.print("guess :"+c+"\n");
					System.out.print("guess :"+c+"\n");
					hm.play(c);
					nb_tries = hm.remainingTries;	
				}
				else {
					ps.print("play: word="+mots[i]+" ntries="+nb_tries+"\n");
					System.out.print("play: word="+mots[i]+" ntries="+nb_tries+"\n");
				}
				i++;
			}
			ps.print(mots[i]+"\n");
			System.out.print(mots[i]+"\n");
			if (mots[i] == "win" && !hm.won() || mots[i] == "loss" && hm.won()) {
				test = "KO: FAILED";
			}

		}
		ps.print(test+"\n");
		System.out.print(test+"\n");

	}

	/*
	 * Give access to the instance of our game.
	 */
	public HangedMan game() {
		return hm;
	}
}