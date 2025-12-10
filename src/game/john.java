package game;

public class john extends NPC{
	private int convoNumber;

	public john() {
		super("john");
	}
	
	@Override
	public void talk() {
		if (convoNumber == 0) {
			say("Hello! How can I help you?");
			String[] responses = 
				{
					"1. Where is this place, Where am I?",
					"2. Do you know my name?",
					"3. How can I get out?"
				};
			int option = getResponse(responses);
			switch(option) {
				case 1:
					say("No clue, I woke up here too.");
					convoNumber = 1;
					break;
				case 2:
					say("How should I know? I don't even know my own name!");
					convoNumber = 2;
					break;
				case 3:
					say("Figure it out!");
					convoNumber = 3;
					break;
				default:
					say("huh?? what was that?");
			}
		} else if (convoNumber == 1) {
			convo1();
			convoNumber = 4;
		} else if (convoNumber == 2) {
			convo2();
			convoNumber = 4;
		} else if (convoNumber == 3) {
			convo3();
			convoNumber = 4;
		} else { 
			say("No more help. You can do it!");
		}
	}
	
	public void convo1() {
			say("What else do you need");
			String[] response1 = 
				{
					"1. How long have you been here?",
					"2. Why are you just standing there?",
					"3. Is there anyone else?"
				};
			int option = getResponse(response1);
			switch(option) {
				case 1:
					say("For as long as I can remember");
					break;
				case 2:
					say("What else would I do?");
					break;
				case 3:
					say("I don't know, I have been in this one spot sine I woke up.");
					break;
				default:
			}
		}
	
	public void convo2() {
			say("Why are you looking at my forhead?");
			String[] response2 = 
				{
					"1. You just look weird. Don't worry about it?",
					"2. No reason. Want me to give you a name?",
					"3. Your name is john"
				};
			int option = getResponse(response2);
			switch(option) {
				case 1:
					say("Don't talk to me!!!");
					break;
				case 2:
					say("No! a name is sacred, it's not something you can just hand out.");
					break;
				case 3:
					say("I see. Thank you");
					break;
				default:
			}
	}
	
	public void convo3() {
			say("Didn't I tell you to figure it out?");
			String[] response3 = 
				{
					"1. You're no help at all",
					"2. I don't like you",
					"3. Please?"
				};
			int option = getResponse(response3);
			switch(option) {
				case 1:
					say("Don't care.");
					break;
				case 2:
					say("That makes both of us.");
					break;
				case 3:
					say("No!!!");
					break;
				default:
			}
	}
		
}
