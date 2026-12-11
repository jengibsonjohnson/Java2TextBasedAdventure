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
	public void read();
	
	/** 
	 * Checks whether the object has been read 
	 */
	public Boolean getHasBeenRead();
	
}
