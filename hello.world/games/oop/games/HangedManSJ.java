package oop.games;

import java.io.InputStream;
import java.io.PrintStream;
import java.util.Random;
import java.util.Scanner;

public class HangedManSJ {
	static String[] words;
	static String currentWord;
	static char[] guessedWord;
	static int remainingTries;
	static Scanner scanner;
	static PrintStream printStream;
	static InputStream inputStream;
  
  /*
   * The entry point, reduced to a minimum
   * like it should be, most of the time.
   * The list of possible words to guess
   * is given as the arguments.
   */
  public static void main(String[] args) {
    init(args, System.in, System.out);
    play();
  }

  /*
   * The initialization of the global variables (static fields).
   */
  public static void init(String[] args, InputStream is, PrintStream ps){
	  	words = args;
	  	printStream = ps;
	  	inputStream = is;
	  	scanner = new Scanner(is);
  }
  
  /*
   * A function that plays one game and 
   * offers the players to keep playing or not. 
   * The function that chooses the word to guess
   * amongst the list of possible words, using 
   * a randomly generated number. Look at the
   * class Random in the package java.util.
   */
  public static void play(){
	  boolean play_again = true;
	  while(play_again) {
		  int n = new Random().nextInt(words.length);
		  initWord(n);
		  playGame();
		  printStream.printf("Voulez vous rejouer ? (n pour non)\n");
		  String input = scanner.nextLine();
	      if (input.equals("n")) {
	        play_again = false;
	        }
	  }
  }
  	

  /*
   * The function initialize the game for the 
   * chosen word, given by its index in the 
   * array of words.
   */
  public static void initWord(int n){
	  currentWord = words[n];
	  guessedWord = new char[currentWord.length()];
	  for(int i = 0; i < currentWord.length(); i++) {
		  guessedWord[i] = '_';
	  }
	  remainingTries = 10;
  }

  /*
   * A function to know if the current word
   * has been guessed yet or not. Returns
   * true if the current word has been guessed.
   */
  public static boolean guessed(){
	  for(int i = 0 ; i < currentWord.length() ; i++) {
		  if(guessedWord[i] == '-') {
			  return false;
		  }
	  }
	  return true;
  }

  /*
   * A function to play one game, after a word
   * has been chosen. This function will allow only
   * a limited number of tries. 
   */
  public static void playGame(){
	  while(remainingTries>0 && !guessed()) {
		  printStream.printf("Mot à deviner : ");
		  for(int i = 0; i < currentWord.length(); i++) {
			  printStream.printf("%c", guessedWord[i]);
		  }
		  printStream.printf("\nEssais restants : %d\n", remainingTries);
		  printStream.printf("Donnez une lettre :\n");
		  String input = scanner.nextLine();

	      if (input.length() != 1) {
	        printStream.printf("Veuillez entrer une seule lettre.");
	        continue;
	      }
	      char guessedChar = input.charAt(0);
	      boolean correctGuess = false;
	      
	      for(int i = 0; i < currentWord.length(); i++) {
	    	  if(currentWord.charAt(i) == guessedChar) {
	    		  guessedWord[i] = guessedChar;
	    		  correctGuess = true;
	    	  }
	      }
	      if(!correctGuess) {
	    	  printStream.printf("La lettre n'est pas dans le mot.\n");
	    	  remainingTries--;
	      }}
	      if (guessed()) {
	          printStream.printf("Félicitations, vous avez deviné le mot : %s\n" ,currentWord);
	          return;
	        }

	      if (remainingTries == 0) {
	        printStream.printf("Vous avez perdu ! Le mot était : %d", currentWord);
	      }
	  }}