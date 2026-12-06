package objects;

import game.*;
import rooms.*;
import interfaces.*;
import enums.*;

/**
 * Class for Ashes, created by combining Kindling and Firewood in Hearth
 */
public class Ashes extends Ingredient
{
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

	@Override
	public String useMessage(Room playerCurrentRoom) 
	{
		return resultMessage;
	}

	@Override
	public void drop() 
	{
		// No special actions
	}

	@Override
	public void take() 
	{
		// No special actions
	}
}
