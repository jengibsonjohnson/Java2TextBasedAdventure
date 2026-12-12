package interfaces;

import enums.*;
import game.*;
import rooms.*;
import objects.*;

/**
 * Legible Interface, indicates whether an object can be read
 */
public interface Legible 
{
	/** 
	 * Reads the objects and marks as read 
	 */
	public void read(Player player);
	
	/**
	 * Checks whether the object has been read 
	 *  
	 * @return		true if has been read, otherwise false
	 */
	public Boolean getHasBeenRead();
	
	/**
	 * Set whether the object has been read
	 * 
	 * @param value			true if it has been read, otherwise false
	 */
	public void setHasBeenRead(Boolean value);
	
}
