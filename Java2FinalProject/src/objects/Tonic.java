package objects;

import interfaces.*;
import rooms.*;

/**
 * Tonic class that is collectable and drinkable by the Player
 */
public class Tonic extends InteractableObject implements Collectable, Drinkable
{
	// Variables
	private String resultMessage = null;
	private Boolean isCollected;

	/**
	 * Default constructor 
	 */
	public Tonic() 
	{
		super("TONIC", """
				The tonic's luminous blue liquid catches your eye immediately. It shimmers gently, 
				casting a faint glow that seems almost alive.
				""");
		this.isCollected = false;
	}

	/**
	 * Determine whether the Player can collect the tonic from the pot after creation
	 * @param player	the Player
	 * @param tonic		the Tonic object being collected
	 * @return			Boolean for whether the collection was successful
	 */
	public Boolean canCollect(Player player, InteractableObject item)
	{
		resultMessage = null;
		InteractableObject requiredBottle;
		InteractableObject tonic = item;

		// Search player inventory for the empty bottle
		requiredBottle = player.searchInventory("BOTTLE");

		// If the PLayer does not have a bottle, then do not let them collect the tonic from the pot
		if (requiredBottle == null)
		{
			resultMessage = """
					You have nothing suitable to store the tonic in.
					""";
			return false;
		}
		else 
		{
			// If they have the bottle, collect the tonic
			collectTonic(player, tonic, requiredBottle);
			setIsCollected(true);
			return true;
		}
	}
	
	/**
	 * Get the isCollected value for the Tonic
	 * @return		Boolean for isCollected
	 */
	public Boolean getIsCollected()
	{
		return isCollected;
	}

	/**
	 * Set the isCollected value for the Tonic
	 * @param value		the Boolean value for if the Tonic was collected
	 */
	public void setIsCollected(Boolean value)
	{
		this.isCollected = value;
	}
	
	/**
	 * Method to collect tonic. This method will be shared.
	 * @param player			the Player
	 * @param tonic				the Tonic trying to be collected
	 * @param requiredBottle	the required item to successfully collect the Tonic
	 */
	public void collectTonic(Player player, InteractableObject tonic, InteractableObject requiredBottle)
	{
		player.removeItem(requiredBottle);
		player.addItem(tonic);
		resultMessage = """
				You carefully fill the bottle with the shimmering blue tonic.
				""";
	}

	/**
	 * Passing back the message when the Tonic is collected
	 */
	@Override
	public String collectMessage(InteractableObject item) 
	{
		return resultMessage;
	}


	/**
	 * The drink "effect" of the tonic
	 */
	@Override
	public Boolean drinkEffect(Player player, Room currentRoom) 
	{
		System.out.println("""
				You drink the tonic.

				The world fades away.

				...

				You open your eyes.	Somehow, this feels familiar.
				""");

		return true;
	}
}
