package objects;

import interfaces.*;
import rooms.*;

/**
 * 
 */
public class Key extends InteractableObject implements Takeable, Droppable, Reusable, Usable
{

	// Message describing the result of using the KEY
	private String resultMessage;

	/**
	 * 
	 */
	public Key() 
	{
		super("KEY", """

				For a moment, you're carried back to calmer days. You remember seeing Nell absent-
				mindedly twirl this very KEY around her finger while she worked. She always kept
				it close whenever she disappeared into her workshop.

				There can be little doubt what it unlocks.
				""");
	}

	/**
	 * 
	 */
	@Override
	public Boolean useItem(Player player, Room currentRoom, InteractableObject targetItem) 
	{
		resultMessage = null;

		if (currentRoom instanceof NellsRoom)
		{
			if (targetItem instanceof NellsDoor)
			{
				NellsDoor door = (NellsDoor) targetItem;

				door.unlock(this);

				resultMessage = door.getOpenMessage();

				return true;
			}
		}
		
		return false;
	}

	/**
	 * Get the result of the most recent use action
	 */
	@Override
	public String getUseMessage(Room playerCurrentRoom) 
	{
		return resultMessage;
	}

	/**
	 * No special behavior when dropped
	 */
	@Override
	public void drop() 
	{
		// No special action
	}

	/**
	 * No special behavior when picked up
	 */
	@Override
	public void take() 
	{
		// No special action
	}

}
