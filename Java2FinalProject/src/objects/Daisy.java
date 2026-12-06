package objects;

import interfaces.Droppable;
import interfaces.Takeable;

public class Daisy extends InteractableObject implements Takeable, Droppable
{
	public Daisy() 
	{
		super("DAISY","""
				
				A handful of daisies with elongated white petals and a butter-yellow center. Where
				on earth did Nell find these in late autumn?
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