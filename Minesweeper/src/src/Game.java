package src;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Game {
	private Board board;
	private boolean exit;
	private int gameMode;
	private Scanner scan = new Scanner(System.in);
	private long startTime = System.currentTimeMillis();
	
	public Game() {
		this.exit = false;
		this.gameMode = 1;
	}

	public static void main(String args[]) {
		try {
			Game game = new Game();
			do {
				game.play();	
			}while(game.wantToExit() == false);
		}catch(Exception e) {
			System.out.println("An aplication error has occoured, the application will shut down.");
			System.out.println(e.getMessage());
		}
	}

	private void play() {
		this.board = new Board(gameMode);
		board.start();
		startTime = System.currentTimeMillis();
		do {
			try {
				showBoard();
				selectOption();
			}catch(RuntimeException e) {
				System.out.println(e.getMessage());
			}
		}while(board.hasFinished() == false 
				&& wantToExit() == false);
		
		if(board.hasFinished()) {
			showResult();
			askToPlayAgain();
		}
	}

	private void askToPlayAgain() {
		System.out.println("Do you want to play again?");
		System.out.println(" 1 - Play again");
		System.out.println(" 2 - Exit game");
		try {
			int ans = optionFromUser();
			
			switch(ans) {
			case 1:{
				break;
			}
			case 2:{
				exitGame();
				break;
			}
			default:
				throw new IllegalArgumentException("The option selected does not exist");
			}
		}
		catch(RuntimeException e) {
			System.out.println(e.getMessage());
			askToPlayAgain();
		}
	}

	private void showResult() {
		if(board.hasLost()) {
			board.openAll();
			showBoard();
			System.out.println("You lost, better luck next time!");
		}else {
			board.openAll();
			showBoard();
			System.out.println("You win, congrats!");
		}
	}

	private boolean wantToExit() {
		return exit;
	}
	
	private int optionFromUser() {
		try {
			return scan.nextInt();
		}catch (InputMismatchException e) {
			this.scan = new Scanner(System.in);
			throw new RuntimeException("The option selected must be a number shown on the screen");
		}
	}
	
	private void selectOption() {
		System.out.println("Please select an option:");
		System.out.println(" 1 - Open cell");
		System.out.println(" 2 - Mark cell");
		System.out.println("   -");
		System.out.println(" 8 - Change gamemode");
		System.out.println(" 9 - Restart");
		System.out.println(" 0 - Exit game");
		
		int ans = optionFromUser();
		
		switch(ans) {
		case 1:{
			useCell(1);
			break;
		}
		case 2:{
			useCell(2);
			break;
		}
		case 8:{
			changeGamemode();
			break;
		}
		case 9:{
			restartGame();
			break;
		}
		case 0:{
			exitGame();
			break;
		}
		default:
			throw new IllegalArgumentException("The option selected does not exist");
		}
	}

	private void useCell(int option) {
		int row, col;
		
		try {
			System.out.println("Select a row: 0-"+(board.getRowSize()-1));
			row = scan.nextInt();
			System.out.println("Select a col: 0-"+(board.getColSize()-1));
			col = scan.nextInt();
		}catch (InputMismatchException e) {
			this.scan = new Scanner(System.in);
			throw new RuntimeException("The row and column must be numbers");
		}
		
		try {
			if(option == 1) {
				board.open(row, col);
			}else {
				board.mark(row,col);
			}
		}catch(IndexOutOfBoundsException e){
			throw new RuntimeException("The selected cell is out of the board");
		}
	}

	private void changeGamemode() {
		System.out.println("Please select difficulty setting:");
		System.out.println(" 1 - Easy");
		System.out.println(" 2 - Medium");
		System.out.println(" 3 - Hard");
		
		int ans = optionFromUser();
		
		if(ans >=1 && ans <=3) {
			gameMode = ans;
		}else {
			throw new IllegalArgumentException("The difficulty selected does not exist");
		}
		
		restartGame();
	}

	private void restartGame() {
		this.board = new Board(gameMode);
		board.start(); 
		this.startTime = System.currentTimeMillis();
	}

	private void exitGame() {
		this.exit = true;
		System.out.println("Thanks for playing, see you soon!");
	}

	private void showBoard() {
		printHeadingNumbers();
		printHorizontalLine();
		
		for(int i = 0 ; i < board.getRowSize(); i++) {
			System.out.print(i+" ");
			if(i < 10) {
				System.out.print(" ");
			}
			
			if(board.getColSize() > 10) {
				for(int j = 0 ; j < board.getColSize(); j ++) {
					System.out.print("|  ");
					System.out.print(board.getCell(i,j).toString());
					System.out.print("  ");
				}
			}else {
				for(int j = 0 ; j < board.getColSize(); j ++) {
					System.out.print("| ");
					System.out.print(board.getCell(i,j).toString());
					System.out.print(" ");
				}
			}
			System.out.println("|");
			
			printHorizontalLine();
		}

		printGameInfo();

	}

	private void printGameInfo() {
		System.out.print("   ");
		System.out.println("Flags: " + board.getFlagsLeft() 
					+ "\tTime: "+((System.currentTimeMillis() - startTime)/1000
			 		+" \tMode: " + gameMode));
		System.out.println();
	}

	private void printHeadingNumbers() {
		if(board.getColSize()> 10) {
			System.out.print("      ");
			for(int j = 0 ; j < board.getColSize(); j ++) {
				System.out.print(j);
				if(j<10) {
					System.out.print(" ");
				}
				System.out.print("    ");
			}
		}else {
			System.out.print("     ");
			for(int j = 0 ; j < board.getColSize(); j ++) {
				System.out.print(j);
				System.out.print("   ");
			}
		}
		System.out.println();
	}

	private void printHorizontalLine() {
		System.out.print("   ");
		if(board.getColSize()>10) {
			for(int i = 0 ; i < board.getColSize(); i++) {
				System.out.print("——————");
			}
		}else{
			for(int i = 0 ; i < board.getColSize(); i++) {
				System.out.print("————");
			}
		}
		System.out.println("—");

	}

}
