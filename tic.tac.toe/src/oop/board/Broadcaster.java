package oop.board;

import java.util.LinkedList;

import oop.board.Board.Listener;

public class Broadcaster{
	LinkedList<Board.Listener> list;
	int filled = 0;
	int capacity; 
	Board board;
	
	public Broadcaster(int capacity) {
		this.capacity = capacity;
		list = new LinkedList<Listener>();
	}
	public void setup(Board board) {
		this.board = board;
		board.set(new Board.Listener() {
			
			@Override
			public void winner(char p) {
				// TODO Auto-generated method stub
				
			}
			
			@Override
			public void players(char c1, char c2) {
				// TODO Auto-generated method stub
				
			}
			
			@Override
			public void played(int row, int column, char p) {
				// TODO Auto-generated method stub
				
			}
		});
	}
	public Board board() {
		return board;
	}
	public void add(Board.Listener l) {
		if(filled < capacity) {
			list.add(l);
			filled++;
		}
	}
	public void del(Board.Listener l) {
		list.remove(l);
		filled--;
	}	
}
