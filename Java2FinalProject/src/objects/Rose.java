package objects;
import rooms.*;

/**
 * Rose ingredient used in Nell's Tonic recipe. It can be carried, examined, and added to the cooking pot as part of the brewing process.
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

		// Check if any of the parameters are null
		if (targetItem == null || currentRoom == null || player == null)
		{
			return false;
		}

		// If the player is currently in the kitchen
		if (currentRoom instanceof Kitchen k)
		{
			// And targeting the cooking pot, add the ingredient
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
	 * Drop the object from the Player inventory
	 * 
	 * @param currentRoom		the Player's current room
	 */
	@Override
	public void drop(Room currentRoom) 
	{
		if (currentRoom instanceof Kitchen k)
		{
			k.setHasTakenRose(false);
		}
	}
	
	/**
	 * Add the object to the Player inventory
	 * 
	 * @param currentRoom		the Player's current room
	 */
	@Override
	public void take(Room currentRoom) 
	{
		if (currentRoom instanceof Kitchen k)
		{
			k.setHasTakenRose(true);
		}
	}

}
