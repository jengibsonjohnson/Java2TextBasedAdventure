package objects;

import rooms.*;

/**
 * Class for Lily InteractableObject. This is an ingredient in the Tonic.
 */
public class Lily extends Ingredient
{
	private String resultMessage = null;
	private Boolean wasIngredientAdded;

	/**
	 * Default constructor
	 */
	public Lily() 
	{
		super("LILY", """
				
				A pale white lily lingering past its prime as the air turns crisp. Its petals are 
				cool to the touch and soft on your fingers.			
				""");
	}
	
	/**
	 * Attempts to use the lily on a target object.
	 *
	 * @param player 		the Player performing the action
	 * @param currentRoom 	the Player's current room
	 * @param targetItem 	the object being targeted
	 * @return 				true if the lily was successfully added to the cooking pot; otherwise false
	 */
	@Override
	public Boolean useItem(Player player, Room currentRoom, InteractableObject targetItem) 
	{
		resultMessage = null;
		
		// If the Player in the kitchen
		if (currentRoom instanceof Kitchen k)
		{
			// And the target item is the cooking pot, add the ingredient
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
	 * Gets the usage message to display to the Player
	 * 
	 * @return			the message to display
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
			k.setHasTakenLily(false);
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
			k.setHasTakenLily(true);
		}
	}
}
