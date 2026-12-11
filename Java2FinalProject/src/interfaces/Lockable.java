/*
 * 1.2. Polymorphic class structure with use of parent classes and interfaces
 */
package interfaces;

import enums.*;
import game.*;
import rooms.*;
import objects.*;

/**
 * Lockable Interface, indicates whether an object can be locked/unlocked
 */
public interface Lockable 
{
	/** 
	 * Lock the object 
	 */
	public void lock();

	/** 
	 * Check the current locked state of the object 
	 * 
	 * @return		true if the object is currently locked
	 */
	public Boolean getIsLocked();

	/**
	 * Method to handle unlocking an object with specific item/key 
	 * 
	 * @param key		the object the Player trying to use as the key
	 * @return			true if unlocking was successful, otherwise false
	 */
	public Boolean unlock(InteractableObject key);

	/** 
	 * Message presented to player when attempting to interact with locked object 
	 * 
	 * @return			the message to display to Player
	 */
	public String getLockedMessage();
}
