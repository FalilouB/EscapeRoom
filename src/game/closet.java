package game;

public class closet extends Item {
	private boolean isOpen;
	
	public closet() {
		super("closet");
		isOpen= false;
	}
	
	@Override
	public void use() {
		Game.print("Either open or close the closet");
	}
	
	@Override
	public void open() {
		if (isOpen) {
			Game.print("The closet is open.");
		} else {
			isOpen = true;
			Game.Getcurrentroom().addItem(new diary());
			Game.print("You open the closet and find a keyset");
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
