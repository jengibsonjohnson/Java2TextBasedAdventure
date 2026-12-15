package objects;

import interfaces.Droppable;
import interfaces.Takeable;
import rooms.Kitchen;
import rooms.Room;

/**
 * Class for the Cutting Board InteractableObject. This item can be picked up and dropped, but not used.
 */
public class CuttingBoard extends InteractableObject implements Takeable, Droppable
{
	/**
	 * Default Constructor
	 */
	public CuttingBoard() 
	{

		super("CUTTING BOARD", """

				A thick wooden cutting board marked by countless knife cuts.
				""");
	}

	/**
	 * Special action when the Player drops this item
	 * 
	 * @param currentRoom		the Player's current room
	 */
	@Override
	public void drop(Room currentRoom) 
	{
		// If the Player is in the kitchen, update the flag so the room description is accurate
		if (currentRoom instanceof Kitchen k)
		{
			k.setHasTakenCuttingBoard(false);
		}	
	}

	/**
	 * Special action when the Player picks up this item
	 * 
	 * @param currentRoom		the Player's current room
	 */
	@Override
	public void take(Room currentRoom) 
	{
		// If the Player is in the kitchen, update the flag so the room description is accurate
		if (currentRoom instanceof Kitchen k)
		{
			k.setHasTakenCuttingBoard(true);
		}
	}
}
