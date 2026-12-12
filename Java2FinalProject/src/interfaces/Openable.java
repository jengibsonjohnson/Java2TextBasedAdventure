package interfaces;

import objects.Player;
import rooms.*;

/**
 * Openable Interface, indicated that an object can be opened or closed
 */
public interface Openable 
{
	/**
	 * Message presented to Player when attempting to use object 
	 * 
	 * @return			the message to display to the Player
	 */
	public String getOpenMessage();
	
	/**
	 * Method to handle opening an object
	 * 
	 * @param currentRoom		the Player's current room
	 */
	public void open(Room currentRoom, Player player);
	
	/**
	 * Close the object
	 */
	public void close(Room currentRoom);
	
	/**
	 * Check whether the object is open or closed
	 * 
	 * @return	isOpen flag
	 */
	public Boolean getIsOpen();
	
	/**
	 * Get the isOpen value for the object
	 * 
	 * @param value 	true means the object is open, false means is is closed
	 */
	public void setIsOpen(Boolean value);
}
