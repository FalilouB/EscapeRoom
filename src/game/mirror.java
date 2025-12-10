package game;

public class mirror extends Item {
	private boolean isOpen;
	
	public mirror() {
		super("mirror");
		isOpen= false;
	}
	
	@Override
	public void use() {
		Game.print("Either open or close the mirror");
	}
	
	@Override
	public void open() {
		if (isOpen) {
			Game.print("The mirror is open.");
		} else {
			isOpen = true;
			Game.print("You open the mirror and see a key laying there");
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
