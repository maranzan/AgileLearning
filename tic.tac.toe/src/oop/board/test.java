package oop.board;

public class test {
	public static void main(String[] args) {
	    Board board = new Board('o','x');
	    char[][] b = {{'o','o','x'},{'x','x','x'},{'o',' ',' '}};
	    for(int i = 0; i<3;i++) {
	    	for(int j = 0; j<3;j++) {
	    	board.set(i, j, b[i][j]);
	    	System.out.println(board.winner());
	    }
	  }
	System.out.println(board.winner());
	}
}
