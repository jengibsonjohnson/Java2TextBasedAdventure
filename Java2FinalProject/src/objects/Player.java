package objects;
import game.*;
import rooms.*;
import interfaces.*;
import enums.*;

import java.util.Comparator;
import java.util.List;
import java.util.TreeSet;

/**
 * Class for the Player
 */
public class Player 
{
	/**
	 * Variables
	 * 3.3 Use of a TreeSet or TreeMap
	 */
	private Room currentRoom;
	private Inventory inventory;
	private TreeSet<String> visitedRooms;

	/**
	 * Default constructor
	 * @param startingRoom	the room they start in
	 */
	public Player(Room startingRoom)
	{		
		// Start their visited room history
		this.currentRoom = startingRoom;
		this.visitedRooms = new TreeSet();
		visitRoom(currentRoom);

		// Add starting inventory
		this.inventory = new Inventory();
		inventory.addItem(new Kindling());
	}

	/**
	 * Get the Player's current room/location
	 * @return	the Room they are in
	 */
	public Room getCurrentRoom()
	{
		return currentRoom;
	}

	/**
	 * Set the current room/location
	 * @param newRoom	the Room they are going to
	 */
	public void setCurrentRoom(Room newRoom)
	{
		this.currentRoom = newRoom;
	}

	/**
	 * Add to the list of Player's visited Rooms
	 * @param room
	 */
	public void visitRoom(Room room)
	{
		visitedRooms.add(room.getRoomName());
	}

	/**
	 * 
	 */
	public void displayVisitedRooms()
	{
		System.out.println("====== Discovered Locations =======\n");

		visitedRooms.forEach(room -> System.out.println("* " + room));

		System.out.println("\n===================================");
	}

	/**
	 * Get the current inventory for the Player
	 * @return	the Inventory List
	 */
	public List<InteractableObject> getInventory()
	{
		return inventory.getInventory();
	}

	/**
	 * Display the inventory
	 * 2.1 Use of lambda expressions in at least five scenarios (#3)
	 * 3.4 Use of the Comparator or Comparable interface
	 * 3.5 Valid example of a foreach statement
	 * 4.5 Use of the stream pipeline and console
	 */
	public void displayPlayerInventory()
	{
		System.out.println("====== Inventory ==================\n");

		this.getInventory().stream()
		.sorted(Comparator.comparing(InteractableObject::getName))
		.forEach(item -> System.out.println("* " + item.getName()));

		System.out.println("\n===================================");
	}

	/**
	 * Add item to inventory
	 * @param item		item to add
	 */
	public void addItem(InteractableObject item)
	{
		inventory.addItem(item);
	}

	/**
	 * Remove item from inventory
	 * @param item		item to remove
	 */
	public void removeItem(InteractableObject item)
	{
		inventory.removeItem(item);
	}

	/**
	 * Check to see if Player has an object
	 * @param name		object to search for
	 * @return			bool for if they have that object
	 */
	public Boolean hasItem(String name) 
	{
		return inventory.getHasItem(name);
	}

	/**
	 * Search the inventory for an item by name
	 * @param name		object to search for
	 * @return			InteractableObject 
	 */
	public InteractableObject searchInventory(String name)
	{
		return inventory.searchInventory(name);
	}

}
