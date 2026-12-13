package objects;

import interfaces.Droppable;
import interfaces.Takeable;
import rooms.Kitchen;
import rooms.Room;

/**
 * Class for Sage, an InteractableObject. This item has no usable properties for the Player.
 */
public class Sage extends InteractableObject implements Takeable, Droppable
{
	public Sage() {
		super("SAGE","""
				
				A bundle of late-season sage with silvery-green leaves toughened by the 
				approaching cold. Crushing a leaf releases a sharp, earthy scent.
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
			k.setHasTakenSage(false);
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
			k.setHasTakenSage(true);
		}
	}
}
