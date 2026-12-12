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
	 * @param player			the current Player
	 */
	public void open(Room currentRoom, Player player);
	
	/**
	 * Close the object
	 * 
	 * @param currentRoom		the current room the object is in
	 */
	public void close(Room currentRoom);
	
	/**
	 * Check whether the object is open or closed
	 * 
	 * @return			true if item is open, otherwise false
	 */
	public Boolean getIsOpen();
	
	/**
	 * Gets whether the object is open or closed
	 * 
	 * @param value 	true means the object is open, false means it is closed
	 */
	public void setIsOpen(Boolean value);
}
