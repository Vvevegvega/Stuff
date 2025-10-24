package src.players;

import src.items.Item;

public abstract class Player {
	
	protected int HP;
	protected Item[] items;
	protected int numItems;
	
	public Player() {
		this.HP = 3;
		this.items = new Item[4];
		this.numItems = 0;
	}

	public void decreaseLife(int damage) {
		this.HP = this.HP - damage;
		
		this.HP = this.HP <0
				? 0
				: this.HP;
	}
	
	public void useItem(int i) {
		if(i >= 0 && i < items.length) {
			items[i].use();
		}
	}
	
	private void shootOther() {
		
	}
	
	public String toString() {
		String toString = "HP: " + this.HP 
				+"\nItems: ";
		for(int i = 0 ; i<items.length ; i++) {
			if(items[i] != null) {
				toString += items[i].toString() + ",";
			}
		}
		return toString.substring(0, toString.length()-2);
	}
	
	public abstract void playTurn();

}
