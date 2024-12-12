package streams.task5.hm;

import java.io.IOException;

public class HangedMan {

	static char[] currentWord;
	static char[] guessedWord;
	public int remainingTries;
	static boolean validLetter;

	/*
	 * Imposed field to hold the secret words.
	 */
	private char[] words2[];

	/*
	 * The two constructors.
	 */
	public HangedMan(char[] words[]) {
		words2 = words;
	}

	public HangedMan(String words[]) {
		words2 = new char[words.length][];

		for (int i = 0; i < words.length; i++) {
			words2[i] = words[i].toCharArray();
		}
	}

	/*
	 * Initializes a new game with nth word.
	 */
	public void newGame(int n) {

		currentWord = words2[n];
		guessedWord = new char[currentWord.length];
		for (int i = 0; i < currentWord.length; i++) {
			guessedWord[i] = '_';
		}
		remainingTries = 10;
	}
	
	
	public void newGame(int n,int ntries)  {

		currentWord = words2[n];
		guessedWord = new char[currentWord.length];
		for (int i = 0; i < currentWord.length; i++) {
			guessedWord[i] = '_';
		}
		remainingTries = ntries;
	}

	/*
	 * Once a game has been initialized, this method is used to propose a character
	 */
	public void play(char c) throws IOException {
		validLetter = false;
		for (int i = 0; i < currentWord.length; i++) {
			if (currentWord[i] == c && guessedWord[i] != c) {
				guessedWord[i] = c;
				validLetter = true;
			}
			
			}
		if (!validLetter) {
			remainingTries--;
		}
		

	}

	/*
	 * Returns a string that corresponds to the current guessed letters. For
	 * example: -a-a-a for the secret word "banana" and the letter 'a' that has been
	 * guessed correctly.
	 */
	public String guessed() {
		return new String(guessedWord);

	}
	
	public String current() {
		return new String(currentWord);

	}

	public int remainingTries() {
		return remainingTries;
	}

	/*
	 * Returns true if the player has won. false otherwise.
	 */
	public boolean won() {
		for(int i = 0 ; i < guessedWord.length ; i++) {
			  if(guessedWord[i] == '_') {
				  return false;
			  }
		  }
		  return true;
	}

	/*
	 * Returns true if the player has lost. false otherwise.
	 */
	public boolean lost() {
		return (remainingTries <= 0);
	}
}