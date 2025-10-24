package src.cell;

import src.Board;

public class Bomb extends Cell{
	private Board board;
	
	public Bomb(Board board) {
		this.board = board;
	}
	
	@Override
	public String toString() {
		if(this.opened) {
			return "@" ;
		}
		if(this.marked) {
			return "⚑";
		}
		return "X";
	}

	@Override
	public void open() {
		this.opened = true;
		board.explode();
	}
}
