package src.cell;

import src.Board;

public class Blank extends Cell{
	private Board board;
	private int row;
	private int col;
	
	public Blank(Board board, int row, int col) {
		this.board = board;
		this.row = row;
		this.col = col;
	}
	
	@Override
	public String toString() {
		if(this.opened) {
			return " ";
		}
		if(this.marked) {
			return "⚑";
		}
		return "X";
	}

	@Override
	public void open() {
		this.opened = true;
		
		for (int x = row-1 ; (x <= row+1) ; x++) {
			for (int y = col-1 ; ( y <= col+1) ; y++) {
				
				if((x >= 0) && ( x < board.getRowSize()) 
						&& (y >= 0) && ( y < board.getColSize())) {
					
					if(board.getCell(x, y).isOpened() == false) {
						board.getCell(x, y).open();
					}
				}
			}
		}
		
	}
}
