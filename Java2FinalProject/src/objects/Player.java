package objects;
import rooms.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.function.Supplier;
import java.util.function.Predicate;

/**
 * Class for the Player
 */
public class Player 
{
	/**
	 * Variables
	 * 3.3 Use of a TreeSet or TreeMap
	 */
	private Room currentRoom;							// Player's current Room
	private Inventory inventory;						// Player's inventory
	private TreeSet<String> visitedRooms;				// List of Player's visited Rooms
	private TreeMap<String, Integer> roomVisitCount;	// List of Player's visited Rooms count
	private Boolean hasReadNellsBook;					// Flag for reading Nell's BOOK
	private Boolean hasStartedFire;						// Flag for starting fire in HEARTH
	private Boolean hasCreatedTonic;					// Flag for creating TONIC
	private Boolean hasFoundKey;						// Flag for finding the KE
	private Boolean isGameOver;							// Flag for if Player has reached end game

	/**
	 * Default constructor for the Player object
	 * Supplier was implemented here to handle generating a random amount of KINDLING the Player
	 * starts the game with.
	 * 
	 * @param startingRoom		the room the Player starts in
	 */
	public Player(Room startingRoom)
	{		
		// Prevent the Player from starting in a NULL room
		// If room passed in is null, throw exception
		if (startingRoom == null)
		{
			throw new IllegalArgumentException("Starting room cannot be null!");
		}
		
		// Set starting room for Player
		this.currentRoom = startingRoom;

		// Start Tree Set for player's visited room history
		// TreeSet stores the unique room names and keeps them in alphabetical order
		this.visitedRooms = new TreeSet<String>();

		// Initialize Tree Map for room visit counts
		// TreeMap stores room name and visit counts while automatically maintaining the keys in alphabetical order
		this.roomVisitCount = new TreeMap<>();

		visitRoom(currentRoom);
		
		// Create the Player inventory
		this.inventory = new Inventory();

		// Get random amount of KINDLING to add to Player's inventory (Between 1 and 3)
		Supplier<Integer> randomKindlingCount = () -> (int)(Math.random() * 3) + 1;
		
        // Get the amount of KINDLING to add
		int count = randomKindlingCount.get();
		
        // Add the KINDLING to the Player's inventory
		for (int i = 0; i < count; i++)
		{
		    inventory.addItem(new Kindling());
		}
		
		this.hasReadNellsBook = false;
		this.hasStartedFire = false;
		this.hasCreatedTonic = false;
		this.hasFoundKey = false;
		this.isGameOver = false;
	}

	/**
	 * Get the Player's current room/location
	 * 
	 * @return		the Room they are in
	 */
	public Room getCurrentRoom()
	{
		return currentRoom;
	}

	/**
	 * Set the current room/location, the room cannot be null
	 * 
	 * @param newRoom		the Room they are going to
	 */
	public void setCurrentRoom(Room newRoom)
	{
		// If room passed in is null, throw exception
		if (newRoom == null)
		{
			throw new IllegalArgumentException("New room cannot be null!");
		}
		
		this.currentRoom = newRoom;
	}

	/**
	 * Add to the list of Player's visited Rooms. As visitedRoom is a TreeSet, a room will only be added once
	 * no matter how many times a Player visits that room. The roomVisitCount is a TreeMap, so this will store
	 * the roomName as the key and the number of visits as the value and will increment when the Player returns.
	 * 
	 * @param room			the Room the Player has visit
	 */
	public void visitRoom(Room room)
	{
		// Verify the room has been passed in
		if (room == null)
		{
			return;
		}
		
		String roomName = room.getRoomName();

		// Add the visited room to the TreeSet
		visitedRooms.add(roomName);

		// Add +1 to the room count in the TreeMap
		roomVisitCount.put(roomName, roomVisitCount.getOrDefault(roomName, 0) + 1);
	}

	/**
	 * Display the set list of rooms the player has visited according to the TreeSet. It will display them by default
	 * which is by Room Name ascending, no sorting logic needed (like Collections.sort()). The TreeMap will get the count of the 
	 * times the Player has been in that particular room.
	 */
	public void displayVisitedRooms()
	{
		System.out.println("\n====== Discovered Locations =======\n");

		// Display the rooms visited and the count of how many times the player was in that room
		visitedRooms.forEach(room -> System.out.println("* " + room + "\t\t (" + roomVisitCount.get(room) + " visits)"));

		System.out.println("\n===================================\n");
	}

	/**
	 * Get the current inventory for the Player
	 * 
	 * @return		the Inventory List
	 */
	public List<InteractableObject> getInventory()
	{
		return inventory.getInventory();
	}

