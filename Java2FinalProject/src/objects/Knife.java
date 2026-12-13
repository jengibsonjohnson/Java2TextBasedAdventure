package objects;

import interfaces.Droppable;
import interfaces.Takeable;
import rooms.Room;

public class Knife extends InteractableObject implements Takeable, Droppable
{

	public Knife() {
		super(objectName, objectDescription);
		// TODO Auto-generated constructor stub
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
