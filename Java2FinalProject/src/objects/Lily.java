package objects;

import rooms.*;


public class Lily extends Ingredient
{
	private String resultMessage = null;
	private Boolean wasIngredientAdded;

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
		// No special actions
	}
	
	@Override
	public void take() 
	{
		// No special actions
	}
}
