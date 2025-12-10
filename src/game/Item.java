package game;

import java.io.Serializable;

public class Item implements Serializable {
	private String item;
	private boolean isHeavy;
	
	public Item(String a) {
		item = a;
	}
	
	public String getName() {
		return item;
	}
	
	public void setItem(String a) {
		item = a;
	}
	
	public String toString() {
		return item;
	}
	
	public void use() {
		Game.print("You cannot use this item.");
	}
	
	public void open() {
		Game.print("You cannot open this item.");
	}
	
	public void close() {
		Game.print("You cannot close this item.");
	}
	
	public void read() {
		Game.print("You cannot read this item.");
	}
	
	public boolean isheavy() {
		return isHeavy;
	}
	
	public void setHeavy(boolean a) {
		isHeavy = a;
	}
}
