package game;

public class tobias extends NPC {
	private int convoNumber;

	public tobias() {
		super("tobias");
	}
	
	@Override
	public void talk() {
		if (convoNumber == 0) {
			say("Hey! Name's tobias. What do you need?");
			String[] responses = 
				{
					"1. How's your day going?",
					"2. Atleast you remember your name",
					"3. How can I get to the basement?"
				};
			int option = getResponse(responses);
			switch(option) {
				case 1:
					say("Same as usual, thanks for asking.");
					convoNumber = 0;
					break;
				case 2:
					say("Thanks I guess");
					convoNumber = 0;
					break;
				case 3:
					say("You know what, I'll give you the key if you find my diary, left it in a backpack.");
					convoNumber = 1;
					break;
				default:
					say("huh?? what was that?");
			}
		} else if(convoNumber == 1) {
			say("Where's my diary??");
		} else if (convoNumber == 2) {
			say("Thanks. I gave you the key.");
		}
	}
	
	@Override
	public void giveItem(Item a) {
		if (a.getName().equals("diary")) {
			Game.removeInventory(a);
			Game.addInventoryItem(new basementkey());
			convoNumber = 2;
		} else {
			say("That's not what I want");
		}	
	}
}
