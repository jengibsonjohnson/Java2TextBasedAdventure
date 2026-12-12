package rooms;
import objects.*;
import java.util.*;

/**
 * Abstract Base Class for all Rooms in game
 * 
 * Room is declared abstract because every room must provide its own implementation of examine().
 * 
 * Comparable defines the natural/default ordering of the Room objects. Unlike Comparator, the sorting rule is built directly into the class
 * by overriding the base compareTo() method. Any collection of Room objects can then be sorted with this ordering without having to create a
 * new class.
 */
public abstract class Room implements Comparable<Room>
{
	// Variables
	protected String roomName;					// Name of the room
	private String roomDescription;				// General room description on entering
	private String examinationDescription;		// Further details when Player examines the room
	private Map<String, Room> exits;			// Mapping the exits to the rooms
	private Inventory itemList;					// Inventory for the room
	
	/**
	 * Default constructor for the Room object
	 * 
	 * @param name			the name of the room
	 * @param description	the base description for the room when the Player enters/examines
	 * @param examine		the detailed description shown when examined
	 */
	public Room (String name, String description, String examine)
	{
		this.roomName = name;
		this.roomDescription = description;
		this.examinationDescription = examine;
		this.exits = new HashMap<>();
		this.itemList = new Inventory();
	}
	
	/**
	 * Override of the base compareTo method on Comparable interface. This method defines 
	 * how the list should be sorted (Room Name). 
	 * 
	 * @param other		the Room being compared
	 * @return			a negative value if this Room comes before the other Room,
	 *         			zero if they are considered equal,
	 *         			or a positive value if this Room comes after the other Room
	 */
	@Override
	public int compareTo (Room other)
	{
		// Place this room before the other room
		if(other == null)
		{
			return -1;
		}
		
		// Tied in order
		if(other.roomName == null && this.roomName == null)
		{
			return 0;
		}
		
		// Place this room after the other room
		if (other.roomName != null && this.roomName == null)
		{
			return 1;
		}
		
		// Place this room before the other room
		if (other.roomName == null && this.roomName != null)
		{
			return -1;
		}
		
		return this.roomName.compareTo(other.roomName);
	}
	
	/**
	 * Get the room name
	 * 
	 * @return 			the name of the room
	 */
	public String getRoomName()
	{
		return roomName;
	}
	
	/**
	 * Get the room description
	 * 
	 * @return		description of the room
	 */
	public String getDescription() 
	{
        return roomDescription;
    }
	
	/**
	 * Get the examination description text
	 * 
	 * @return		the examination text
	 */
	public String getExaminationDescription()
	{
		return examinationDescription;
	}
	
	/**
	 * Get if an exit exists for a Room in a given direction
	 * 
	 * @param direction		which direction the Player wants to go
	 * @return				what Room is in that direction, if any exists
	 */
    public Room getExit(String direction) 
    {
        if (direction == null)
        {
        	return null;
        }
    	
    	return exits.get(direction.toUpperCase());
    }
    
    /**
     * Set a new description for a room
     * 
     * @param newDescription		the room's new description
     */
    public void setDescription(String newDescription)
    {
    	// If new description doesn't exist, don't update the description
    	if (newDescription == null)
    	{
    		return;
    	}
    	
    	this.roomDescription = newDescription;
    }
    
    /**
     * Set a new examination description for a room
     * 
     * @param newDescription		the room's new examination description
     */
    public void setExaminationDescription (String newDescription)
    {
    	// If new description doesn't exist, don't update the description
    	if (newDescription == null)
    	{
    		return;
    	}
    	
    	this.examinationDescription = newDescription;
    }
	
    /**
     * Set the exits for a Room
     * 
     * @param direction		which direction the exit is
     * @param neighbor		what Room is in that direction
     */
	public void setExit(String direction, Room neighbor) 
	{
        if (direction == null || neighbor == null)
        {
        	return;
        }
		
		exits.put(direction.toUpperCase(), neighbor);
    }

	/**
	 * Get the current inventory for the room
	 * 
	 * @return 	the list of room's inventory
	 */
	public List<InteractableObject> getInventory()
	{
		return itemList.getInventory();
	}

	/**
	 * Add item to room inventory
	 * 
	 * @param item		item to add
	 */
	public void addItem(InteractableObject item)
	{
		if (item == null)
		{
			return;
		}
		
		itemList.addItem(item);
	}

	/**
	 * Remove item from room inventory
	 * 
	 * @param item		item to remove
	 */
	public void removeItem(InteractableObject item)
	{
		if (item == null)
		{
			return;
		}
		
		itemList.removeItem(item);
	}

	/**
	 * Check to see if the room has a given object
	 * 
	 * @param name		item to search for
	 * @return			whether that object exists
	 */
	public Boolean hasItem(String name) 
	{
		if (name == null)
		{
			return null;
		}
		
		return itemList.getHasItem(name);
	}
	
	/**
	 * Search the room inventory/item list
	 * 
	 * @param name		item to search for
	 * @return			the InteractableObject matching that name
	 */
	public InteractableObject searchInventory(String name)
	{
		if (name == null)
		{
			return null;
		}
		
		return itemList.searchInventory(name);
	}
	
	/**
	 * Abstract method: Every room must define its own description upon examination
	 */
	public abstract void examine();
}
