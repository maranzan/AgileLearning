package oop.games.hm;

import java.io.IOException;


public class Main {
  public static void main(String[] args){
	  try {
    Game game;
    game = new Game(args,System.out);
    game.play();
	  } catch (IOException e) {
		  System.out.print("erreur "+e.getMessage());
	  }
  }
}