package interfaces;

import enums.*;
import game.*;
import rooms.*;
import objects.*;

/**
 * Droppable Interface, indicates that an object can be dropped
 */
public interface Droppable 
{
	/**
	 * Drop the object and remove from inventory 
	 */
	public void drop();
	
	/**
	 * Message presented to player when attempting to drop object 
	 * 
	 * @param item		the object being removed
	 * @return			the message to display to the Player
	 */
	default public String getDropMessage(InteractableObject item)
	{
		return "\n" + item.getName() + " was removed from your inventory.\n";
	}
}
