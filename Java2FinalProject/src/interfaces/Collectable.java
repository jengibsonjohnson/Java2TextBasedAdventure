package interfaces;
import game.GameplayException;
import objects.*;

/**
 * Collectable Interface, indicates whether an object can be collected. This is different than "Taken" items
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
	 * @throws GameplayException 	error message if can't be collected
	 */
	public void canCollect(Player player, InteractableObject item) throws GameplayException;
	
	/**
	 * Message presented to player when attempting to collect object
	 * @param item		the item trying to be collected
	 * @return			the message to display to the user
	 */
	public String getCollectMessage(InteractableObject item);
}
