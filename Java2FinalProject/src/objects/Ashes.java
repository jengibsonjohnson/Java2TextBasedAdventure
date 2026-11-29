package objects;

import game.*;
import rooms.*;
import interfaces.*;
import enums.*;


public class Ashes extends InteractableObject implements Takeable, Droppable, Usable
{

	private String resultMessage = null;
	
	public Ashes(String objectName, String objectDescription) 
	{
		super(objectName, objectDescription);
		// TODO Auto-generated constructor stub
	}

	@Override
	public Boolean useItem(Room currentRoom, InteractableObject item) 
	{
		resultMessage = null;
		
		return false;
	}

	@Override
	public String useMessage(Room playerCurrentRoom) 
	{
		return resultMessage;
	}

	@Override
	public void drop() 
	{
		// No special actions
	}

	@Override
	public String dropMessage() 
	{
		return "ASHES removed from your inventory.";
	}

	@Override
	public void take() 
	{
		// No special actions
	}

	@Override
	public String pickupMessage() 
	{
		return "ASHES added to your inventory.";
	}

}
