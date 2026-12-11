package interfaces;

import enums.*;
import game.*;
import rooms.*;
import objects.*;

/**
 * Edible Interface, indicates that an object can be eaten
 */
public interface Edible 
{
	/**
	 * Eat the item 
	 */
	public void eat();
	
	/** 
	 * Check the current eaten status of the item 
	 * 
	 * @return		if the object has been eaten
	 */
	public Boolean getIsEaten();
	
	/** 
	 * Message presented to player when eating the item 
	 * 
	 * @return		the message to present to the Player
	 */
	public String getEatMessage();
}