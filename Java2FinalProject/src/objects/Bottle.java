package objects;

import game.ItemFinder;
import interfaces.*;
import rooms.Pantry;
import rooms.Room;

/**
 * Class for the Bottle InteractableObject; Player uses this to gather the Tonic created
 */
public class Bottle extends InteractableObject implements Takeable, Droppable, Usable
{
	private String resultMessage = null;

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
		
		// If the player is trying to collect the Tonic
		if (targetItem instanceof Tonic t)
		{
			t.collectTonic(player, t, this, currentRoom);
			resultMessage = t.getCollectMessage(t);
			
			// Set the Cooking Pot flag that the Tonic has been collected so that the description can reflect it's been collected
			ItemFinder<CookingPot> potFinder = new ItemFinder<>(CookingPot.class);
			CookingPot pot = potFinder.findFirstIn(currentRoom.getInventory()).orElse(null);
			
			// Set that the Tonic is collected
			if (pot instanceof CookingPot p)
			{
				p.setIsCollected(true);
			}
			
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
	 * Drops the item from player's inventory. This is for if the Player has dropped the bottle in the 
	 * Pantry after picking them up and so the description will still reflect that the bottle exist in the room
	 * 
	 * @param currentRoom		the Player's current room
	 */
	@Override
	public void drop(Room currentRoom) 
	{
		if (currentRoom instanceof Pantry p)
		{
			p.setHasTakenBottle(false);
		}
	}

	/**
	 * When Bottle is taken from the Pantry, flag it on the Pantry room object
	 * 
	 * @param currentRoom		the Player's current room
	 */
	@Override
	public void take(Room currentRoom) 
	{
		if (currentRoom instanceof Pantry p)
		{
			p.setHasTakenBottle(true);
			
			// Set a new description
			this.setDescription("""
					
					An empty glass bottle.
					""");
		}
	}

}
