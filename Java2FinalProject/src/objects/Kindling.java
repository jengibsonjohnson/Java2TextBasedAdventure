package objects;

import rooms.*;
import interfaces.*;

/**
 * Class for the Kindling InteractableObject
 */
public class Kindling extends InteractableObject implements Takeable, Droppable, Usable
{
	private String resultMessage = null;
	
	/**
	 * Default constructor
	 */
	public Kindling() 
	{
		super("KINDLING", """
				
				You can use this item to start a small fire.	
				""");
	}

	/**
	 * (Override) Use the item
	 * 1.4 Use of overridden methods and/or constructors
	 * 1.9 Proper use of @Override notation
	 */
	@Override
	public Boolean useItem(Player player, Room currentRoom, InteractableObject targetItem)
	{
		resultMessage = null;
		
		// Check if target item is null
		if (targetItem == null)
		{
			return false;
		}

		// Check if currentRoom is null
		if (currentRoom == null)
		{
			return false;
		}

		// Check that the Player is in the kitchen
		if (currentRoom instanceof Kitchen k)
		{
			// Player can only set a fire in the hearth
			if (targetItem instanceof Hearth h)
			{
				// If KINDLING hasn't been used and FIREWOOD hasn't been added
				if (!h.getFireLit() && !h.getWoodAdded())
				{
					resultMessage = """
							
							After a few tries, you get a spark lit and a small fire starts to glow. Without 
							more fuel, it will surely burn out in a few minutes. You wonder if there is any
							FIREWOOD to feed it.		
							""";
					h.setFireLit(true);
					h.setDescription("""
							
							A small flame crackles among the KINDLING, casting a faint glow across the 
							stone HEARTH. You wonder if there is any FIREWOOD to feed it.
							""");
					return true;
				}
				// If KINDLING hasn't been used but FIREWOOD has been added already
				else if (!h.getFireLit() && h.getWoodAdded())
				{
					resultMessage = """
							
							You lay the KINDLING into the HEARTH onto the FIREWOOD. After some cracking
							and popping, the flames catch and roar to life, filling the kitchen with
							welcome warmth. A bed of ASHES begins to form.			
							""";
					h.setFireLit(true);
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
				else
				{
					resultMessage = """
							
							The fire is already lit in the HEARTH. Without more fuel, it will surely burn out
							in a few minutes. You wonder if you can find some FIREWOOD to feed it.		
							""";
					h.setDescription("""
							
							The HEARTH burns steadily, but its flames will surely go out unless FIREWOOD is
							added soon.
							""");
					return false;
				}
			}
			else 
			{
				return false;
			}
		}
		else
		{
			return false;
		}
	}


	/**
	 * Take the object and put in inventory
	 */
	@Override
	public void take()
	{
		// No special actions
	}

	/**
	 * Drop the object and remove from inventory
	 */
	@Override	
	public void drop()
	{
		// No special actions
	}

	/**
	 * Message presented to player when attempting to use object
	 */
	@Override
	public String getUseMessage(Room playerCurrentRoom) 
	{
		return resultMessage;
	}
}