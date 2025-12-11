package game;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.HashMap;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class Game {
	public static void main(String[] args) {
		file();
		gui = new EscapeRoomGUI();
		gui.setVisible(true);
		print(currentroom);
	}
	
	private static EscapeRoomGUI gui;
	private static Room currentroom = World.buildWorld();
	public static ArrayList<Item> Storage = new ArrayList<>();
	public static HashMap<String, String> map = new HashMap<>();
	
	public static void processCommand(String command) {
		command = command.toLowerCase();
		command = command.replaceAll("\\b(the|to)\\b","");
		command = command.replaceAll("\\s+", " ");
		command = command.trim();
		String[] a = command.split(" ");
		String one = a[0];
	switch (one) {
		case "go":
			move(a[1]);
			break;
		case "take": 
			takeItem(a[1]);
			break;
		case "use":
			useItem(a[1]);
			break;
		case "open":
			openItem(a[1]);
			break;
		case "close":
			closeItem(a[1]);
			break;
		case "read":
			readItem(a[1]);
			break;
		case "talk":
			talk(a[1]);
			break;
		case "give":
			give(a[1], a[2]);
			break;
		case "i":
			System.out.println(Storage);
			break;
		case "exit":
			System.out.println("Farewell!!");
			System.exit(0);
			break;
		case "load":
			loadgame();
			break;
		case "save":
			savegame();
			break;
		default:
			System.out.println("I don't know what this means");
		}
		print(currentroom);
	}
	
	public static void print(Object text) {
		gui.print(text.toString());
	}
	
	public static void writeObject(File SaveFile) {
		
	}

	public static void file() {
		try {
			File DataFile = new File("rooms.txt");
			Scanner input = new Scanner(DataFile);
			while (input.hasNextLine()) {
				map.put(input.nextLine(),input.nextLine());
				input.nextLine();
			}
			input.close();
		} catch (FileNotFoundException ex) {
			System.out.println("File rooms.txt not found");
		}
	}
		
	public static void savegame() {
		try {
			File SaveFile = new File("data.sav");
			SaveFile.createNewFile();
			ObjectOutputStream outStream = new ObjectOutputStream(new FileOutputStream(SaveFile));
			outStream.writeObject(currentroom);
			outStream.writeObject(Storage);
			outStream.writeObject(Room.list);
			outStream.close();
		} catch (FileNotFoundException ex) {
			System.out.println("File data.sav not found");
		} catch (IOException ex) {
			ex.printStackTrace();
			System.out.println("File data.sav not found");
		}
	}
	
	public static void loadgame() {
		try {
			File SaveFile = new File("data.sav");
			ObjectInputStream inStream = new ObjectInputStream(new FileInputStream(SaveFile));
			currentroom = (Room) inStream.readObject();
			Storage = (ArrayList<Item>) inStream.readObject();
			Room.list = (ArrayList<Room>) inStream.readObject();
			inStream.close();
		} catch(FileNotFoundException ex) {
			System.out.println("File data.sav not found");
		} catch(IOException ex) {
			System.out.println("File data.sav not found");			
		} catch (ClassNotFoundException e) {
			System.out.println("File data.sav not found");			
		}
	}
	
	public static void move(String direction) {
		int dir = -1;
		switch (direction) {
			case "east": dir = 0; break;
			case "west": dir = 1; break;
			case "north": dir = 2; break;
			case "south": dir = 3; break;
			case "up": dir = 4; break;
			case "down": dir = 5; break;
			}
			Room nextroom = currentroom.getExit(dir);
			if (nextroom == null) {
				Game.print("You can't go this way!");
			} else if (nextroom.isLocked()){
				Game.print("That room is locked");
			} else {
				currentroom = nextroom;
			}
	}
			
	public static void takeItem(String name) {
		Item i = currentroom.getItem(name);
		if (i == null) {
			Game.print("There is no item to take");
		} else if (i.isheavy()) {
			Game.print("You can't take the "+name);
		} else {
			Storage.add(i);
			currentroom.removeItem(name);
			Game.print("You took the "+ name);
		}
	}
	
	public static void useItem(String i) {
		for (Item a: Storage) {
			if (a.getName().equals(i)) {
				a.use();
				return;
			}
		}
		Game.print("You don't have this item yet.");
	}
	
	public static void openItem(String name) {
		Item i = currentroom.getItem(name);
		if (i == null) {
			Game.print("There is no item to open");
		} else {
			i.open();
		}
	}
	
	public static void closeItem(String name) {
		Item i = currentroom.getItem(name);
		if (i == null) {
			Game.print("There is no item to close");
		} else {
			i.close();
		}
	}
	
	public static void readItem(String i) {
		for (Item a: Storage) {
			if (a.getName().equals(i)) {
				a.read();
				return;
			}
		}
		Game.print("You don't have this item yet.");
	}
	
	public static void talk(String name) {
		NPC a = currentroom.getNPC();
		if (a == null || !a.getName().equals(name)) {
			Game.print("There is no character in this room");
		} else {
			a.talk();
		}
	}
	
	public static void give(String name, String i) {
		NPC a = currentroom.getNPC();
		if (a == null || !a.getName().equals(name)) {
			Game.print("There is no character in this room");
		} else {
			Item st = null; 
			for (Item b: Storage) {
				if (b.getName().equals(i)) {
					st = b;
				}
			}
			if (st != null) {
				a.giveItem(st);
			}
		}  
	}

	public static Room Getcurrentroom() {
		return currentroom;
	}
	
	public static void addInventoryItem(Item i) {
		Storage.add(i);
	}
	
	public static void removeInventory(Item i) {
		Storage.remove(i);
	}

}
