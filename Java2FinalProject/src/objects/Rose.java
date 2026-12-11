package objects;

import game.*;
import rooms.*;
import interfaces.*;
import enums.*;

/**
 * Rose ingredient used in Nell's tonic recipe. It can be carried, examined, and added to the cooking pot as part of the brewing process.
 */
public class Rose extends Ingredient
{
	private String resultMessage = null;
	private Boolean wasIngredientAdded;
	
	/**
	 * Default constructor
	 */
	public Rose() 
	{
		super("ROSE", """
				
				A deep red rose holding onto the last of its color before the cold arrives. A few 
				outer petals look slightly curled at the edges, but the core is still rich and intact.
				""");
	}
	
	/**
	 * Attempts to use the rose on a target object.
	 *
	 * @param player 		the Player performing the action
	 * @param currentRoom 	the Player's current room
	 * @param targetItem 	the object being targeted
	 * @return 				true if the rose was successfully added to the cooking pot; otherwise false
	 */
	@Override
	public Boolean useItem(Player player, Room currentRoom, InteractableObject targetItem) 
	{
		resultMessage = null;
				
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

	@Override
	public String getUseMessage(Room playerCurrentRoom) 
	{
		return resultMessage;
	}

	@Override
	public void drop() 
	{
		// No special action
	}

	@Override
	public void take() 
	{
		// No special action
	}

}
