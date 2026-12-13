package objects;

import interfaces.Droppable;
import interfaces.Takeable;
import rooms.Room;

public class CuttingBoard extends InteractableObject implements Takeable, Droppable
{

	public CuttingBoard() 
	{
	super("CUTTING BOARD", """

				A thick wooden cutting board marked by countless knife cuts.
				""");
	}

	@Override
	public void drop(Room currentRoom) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void take(Room currentRoom) {
		// TODO Auto-generated method stub
		
	}
}
