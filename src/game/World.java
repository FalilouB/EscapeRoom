package game;

public class World {	
	public static Room buildWorld() {
		Room bedroom = new Room("Bedroom", "The Bedroom");
		Room bathroom = new Room("Bathroom", "The bathroom");
		Room hallway = new Room("Hallway", "The Hallways");
		Room room1 = new Room("Room 1", "The first room opposite of the bedroom");
		Room room2 = new Room("Room 2", "The second room opposite of the bedroom");
		Room livingroom = new Room("Livingroom", "The living room; neatly organized");
		Room kitchen = new Room("Kitchen", "The messy kitchen");
		Room basement = new Room("Basement", "The dark basement");
		Room outside = new Room("Outside", "The great Outdoors!!!");

		//bathroom
		Item mirror = new mirror();
		Item key = new key();
		Item bathtub = new Item("bathtub");
		bathtub.setHeavy(true);
		mirror.setHeavy(true);

		//bedroom
		Item lamp = new Item("lamp");
		Item backpack = new backpack();
		Item bed = new Item("bed");
		Item desk = new Item("desk");

		bed.setHeavy(true);
		desk.setHeavy(true);

		//hallway
		Item painting = new Item("painting");
		Item bed1 = new Item("bed1");
		Item bed2 = new Item("bed2");

		painting.setHeavy(true);
		bed1.setHeavy(true);
		bed2.setHeavy(true);
		NPC john = new john();

		//livingroom
		Item couches = new Item("couches");
		Item tv = new Item("tv");
		Item closet = new closet();

		closet.setHeavy(true);
		couches.setHeavy(true);
		tv.setHeavy(true);
		NPC tobias = new tobias();
		
		//kitchen
		Item sink = new Item("sink");
		Item lunchtable = new Item("lunchtable");
		Item fridge = new Item("fridge");
		Item basementkey = new basementkey();

		sink.setHeavy(true);
		lunchtable.setHeavy(true);
		fridge.setHeavy(true);


		//basement
		Item equipment = new Item("equipment");
		Item workbench = new Item("workbench");

		equipment.setHeavy(true);
		workbench.setHeavy(true);
		
		bedroom.addExit(bathroom, 1);
		bedroom.addExit(hallway, 0);
		bedroom.addItem(lamp);
		bedroom.addItem(backpack);
		bedroom.addItem(bed);
		bedroom.addItem(desk);
		bedroom.addItem(painting);
		
		bathroom.addExit(bedroom, 0);
		bathroom.addItem(key);
		bathroom.addItem(bathtub);
		bathroom.addItem(mirror);

		
		hallway.addExit(bedroom, 1);
		hallway.addExit(room1, 2);
		hallway.addExit(room2, 3);
		hallway.addExit(livingroom, 0);
		hallway.addItem(painting);
		hallway.addNPC(john);
		hallway.setLock(true);
		

		room1.addExit(hallway, 3);
		room1.addItem(bed1);
		room1.setLock(true);
		room2.addExit(hallway, 2);
		room2.addItem(bed2);
		room2.setLock(true);
		
		livingroom.addExit(hallway, 1);
		livingroom.addExit(kitchen, 2);
		livingroom.addExit(outside, 3);
		livingroom.addItem(couches);
		livingroom.addItem(closet);
		livingroom.addItem(tv);
		livingroom.addNPC(tobias);
		
		kitchen.addExit(livingroom, 3);
		kitchen.addExit(basement, 5);
		kitchen.addItem(sink);
		kitchen.addItem(lunchtable);
		kitchen.addItem(fridge);
		
		basement.addExit(kitchen, 4);
		basement.addExit(outside, 2);
		basement.addItem(equipment);
		
		basement.addItem(workbench);
		basement.setLock(true);

		return bedroom;
	}

}
