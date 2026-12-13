package objects;

import interfaces.*;
import rooms.*;

/** 
 * Class for Spice Jars, an InteractableObject that can be taken and dropped. Not usable anywhere in this game.
 */
public class SpiceJars extends InteractableObject implements Takeable, Droppable
{

	/**
	 * Default constructor
	 */
	public SpiceJars() 
	{
		super("SPICE JARS", """
				
				Two glass jars sit on the shelf, one filled with dried rosemary and the other with 
				crushed peppercorns. Faded labels cling to their sides.
				""");
	}

	/**
	 * Drops the item from player's inventory. This is for if the Player has dropped the spice jars in the 
	 * Pantry after picking them up and so the description will still reflect that the spice jars exist in the room
	 * 
	 * @param currentRoom		the Player's current room
	 */
	@Override
	public void drop(Room currentRoom) 
	{
		if (currentRoom instanceof Pantry p)
		{
			p.setHasTakenSpiceJars(false);
		}
	}

	/**
	 * When Spice Jars are taken from the Pantry, flag them on the Pantry room object
	 * 
	 * @param currentRoom		the Player's current room
	 */
	@Override
	public void take(Room currentRoom)
	{
		if (currentRoom instanceof Pantry p)
		{
			p.setHasTakenSpiceJars(true);
		}
	}
}
