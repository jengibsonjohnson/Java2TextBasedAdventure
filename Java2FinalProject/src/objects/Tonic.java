package objects;
import game.*;
import interfaces.*;
import rooms.*;

/**
 * Tonic class that is collectable and drinkable by the Player or Nell.
 */
public class Tonic extends InteractableObject implements Collectable, Drinkable
{
	private String resultMessage = null;
	private Boolean isCollected;

	/**
	 * Default constructor 
	 */
	public Tonic() 
	{
		super("TONIC", """
				
				The TONIC's luminous blue liquid shimmers gently, casting a faint glow that seems 
				almost alive. You need to collect it somehow.
				""");
		
		this.isCollected = false;
	}

	/**
	 * Determine whether the Player can collect the Tonic from the pot after Tonic creation
	 * 6.3 Use and creation of a custom exception
	 * 
	 * @param player	the Player
	 * @param item		the Tonic object being collected
	 */
	public void canCollect(Player player, InteractableObject item, Room currentRoom) throws GameplayException
	{
		// Verify parameters are present before continuing
		if (player == null || item == null || currentRoom == null)
		{
			return;
		}
		
		resultMessage = null;
		InteractableObject requiredBottle;
		InteractableObject tonic = item;

		// Search player inventory for the empty bottle
		requiredBottle = player.searchInventory("BOTTLE");

		// If the PLayer does not have a bottle, then do not let them collect the tonic from the pot
		if (requiredBottle == null)
		{
			throw new GameplayException("""
					
					You have nothing suitable to store the TONIC in.
					""");
		}

		// If they have the bottle, collect the tonic
		collectTonic(player, tonic, requiredBottle, currentRoom);
		
		// Update the item description once its been collected
		this.setDescription("""
				
				The TONIC's luminous blue liquid shimmers gently, casting a faint glow that seems 
				almost alive.
				""");
		
		// Set the Cooking Pot flag that the Tonic has been collected so that the description can reflect it's been collected
		ItemFinder<CookingPot> potFinder = new ItemFinder<>(CookingPot.class);
		CookingPot pot = potFinder.findFirstIn(currentRoom.getInventory()).orElse(null);
		
		if (pot instanceof CookingPot p)
		{
			p.setIsCollected(true);
		}
	}

	/**
	 * Get the isCollected value for the Tonic.
	 * 
	 * @return		Boolean for isCollected
	 */
	public Boolean getIsCollected()
	{
		return isCollected;
	}

	/**
	 * Set the isCollected value for the Tonic
	 * 
	 * @param value		the Boolean value for if the Tonic was collected
	 */
	public void setIsCollected(Boolean value)
	{
		this.isCollected = value;
	}

	/**
	 * Method to collect tonic. This method will be shared.
	 * 
	 * @param player			the Player
	 * @param tonic				the Tonic trying to be collected
	 * @param requiredBottle	the required item to successfully collect the Tonic
	 */
	public void collectTonic(Player player, InteractableObject tonic, InteractableObject requiredBottle, Room currentRoom)
	{
		// Verify all parameters are present
		if (player == null || tonic == null || requiredBottle == null || currentRoom == null)
		{
			return;
		}
		
		player.removeItem(requiredBottle);
		player.addItem(tonic);
		player.setHasCreatedTonic(true);
		resultMessage = """
				
				You carefully fill the bottle with the shimmering blue TONIC.
				""";
		
		setIsCollected(true);
	}

	/**
	 * Passing back the message when the Tonic is collected
	 * 
	 * @param		the item the Player is trying to collect
	 * @return 		the message to display to the Player
	 */
	@Override
	public String getCollectMessage(InteractableObject item) 
	{
		return resultMessage;
	}


	/**
	 * The drink "effect" of the Tonic when the player drinks it, effectively restarting the game
	 * 
	 * @param player 			current Player
	 * @param currentRoom		Player's current room
	 */
	@Override
	public Boolean getDrinkEffect(Player player, Room currentRoom) 
	{
		System.out.println("""
				
				You drink the TONIC.

				The world fades away...

				...

				You open your eyes.	
				
				This feels familiar.
				
				...
				
				""");

		return true;
	}
}
