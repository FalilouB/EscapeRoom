package game;

public class basementkey extends Item {
	private boolean usedkey;
	
	public basementkey() {
		super("basementkey");
		usedkey = false;
	}
	
	@Override
	public void use() {
		if (Game.Getcurrentroom().getroom().equals("kitchen")) {
			if (usedkey) {
				Game.print("You already opened the door!");
			} else {
				Game.Getcurrentroom().getExit(5).setLock(false);
				usedkey = true;
				Game.print("Using the tool, you are able to open the basement door");
			}
		} else {
			Game.print("You don't see any way to use the tool...");
		}
		
	}
}
