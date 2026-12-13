package objects;

import interfaces.Droppable;
import interfaces.Takeable;
import rooms.Kitchen;
import rooms.Room;

/**
 * Class for Daisy, an InteractableObject. This item has no usable properties for the Player.
 */
public class Daisy extends InteractableObject implements Takeable, Droppable
{
	/**
	 * Default constructor
	 */
	public Daisy() 
	{
		super("DAISY","""
				
				A handful of daisies with elongated white petals and a butter-yellow center. Where
				on earth did Nell find these in late autumn?
				""");
	}

	/**
	 * Drop the object from the Player inventory
	 * 
	 * @param currentRoom		the Player's current room
	 */
	@Override
	public void drop(Room currentRoom) 
	{
		if (currentRoom instanceof Kitchen k)
		{
			k.setHasTakenDaisy(false);
		}
	}
	
	/**
	 * Add the object to the Player inventory
	 * 
	 * @param currentRoom		the Player's current room
	 */
	@Override
	public void take(Room currentRoom) 
	{
		if (currentRoom instanceof Kitchen k)
		{
			k.setHasTakenDaisy(true);
		}
	}
}