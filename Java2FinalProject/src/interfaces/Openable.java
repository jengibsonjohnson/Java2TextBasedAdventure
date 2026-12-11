package interfaces;

import rooms.*;

/**
 * Openable Interface, indicated that an object can be opened or closed
 */
public interface Openable 
{
	/** 
	 * Message presented to player when attempting to use object 
	 */
	public String getOpenMessage();
	
	/**
	 * Open the object
	 */
	public void open(Room currentRoom);
	
	/**
	 * Close the object
	 */
	public void close();
	
	/**
	 * Check whether the object is open or closed
	 * @return	isOpen flag
	 */
	public Boolean getIsOpen();
	
	/**
	 * Get the isOpen value for the object
	 * @param value 	true means the object is open, false means is is closed
	 */
	public void setIsOpen(Boolean value);
}
