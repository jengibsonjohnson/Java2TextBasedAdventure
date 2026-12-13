package objects;

import interfaces.Breakable;
import interfaces.Droppable;
import interfaces.Reusable;
import interfaces.Takeable;
import interfaces.Usable;
import rooms.Courtyard;
import rooms.Room;

/**
 * Class for the Axe which can be used on Breakable objects. It can be taken, dropped, and reused.
 */
public class Axe extends InteractableObject implements Takeable, Droppable, Usable, Reusable
{
	private String resultMessage;
	
	/**
	 * Default constructor
	 */
	public Axe()
	{
		super("AXE","""
				
				The axe feels natural in your hands, balanced and familiar. The edge bears fresh marks 
				from recent use.
				""");
	}

	/**
	 * Special actions on dropping the Axe from Player inventory. This is so the description can
	 * be modified if needed.
	 * 
	 * @param currentRoom			the Player's current room
	 */
	@Override
	public void drop(Room currentRoom) 
	{
		if (currentRoom instanceof Courtyard c)
		{
			c.setHasTakenAxe(false);
		}
	}

	/**
	 * Special actions on taking the axe. If the Player picks up the Axe, update the flag on 
	 * the Courtyard object. This is so the description can be modified if needed.
	 * 
	 * @param currentRoom			the Player's current room
	 */
	@Override
	public void take(Room currentRoom) 
	{
		if (currentRoom instanceof Courtyard c)
		{
			c.setHasTakenAxe(true);
		}
	}

	/**
	 * Use the Axe on another item if that item is Breakable
	 * 
	 * @param player		the current Player
	 * @param currentRoom	the current Room
	 * @param targetItem	what item the Player is trying to use the Axe on
	 * @return 				true if Axe was used to destroy item, otherwise false
	 */
	@Override
	public Boolean useItem(Player player, Room currentRoom, InteractableObject targetItem) 
	{
		resultMessage = null;
		
		// Check if any of the parameters are null
		if (player == null || currentRoom == null || targetItem == null || targetItem.getName() == null)
		{
			return false;
		}
		
		if (targetItem instanceof Breakable b)
		{
			// Break the item, use the object's break message for display
			b.breakItem(player);
			resultMessage = b.getBreakMessage();
			
			// Remove the item from either the Player or the Current Room Inventory
			player.removeItem(targetItem);
			currentRoom.removeItem(targetItem);
			
			return true;
		}
		
		resultMessage = "\nUsing the AXE on " + targetItem.getName().toUpperCase() + " has no effect.\n";
		
		return false;
	}

	/**
	 * Get the message for using the Axe
	 * 
	 * @return	the message to display to the Player
	 */
	@Override
	public String getUseMessage(Room playerCurrentRoom) 
	{
		return resultMessage;
	}
	
}
