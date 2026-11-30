package objects;

import interfaces.*;
import rooms.*;

/**
 * 
 */
public class Tonic extends InteractableObject implements Collectable
{
	private String resultMessage = null;
	
	/**
	 * Default constructor 
	 */
	public Tonic() 
	{
		super("TONIC", """
				The tonic's luminous blue liquid catches your eye immediately. It shimmers gently, 
				casting a faint glow that seems almost alive.
				""");
	}
	
	/**
	 * Determine whether the Player can collect the tonic from the pot after creation
	 * @param player
	 * @param tonic
	 * @return
	 */
	public Boolean canCollect(Player player, InteractableObject item)
	{
		resultMessage = null;
		InteractableObject requiredBottle;
		
		requiredBottle = player.searchInventory("BOTTLE");
		
		// If the PLayer does not have a bottle, then do not let them collect the tonic from the pot
		if (requiredBottle == null)
		{
			resultMessage = "You have nothing suitable to store the tonic in.";
			return false;
		}
		else 
		{
			player.removeItem(requiredBottle);
			player.addItem(item);
			resultMessage = "You carefully fill the bottle with the shimmering blue tonic.";
			return true;
		}
	}

	@Override
	public String collectMessage(InteractableObject item) 
	{
		return resultMessage;
	}

}