	/**
	 * Display the inventory to the Player
	 * 2.1 Use of lambda expressions in at least five scenarios (#3)
	 * 3.4 Use of the Comparator or Comparable interface
	 * 3.5 Valid example of a foreach statement
	 */
	public void displayPlayerInventory()
	{
		System.out.println("\n====== Inventory ==================\n");

		// Put the player's inventory into a new list
		List<InteractableObject> sortedInventory = new ArrayList<InteractableObject>(this.getInventory());

		// Sort the new inventory list
		// Comparator defines a sorting rule without modifying the InteractableObject class. 
		// The list is sorted alphabetically using comparing() function. Unlike Comparable, it does not require
        // modifying the class. This allows for different sorting rules to be created whenever needed.
		Collections.sort(sortedInventory, Comparator.comparing(InteractableObject::getName));	

		// Print each item name in the sorted inventory
		for (InteractableObject item : sortedInventory)
		{
			System.out.println("* " + item.getName());
		}

		System.out.println("\n===================================\n");
	}

	/**
	 * Add item to inventory
	 * 
	 * @param item		item to add
	 */
	public void addItem(InteractableObject item)
	{
		inventory.addItem(item);
	}

	/**
	 * Remove item from inventory
	 * 
	 * @param item		item to remove
	 */
	public void removeItem(InteractableObject item)
	{
		inventory.removeItem(item);
	}

	/**
	 * Check to see if Player has an object
	 * 
	 * @param name		object to search for
	 * @return			true if they have that object, otherwise false
	 */
	public Boolean hasItem(String name) 
	{
		return inventory.getHasItem(name);
	}
	
	/**
	 * Predicate used to determine if the Player has read Nell's book. This condition is used by 
	 * the game to determine if certain actions can occur
	 * 
	 * @return		true if the requirement has been met, otherwise false
	 */
	public Boolean hasReadNellsBookPredicate()
	{
	    Predicate<Player> hasReadBook = player -> player.getHasReadNellsBook();

	    return hasReadBook.test(this);
	}
	
	/**
	 * Gets if the Player has read Nell's book
	 * 
	 * @return		true if the book has been read, otherwise false
	 */
	public Boolean getHasReadNellsBook()
	{
		return hasReadNellsBook;
	}
	
	/**
	 * Set if the Player has read Nell's book
	 * 
	 * @param value		true if the book has been read, otherwise false
	 */
	public void setHasReadNellsBook(Boolean value)
	{
		this.hasReadNellsBook = value;
	}

	/**
	 * Gets if the Player has started the fire
	 * 
	 * @return		true if they have created, otherwise false
	 */
	public Boolean getHasStartedFire()
	{
		return hasStartedFire;
	}
	
	/**
	 * Sets if the Player has started the fire (or if it was always burning since the world's been turning)
	 * 
	 * @param value			true if the Player has started the fire, otherwise false
	 */
	public void setHasStartedFire(Boolean value)
	{
		this.hasStartedFire = value;
	}
	
	/**
	 * Get if the Player has created the Tonic
	 * 
	 * @return 		true if they have created, otherwise false
	 */
	public Boolean getHasCreatedTonic()
	{
		return hasCreatedTonic;
	}
	
	/**
	 * Set that the Player has created the Tonic
	 * 
	 * @param value			true if Player has created Tonic, otherwise false
	 */
	public void setHasCreatedTonic(Boolean value)
	{
		this.hasCreatedTonic = value;
	}
	
	/**
	 * Get if the Player has found the key to Nell's Door
	 * 
	 * @return 		true if they have found, otherwise false
	 */
	public Boolean getHasFoundKey()
	{
		return hasFoundKey;
	}
	
	/**
	 * Set that the Player has found the key to Nell's Door
	 * 
	 * @param value			true if the Player has found the Key, otherwise false
	 */
	public void setHasFoundKey(Boolean value)
	{
		this.hasFoundKey = value;
	}
	
	/**
	 * Get if the Player has ended the game
	 * 
	 * @return 		true if they have, otherwise false
	 */
	public Boolean getIsGameOver()
	{
		return isGameOver;
	}
	
	/**
	 * Set that the Player has ended the game
	 * 
	 * @param value			true if the Player is in end game, otherwise false
	 */
	public void setIsGameOver(Boolean value)
	{
		this.isGameOver = value;
	}
	
	/**
	 * Search the inventory for an item by name
	 * 
	 * @param name		object to search for
	 * @return			matching InteractableObject (or null)
	 */
	public InteractableObject searchInventory(String name)
	{
		if (name == null)
		{
			return null;
		}
		
		return inventory.searchInventory(name);
	}

}
