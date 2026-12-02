package interfaces;

import objects.*;

/**
 * Knockable Interface, indicates that an object can be knocked 
 */
public interface Knockable 
{
	/**
	 * The action of knocking
	 * @param player
	 */
	public void knock(Player player);
	
	/**
	 * Returning the message at the time the Player knocks
	 * @return
	 */
	public String getKnockMessage();
}
