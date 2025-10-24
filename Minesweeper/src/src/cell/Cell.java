package src.cell;

public abstract class Cell {

	public boolean marked;
	public boolean opened;
	
	public void mark() {
		marked = marked
				? false
				: true;
	}

	public boolean isMarked() {
		return marked;
	}

	public boolean isOpened() {
		return opened;
	}
	
	@Override
	public abstract String toString();
	public abstract void open();

}
