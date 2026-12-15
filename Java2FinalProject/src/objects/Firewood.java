package objects;

import rooms.*;
import interfaces.*;

/**
 * Class for Firewood. The Player can use this to start a fire in the Kitchen Hearth
 */
public class Firewood extends InteractableObject implements Takeable, Droppable, Usable
{
	private String resultMessage = "";

	/**
	 * Default Constructor
	 */
	public Firewood()
	{
		super("FIREWOOD", """

				The logs have been split cleanly and stacked with care. Fresh snow dusts the top of 
				the pile, but not enough to conceal how recently the work was done. Somehow, you know 
				you were the one who cut them. The certainty is unsettling, as you remember none of it.
				""");
	}

	/**
	 * Action when the Player attempts to use the item
	 * 
	 * @param player			the Player
	 * @param currentRoom		the Player's current Room
	 * @param targetItem		the object the player is trying to use the firewood on
	 * @return 					true if usage was successful, otherwise false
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

		// If the player in in the kitchen
		if (currentRoom instanceof Kitchen k)
		{
			// Player can only set a fire in the hearth
			if (targetItem instanceof Hearth h)
			{
				// If KINDLING has been used, but WOOD hasn't been added
				if (h.getFireLit() && !h.getWoodAdded())
				{
					resultMessage = """

							You lay the FIREWOOD into the HEARTH onto the glowing KINDLING. After some
							cracking and popping, the flames catch and roar to life, filling the kitchen
							with welcome warmth. A bed of ASHES begins to form.
							""";
					h.setWoodAdded(true);
					h.setAshesCreated(true);
					h.setDescription("""

							The fire has burned low, leaving a bed of gray ASHES streaked with faint 
							orange embers that still radiate heat.
							""");
					player.setHasStartedFire(true);

					// Create ashes and add them to the room
					h.createAshes(currentRoom);

					return true;
				}
				// If KINDLING has NOT been added, and WOOD has not been added
				else if (!h.getFireLit() && !h.getWoodAdded())
				{
					resultMessage = """

							You set the heavy logs in the cold HEARTH, but they are far too thick to
							catch on their own. You will need something smaller, like KINDLING, to get
							a fire started here.
							""";
					h.setWoodAdded(true);
					h.setDescription("""

							The stone HEARTH is cold and dark. Freshly swept and free of soot, it looks as 
							though it hasn't been used recently. Your stack of FIREWOOD is ready to be lit.
							""");
					return true;
				}
				else 
				{
					resultMessage = """

							The fire in the HEARTH is already burning strong, you do not need more
							FIREWOOD now.
							""";
					return false;
				}
			}
			else
			{
				return false;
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
	 * Special actions on dropping the Firewood from Player inventory. This is so the description 
	 * can be modified if needed.
	 * 
	 * @param currentRoom			the Player's current room
	 */
	@Override
	public void drop(Room currentRoom) 
	{
		if (currentRoom instanceof Courtyard c)
		{
			c.setHasTakenFirewood(false);
		}
	}

	/**
	 * Special actions on taking the firewood. If the Player picks up the Firewood, update the
	 * flag on the Courtyard object. This is so the description can be modified if needed.
	 * 
	 * @param currentRoom			the Player's current room
	 */
	@Override
	public void take(Room currentRoom) 
	{
		if (currentRoom instanceof Courtyard c)
		{
			c.setHasTakenFirewood(true);
		}
	}
}
