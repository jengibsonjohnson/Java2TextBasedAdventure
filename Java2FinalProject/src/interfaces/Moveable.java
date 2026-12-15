package interfaces;

import rooms.Room;

/**
 * Moveable interface, indicates that an InteractableObject can be moved
 */
public interface Moveable 
{
	/**
	 * Method to handle moving an object
	 * 
	 * @param currentRoom			the Player's current room
	 */
	public void move(Room currentRoom);
	
	/**
	 * Message presented to player when attempting to move an object 
	 * 
	 * @return		the message to display to Player
	 */
	public String getMoveMessage();
}
