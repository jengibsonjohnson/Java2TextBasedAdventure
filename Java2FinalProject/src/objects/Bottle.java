package objects;

import interfaces.*;
import rooms.*;

public class Bottle extends InteractableObject implements Takeable, Droppable, Usable
{
	String resultMessage = null;

	public Bottle() 
	{
		super("BOTTLE", """
				An empty glass bottle stands by itself. Unlike much of the pantry, it appears 
				recently cleaned.
				""");
	}

	@Override
	public Boolean useItem(Room currentRoom, InteractableObject item) 
	{
		resultMessage = null;

		//TODO

		return null;
	}

	@Override
	public String useMessage(Room playerCurrentRoom) 
	{
		return resultMessage;
	}

	@Override
	public void drop() 
	{
		// No special action
	}

	@Override
	public void take() 
	{
		// No special action
	}

}
