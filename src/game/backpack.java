package game;

public class backpack extends Item {
	private boolean isOpen;
	
	public backpack() {
		super("backpack");
		isOpen= false;
	}
	
	@Override
	public void use() {
		Game.print("Either open or close the backpack");
	}
	
	@Override
	public void open() {
		if (isOpen) {
			Game.print("The backpack is open.");
		} else {
			isOpen = true;
			Game.addInventoryItem(new diary());
			Game.print("You open the backpack and find a diary");
		}
	}
	
	@Override
	public void close() {
		if (isOpen) {
			Game.print("Just leave it open.");
		} else {
			Game.print("It's already closed, genius.");
		}
	}
}
