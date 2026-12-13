package objects;

import interfaces.*;
import rooms.*;

/**
 * Class for the Key InteractableObject. This Key can be used to open Nell's Door (Workshop)
 */
public class Key extends InteractableObject implements Takeable, Droppable, Reusable, Usable
{
	// Message describing the result of using the KEY
	private String resultMessage;

	/**
	 * Default Constructor
	 */
	public Key() 
	{
		super("KEY", """

				For a moment, you're carried back to calmer days. You remember seeing Nell absent-
				mindedly twirl this very KEY around her finger while she worked. She always kept
				it close whenever she disappeared into her workshop.

				There can be little doubt what it unlocks.
				""");
	}

	/**
	 * Action when the Player attempts to use the item
	 * 
	 * @param player			the Player
	 * @param currentRoom		the Player's current Room
	 * @param targetItem		the object the player is trying to use the key on
	 * @return 					true if usage was successful, otherwise false
	 */
	@Override
	public Boolean useItem(Player player, Room currentRoom, InteractableObject targetItem) 
	{
		resultMessage = null;

		// Check if any of the parameters are null
		if (targetItem == null || currentRoom == null || player == null)
		{
			return false;
		}

		if (currentRoom instanceof NellsRoom)
		{
			if (targetItem instanceof NellsDoor)
			{
				NellsDoor door = (NellsDoor) targetItem;

				door.unlock(this);

				resultMessage = door.getOpenMessage();

				return true;
			}
		}

		return false;
	}

	/**
	 * Gets the use message for display
	 * 
	 * @param playerCurrentRoom		the Player's current room
	 * @return						the String to display to the Player
	 */
	@Override
	public String getUseMessage(Room playerCurrentRoom) 
	{
		return resultMessage;
	}

	/**
	 * Special action that happens when item is dropped
	 */
	@Override
	public void drop(Room currentRoom) 
	{
		// No special action
	}

	/**
	 * Special action that happens when the item is picked up
	 */
	@Override
	public void take(Room currentRoom) 
	{
		// No special action
	}
}
