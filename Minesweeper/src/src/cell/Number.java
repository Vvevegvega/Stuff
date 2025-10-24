package src.cell;

public class Number extends Cell{
	
	private int bombCounter;

	public Number(int bombCounter) {
		this.bombCounter = bombCounter;
	}

	@Override
	public String toString() {
		if(this.opened) {
			return String.valueOf(bombCounter);
		}
		if(this.marked) {
			return "⚑";
		}
		return "X";

	}

	@Override
	public void open() {
		this.opened = true;
	}
}
