package interfaces;

import objects.*;
import rooms.Room;

/**
 * Droppable Interface, indicates that an object can be dropped from Player's inventory
 */
public interface Droppable 
{
	/**
	 * Drop the object and remove from inventory 
	 */
	public void drop(Room currentRoom);
	
	/**
	 * Message presented to player when attempting to drop object 
	 * 
	 * @param item		the object being removed
	 * @return			the message to display to the Player
	 */
	default public String getDropMessage(InteractableObject item)
	{
		if (item == null || item.getName() == null)
		{
			return "\nThe item was removed from your inventory.\n";
		}
		
		return "\n" + item.getName() + " was removed from your inventory.\n";
	}
}
