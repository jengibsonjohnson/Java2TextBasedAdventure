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
	public Boolean useItem(Player player, Room currentRoom, InteractableObject targetItem) 
	{
		resultMessage = null;

		if (targetItem instanceof Tonic t)
		{
			t.collectTonic(player, t, this);
			resultMessage = t.getCollectMessage(t);
			return true;
		}
		else
		{
			return false;
		}
	}

	@Override
	public String getUseMessage(Room playerCurrentRoom) 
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
