package objects;

import interfaces.Droppable;
import interfaces.Takeable;
import rooms.Kitchen;
import rooms.Room;

/**
 * Class for the Knife InteractableObject. This item can be picked up and dropped, but not used.
 */
public class Knife extends InteractableObject implements Takeable, Droppable
{

	/**
	 * Default constructor
	 */
	public Knife() 
	{
		super("KNIFE", """

				The blade is clean and sharp, its wooden handle worn smooth.
				""");
	}

	/**
	 * Special action when the Player drops this item
	 * 
	 * @param currentRoom 			the Player's current room
	 */
	@Override
	public void drop(Room currentRoom) 
	{
		// If the Player is in the kitchen, update the flag so the room description is accurate
		if (currentRoom instanceof Kitchen k)
		{
			k.setHasTakenKnife(false);
		}	
	}

	/**
	 * Special action when the Player picks up this item
	 * 
	 * @param currentRoom 			the Player's current room
	 */
	@Override
	public void take(Room currentRoom) 
	{
		// If the Player is in the kitchen, update the flag so the room description is accurate
		if (currentRoom instanceof Kitchen k)
		{
			k.setHasTakenKnife(true);
		}
	}

}
