package rooms;

import game.*;
import objects.*;
import java.util.*;

/**
 * Abstract Base Class for all Rooms in game
 * 
 * Room is declared abstract because every room must provide its own
 * implementation of examine() and onEnter().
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
	 * @return	roomName
	 */
	public String getRoomName()
	{
		return roomName;
	}
	
	/**
	 * Get the room description
	 * @return	description
	 */
	public String getDescription() 
	{
        return roomDescription;
    }
	
	/**
	 * Get the examination description text
	 * @return
	 */
	public String getExaminationDescription()
	{
		return examinationDescription;
	}
	
	/**
	 * Get if an exit exists for a Room in a given direction
	 * @param direction		which direction the Player wants to go
	 * @return				what Room is in that direction, if any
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
     * @param newDescription
     */
    public void setDescription(String newDescription)
    {
    	this.roomDescription = newDescription;
    }
    
    /**
     * Set a new examination description for a room
     * @param newDescription
     */
    public void setExaminationDescription (String newDescription)
    {
    	this.examinationDescription = newDescription;
    }
	
    /**
     * Set the exits for a Room
     * @param direction		which direction
     * @param neighbor		what Room is in that direction, if any
     */
	public void setExit(String direction, Room neighbor) 
	{
        exits.put(direction.toUpperCase(), neighbor);
    }

	/**
	 * Get the current inventory for the Player
	 * @return 	the list
	 */
	public List<InteractableObject> getInventory()
	{
		return itemList.getInventory();
	}

	/**
	 * Add item to room inventory
	 * @param item		item to add
	 */
	public void addItem(InteractableObject item)
	{
		itemList.addItem(item);
	}

	/**
	 * Remove item from room inventory
	 * @param item		item to remove
	 */
	public void removeItem(InteractableObject item)
	{
		itemList.removeItem(item);
	}

	/**
	 * Check to see if the room has a given object
	 * @param name		item to search for
	 * @return			whether that object exists
	 */
	public Boolean hasItem(String name) 
	{
		return itemList.getHasItem(name);
	}
	
	/**
	 * Search the room inventory/item list
	 * @param name		item to search for
	 * @return			the InteractableObject matching that name
	 */
	public InteractableObject searchInventory(String name)
	{
		return itemList.searchInventory(name);
	}
	
	/**
	 * Abstract method: Every room must define its own description upon examination
	 */
	public abstract void examine();
}
