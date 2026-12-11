package interfaces;

import enums.*;
import game.*;
import rooms.*;
import objects.*;

/**
 * Takeable Interface, indicates that an object can be added to the Player inventory 
 */
public interface Takeable 
{
	/** 
	 * Method to take the object and put in inventory 
	 */
	public void take();
	
	/**
	 * Message presented to player when attempting to take object 
	 * 
	 * @param item			the item being taken
	 * @return				the message to display to the Player
	 */
	default public String getPickupMessage(InteractableObject item) 
	{
		return "\n" + item.getName() + " was added to your inventory.\n";
	}
}
