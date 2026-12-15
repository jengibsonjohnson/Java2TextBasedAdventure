package interfaces;

import rooms.Room;

/**
 * Edible Interface, indicates that an object can be eaten
 */
public interface Edible 
{
	/**
	 * Eat the item 
	 * 
	 * @param currentRoom 		the Player's current room
	 */
	public void eat(Room currentRoom);
	
	/** 
	 * Check the current eaten status of the item 
	 * 
	 * @return		true if the object has been eaten, otherwise false
	 */
	public Boolean getIsEaten();
	
	/**
	 * Updates the isEaten value for the Edible object
	 * 
	 * @param value		true if eaten and no longer available, otherwise false
	 */
	public void setIsEaten(Boolean value);
	
	/** 
	 * Message presented to player when eating the item 
	 * 
	 * @return		the message to present to the Player
	 */
	public String getEatMessage();
	
	/** 
	 * Message presented to player when the item is no longer available to eat
	 * 
	 * @return		the message to present to the Player
	 */
	public String getAllEatenMessage();
	
	
}