package objects;

import interfaces.*;
import rooms.*;

/**
 * Class for the Bottle InteractableObject; Player uses this to gather the Tonic created
 */
public class Bottle extends InteractableObject implements Takeable, Droppable, Usable
{
	String resultMessage = null;

	/**
	 * Default constructor
	 */
	public Bottle() 
	{
		super("BOTTLE", """

				An empty glass bottle stands by itself. Unlike much of the pantry, it appears 
				recently cleaned.
				""");
	}

	/**
	 * Action when the Player attempts to use the item
	 * 
	 * @param player			the Player
	 * @param currentRoom		the Player's current Room
	 * @param targetItem		the object the player is trying to use the bottle on
	 * @return 					true if usage was successful, otherwise false
	 */
	@Override
	public Boolean useItem(Player player, Room currentRoom, InteractableObject targetItem) 
	{
		resultMessage = null;
		
		// Check if any of the parameters are null
		if (player == null || currentRoom == null || targetItem == null)
		{
			return false;
		}
		
		if (targetItem instanceof Tonic t)
		{
			t.collectTonic(player, t, this);
			resultMessage = t.getCollectMessage(t);
			return true;
		}
		else
		{
			return false;
		}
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
	public void drop() 
	{
		// No special action
	}

	/**
	 * Special action that happens when the item is picked up
	 */
	@Override
	public void take() 
	{
		// No special action
	}

}
