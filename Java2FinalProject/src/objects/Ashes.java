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
	 * Only valid use action is to add the ASHES to the COOKING POT
	 */
	@Override
	public Boolean useItem(Player player, Room currentRoom, InteractableObject targetItem) 
	{
		resultMessage = null;

		if (currentRoom instanceof Kitchen k)
		{
			if (targetItem instanceof CookingPot p)
			{
				p.addIngredient(this, currentRoom, player);
				resultMessage = p.getResultMessage();
				return true;
			}
		}

		return false;
	}

	/**
	 * Get the result of the most recent use action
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
	public void drop() 
	{
		// No special actions
	}

	/**
	 * No special behavior when taken
	 */
	@Override
	public void take() 
	{
		// No special actions
	}
}
