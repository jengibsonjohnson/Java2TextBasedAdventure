package objects;

import game.*;
import rooms.*;
import interfaces.*;
import enums.*;


public class Lily extends Ingredient
{
	private String resultMessage = null;

	public Lily() 
	{
		super("LILY", """
				
				A pale white lily lingering past its prime as the air turns crisp. Its petals are 
				cool to the touch and soft on your fingers.			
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
	public void take() 
	{
		// No special actions
	}
}
