package interfaces;

import objects.*;

/**
 * Breakable interface, indicates whether an object can be broken or damaged in some way by the Player
 */
public interface Breakable 
{
	/**
	 * Describes breaking or damaging an object by the Player
	 * 
	 * @param player		the Player object
	 */
	public void breakItem(Player player);
	
	/**
	 * Returns the message describing the result of breaking the object
	 * 
	 * @return		message to display to Player
	 */
	public String getBreakMessage();
	
	/**
	 * Updates whether the object is currently broken
	 * 
	 * @param value			true if broken, otherwise false
	 */
	public void setIsBroken(Boolean value);
	
	/**
	 * Checks whether the object is currently broken
	 * 
	 * @return		true if broken, otherwise false
	 */
	public Boolean getIsBroken();
}
