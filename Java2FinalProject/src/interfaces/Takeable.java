package interfaces;

import objects.*;
import rooms.Room;

/**
 * Takeable Interface, indicates that an object can be added to the Player inventory 
 */
public interface Takeable 
{
	/** 
	 * Method to take the object and put in inventory 
	 * 
	 * @param currentRoom			the Player's current room
	 */
	public void take(Room currentRoom);
	
	/**
	 * Message presented to player when attempting to take object 
	 * 
	 * @param item			the item being taken
	 * @return				the message to display to the Player
	 */
	default public String getPickupMessage(InteractableObject item) 
	{
		if (item == null || item.getName() == null)
		{
			return "\nThe item was added to your inventory.\n";
		}
		
		return "\n" + item.getName() + " was added to your inventory.\n";
	}
}
