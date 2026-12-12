package interfaces;
import rooms.*;
import objects.*;

/**
 * Usable Interface, indicates when an object can be used by the Player
 */
public interface Usable 
{	
	/**
	 * Attempts to use an item.
	 *
	 * @param player 		the player performing the action
	 * @param currentRoom 	the player's current room
	 * @param targetItem 	the target object
	 * @return 				true if successful
	 */
	public Boolean useItem(Player player, Room currentRoom, InteractableObject targetItem);
	
	/**
	 * Message presented to player when attempting to use object 
	 * 
	 * @param playerCurrentRoom			the player's current room
	 * @return							the message to display to the user on usage
	 */
	public String getUseMessage(Room playerCurrentRoom);
}
