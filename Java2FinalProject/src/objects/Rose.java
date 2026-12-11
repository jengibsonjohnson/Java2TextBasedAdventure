package objects;

import game.*;
import rooms.*;
import interfaces.*;
import enums.*;


public class Rose extends Ingredient
{
	private String resultMessage = null;
	
	public Rose() 
	{
		super("ROSE", """
				
				A deep red rose holding onto the last of its color before the cold arrives. A few 
				outer petals look slightly curled at the edges, but the core is still rich and intact.
				""");
	}

	@Override
	public Boolean useItem(Player player, Room currentRoom, InteractableObject targetItem) 
	{
		resultMessage = null;
		
		if (currentRoom instanceof Kitchen k)
		{
			if (targetItem instanceof CookingPot p)
			{
				p.addIngredient(this, currentRoom, player);
				resultMessage = p.getResultMessage();
				return true;
			}
		}
		
		return false;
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
