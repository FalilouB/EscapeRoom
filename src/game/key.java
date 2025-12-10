package game;

public class key extends Item {
	private boolean usedkey;
	
	public key() {
		super("key");
		usedkey = false;
	}
	
	@Override
	public void use() {
		if (Game.Getcurrentroom().getroom().equals("Bedroom")) {
			if (usedkey) {
				Game.print("You already opened the door!");
			} else {
				Game.Getcurrentroom().getExit(0).setLock(false);
				usedkey = true;
				Game.print("Using the tool, you are able to open the hallway door");
			}
		} else {
			Game.print("You don't see any way to use the tool...");
		}
		
	}
}
