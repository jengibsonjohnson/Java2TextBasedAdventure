package objects;

import game.*;
import rooms.*;
import interfaces.*;
import enums.*;

/**
 * Class for ASHES, created by combining KINDLING and FIREWOOD in HEARTH
 */
public class Ashes extends Ingredient
{
	// Message describing the result of using the ASHES
	private String resultMessage = null;
	private Boolean wasIngredientAdded;

	/**
	 * Default constructor
	 */
	public Ashes() 
	{
		super("ASHES", """

				The powdery remains of burned wood. It is now cool and gray and coats your fingers.	
					""");
	}

	/**
	 * Attempts to use the ashes on a target object.
	 *
	 * @param player 		the Player performing the action
	 * @param currentRoom 	the Player's current room
	 * @param targetItem 	the object being targeted
	 * @return 				true if the ashes was successfully added to the cooking pot; otherwise false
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

		if (currentRoom instanceof Kitchen k)
		{
			if (targetItem instanceof CookingPot p)
			{
				wasIngredientAdded = p.addIngredient(this, currentRoom, player);
				resultMessage = p.getResultMessage();
				return wasIngredientAdded;
			}
		}

		return false;
	}

	/**
	 * Get the result of the most recent use action
	 * 
	 * @param playerCurrentRoom			the Player's current room
	 * @return							the result message to display
	 */
	@Override
	public String getUseMessage(Room playerCurrentRoom) 
	{
		return resultMessage;
	}

	/**
	 * No special behavior when dropped
	 */
	@Override
	public void drop(Room currentRoom) 
	{
		// No special actions
	}

	/**
	 * No special behavior when taken
	 */
	@Override
	public void take(Room currentRoom) 
	{
		// No special actions
	}
}
