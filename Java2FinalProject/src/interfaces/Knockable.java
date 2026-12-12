package interfaces;

import objects.*;

/**
 * Knockable Interface, indicates that an object can be knocked on
 */
public interface Knockable 
{
	/**
	 * The action of knocking
	 * 
	 * @param player		the current Player
	 */
	public void knock(Player player);
	
	/**
	 * The message displayed at the time the Player knocks
	 * 
	 * @return		the message to display to the Player
	 */
	public String getKnockMessage();
}
