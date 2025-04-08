package oop.board;

public class Board {
	char[][] board;
	char p1;
	char p2;
	Listener l;
	boolean p = false;
	public Board(char c1, char c2) {
		p1 = c1;
		p2 = c2;
		board = new char[3][3];
		
	}
	
	public char get(int row, int column) {
		if(board[row][column] == '\0') {
			return ' ';
		}
		return board[row][column];
	}
	
	public void set(int row, int column, char player) {
		if(!p) {
			if(l != null) {
				l.players(p1, p2);
				p = true;
			}
		}
		board[row][column] = player;
		if(l != null) {
			l.played(row, column, player);
		}
		
	}
	public char winner() {
		char c = winner2();
		if(c != ' ') {
			if(l != null) {
				l.winner(c);
			}
			return c;
		}
		return c;
	}
	public char winner2() {
		for(int i = 0; i < board.length ; i++) {
			if(board[i][0] == board[i][1] && board[i][0] == board[i][2]) {
				if(board[i][0] != '\0') {
					l.winner(p1);
					return board[i][0];
				}
			}
			if(board[0][i] == board[1][i] && board[0][i] == board[2][i]) {
				if(board[0][i] != '\0') {
					l.winner(p1);
					return board[0][i];
				}
			}
		}
		if(board[0][0] == board[1][1] && board[0][0] == board[2][2]) {
			if(board[0][0] != '\0') {
				l.winner(p1);
				return board[0][0];
			}
			
		}
		if(board[2][0] == board[1][1] && board[2][0] == board[0][2]) {
			if(board[2][0] != '\0') {
				l.winner(p1);
				return board[2][0];
			}
		}
		return ' ';
	}
	
	public void set(Listener l) {
		this.l = l;
		if(!p) {
			l.players(p1, p2);
			p = true;
		}
	}
	
	
	
	public interface Listener{
		
		public void players(char c1, char c2);
		public void played(int row, int column, char p);
		public void winner(char p);
		
	}
}
