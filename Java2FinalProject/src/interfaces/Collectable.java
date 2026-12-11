package interfaces;

import game.GameplayException;
import objects.*;
import rooms.Room;

/**
 * Collectable Interface, indicates whether an object can be collected. This is different than taken
 * and will be used for gathering items (i.e., Tonic from the CookingPot)
 */
public interface Collectable 
{
	/**
	 * Indicates that the Player can collect 
	 * 6.3 Use and creation of a custom exception
	 * 
	 * @param player				the current Player
	 * @param item					the object trying to be collected
	 * @return						true if canCollect, else false
	 * @throws GameplayException 	error message if can't be collected
	 */
	public void canCollect(Player player, InteractableObject item) throws GameplayException;
	
	/**
	 * Message presented to player when attempting to collect object 
	 * 
	 * @param item
	 * @return
	 */
	public String getCollectMessage(InteractableObject item);
}
