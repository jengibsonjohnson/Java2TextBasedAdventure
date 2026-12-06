package objects;

import interfaces.Droppable;
import interfaces.Takeable;

public class Sage extends InteractableObject implements Takeable, Droppable
{
	public Sage() {
		super("SAGE","""
				
				A bundle of late-season sage with silvery-green leaves toughened by the 
				approaching cold. Crushing a leaf releases a sharp, earthy scent.
				""");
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
