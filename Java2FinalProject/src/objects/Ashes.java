package objects;

import game.ItemFinder;
import rooms.*;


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

		// If the player is in the kitchen, targeting the cooking pot, add ingredient 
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
	 * Special action when the Ashes are dropped
	 * 
	 * @param currentRoom		the Player's current room
	 */
	@Override
	public void drop(Room currentRoom) 
	{
		// If the player is in the Kitchen
		if (currentRoom instanceof Kitchen k)
		{
			// Find the Hearth object in the Kitchen using generic ItemFinder class
			ItemFinder<Hearth> hearthFinder = new ItemFinder<>(Hearth.class);
			Hearth hearth = hearthFinder.findFirstIn(k.getInventory()).orElse(null);
			
			// Set the new description
			hearth.setDescription("""
					
					The fire has burned low, leaving a bed of gray ASHES streaked with faint 
					orange embers that still radiate heat.
					""");
		}
	}

	/**
	 * Special action when the ashes are picked up
	 * 
	 * @param currentRoom		the Player's current room
	 */
	@Override
	public void take(Room currentRoom) 
	{
		/// If the Player is in the kitchen
		if (currentRoom instanceof Kitchen k)
		{
			// Find the Hearth object in the Kitchen using generic ItemFinder class
			ItemFinder<Hearth> hearthFinder = new ItemFinder<>(Hearth.class);
			Hearth hearth = hearthFinder.findFirstIn(k.getInventory()).orElse(null);
			
			// Set the new description
			hearth.setDescription("""
					
					The fire has burned low, leaving orange embers that still radiate heat.
					""");
		}
	}
}
