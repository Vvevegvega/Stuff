package src;

import java.util.Random;

import src.cell.*;
import src.cell.Number;

public class Board {

	private Cell[][] board;
	private boolean hasLost;
	private int flags;
	private int flagsPlaced;
	private int bombs;

	public Board(int gameMode) {
		this.hasLost = false;
		this.flagsPlaced = 0;

		switch(gameMode) {
		case 1:{
			board = new Cell[8][10];
			bombs = flags = 10;
			break;
		}
		case 2:{
			board = new Cell[14][18];
			bombs = flags = 40;
			break;
		}
		case 3:{
			board = new Cell[20][24];
			bombs = flags = 99;
			break;
		}
		default:{
			board = new Cell[14][18];
			bombs = flags = 40;
			break;
		}
		}
		
		fillBombs();
		fillNonBombs();
	}

	private void fillBombs() {
		int bombsPlaced = 0;
		int i, j;
		Cell cell; 
		Random random = new Random();
		
		do {
			do {
				i = random.nextInt(board.length);
				j = random.nextInt(board[0].length);
				cell = board[i][j];
			}while(cell != null);
			board[i][j] = new Bomb(this);
			bombsPlaced++;
		}while((bombs-bombsPlaced) != 0);

	}
	
	private void fillNonBombs() {
		int bombCounter = 0;
		for (int i = 0; i < board.length; i++) {
			for (int j = 0; j < board[0].length; j++) {
				bombCounter = 0;
				
				if(board[i][j] instanceof Bomb == false) {
					//Miniloop to find surrounding bombs
					for (int x = i-1; (x <= i+1); x++) {
						for (int y = j-1;( y <= j+1);y++) {
							if((x >= 0) && ( x < board.length) 
									&& (y >= 0) && ( y < board[0].length)) {
								if(board[x][y] instanceof Bomb) {
									bombCounter++;
								}
							}
						}
					}
					
					if(bombCounter == 0) {
						board[i][j] = new Blank(this, i, j);
					}else {
						board[i][j] = new Number(bombCounter);
					}
				}
				
			}
		}
	}
	
	public boolean hasFinished() {
		if(hasLost) {
			return true;
		}
		
		for (int i = 0; i < board.length; i++) {
			for (int j = 0; j < board[0].length; j++) {
				if (board[i][j] instanceof Bomb 
						&& board[i][j].isMarked() == false) {
					return false;
				}
			}
		}
		return true;
	}

	public Cell getCell(int i, int j) {
		return board[i][j];
	}

	public void open(int row, int col) {
		Cell cell = board[row][col];
		if(cell.isMarked() == false) {
			cell.open();
		}
	}

	public void mark(int row, int col) {
		Cell cell = board[row][col];
		
		if(getFlagsLeft() > 0) {
			if(cell.isOpened() == false) {
				if(cell.isMarked()) {
					cell.mark();
					flagsPlaced--;
				}else {
					cell.mark();
					flagsPlaced++;
				}
			}
		}
	
	}

	public void start() {
		Cell cell;
		Random random = new Random();
		int i, j;
		do {
			i = random.nextInt(board.length);
			j = random.nextInt(board[0].length);
			cell = board[i][j];
		} while (cell instanceof Blank == false);
		cell.open();
	}
	
	public void explode() {
		this.hasLost = true;
	}

	public int getRowSize() {
		return board.length;
	}

	public int getColSize() {
		return board[0].length;
	}

	public boolean hasLost() {
		return hasLost;
	}

	public int getFlagsLeft() {
		return flags - flagsPlaced;
	}

	public void openAll() {
		for (int i = 0; i < board.length; i++) {
			for (int j = 0; j < board[0].length; j++) {
				board[i][j].open();
			}
		}
	}

}
