package game;

import java.io.Serializable;

import javax.swing.JOptionPane;

public class NPC implements Serializable{
	private String name;
	
	public NPC(String a) {
		name = a;
	}
	
	public String getName() {
		return name;
	}

	public void setName(String a) {
		name = a;
	}
	
	public void say(String dialogue) {
		Game.print(name.toUpperCase() + "\n" + dialogue);
	}
	
	public void talk() {
		Game.print("You can't talk to " + name +".");
	}
	
	public void giveItem(Item i) {
		Game.print("He doesn't want it");
	}
	
	public int getResponse(String[] list) {
		for (int i=0; i < list.length; i++) {
			Game.print(list[i]);
		}
		String input = JOptionPane.showInputDialog(null, "Choose an option:");
		return Integer.parseInt(input);
	}
}