package interfaces;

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
	 * @param player
	 * @param item
	 * @return
	 */
	public Boolean canCollect(Player player, InteractableObject item);
	
	/** 
	 * Message presented to player when attempting to collect object 
	 */
	public String collectMessage(InteractableObject item);
}
