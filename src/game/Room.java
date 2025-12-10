package game;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;

public class Room implements Serializable{
	private String name;
	private Room[] room;
	private NPC npc;
	private boolean lock;
	private HashMap<String, Item> item = new HashMap<>();
	public static ArrayList<Room> list = new ArrayList<>();
	
		public Room(String a, String b) {
			name = a;
			room = new Room[6];
			list.add(this);
		}
		
		public String getroom() {
			return name;
		}
		
		public String getdescription() {
			return Game.map.get(name);
		}
		
		public void setroom(String a) {
			name = a;
		}
		
		public void setdescription(String b) {
			Game.map.get(name);
		}
		
		public String toString() {
			return name + "\n" + Game.map.get(name);
		}
		
		public void addExit(Room travel, int index) {
			room[index] = travel;
		}
		
		public Room getExit(int index) {
			return room[index];
		}
		
		public void addItem(Item i) {
			item.put(i.getName(),i);
		}
				
		public Item getItem(String a) {
			return item.get(a);
		}
		
		public void removeItem(String name) {
			item.remove(name);
		}
		
		public boolean isLocked() {
			return lock;
		}
		
		public void setLock(boolean locked) {
			lock = locked;
		}
		
		public void addNPC(NPC i) {
			npc = i;
		}
		
		public NPC getNPC() {
			return npc;
		}
}
