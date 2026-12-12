package objects;

import interfaces.Droppable;
import interfaces.Takeable;

/**
 * Daisy InteractableObject
 */
public class Daisy extends InteractableObject implements Takeable, Droppable
{
	/**
	 * Default constructor
	 */
	public Daisy() 
	{
		super("DAISY","""
				
				A handful of daisies with elongated white petals and a butter-yellow center. Where
				on earth did Nell find these in late autumn?
				""");
	}

	/**
	 * Special action when the item is dropped
	 */
	@Override
	public void drop() 
	{
		// No special actions
	}

	/**
	 * Special action when the item is picked up
	 */
	@Override
	public void take() 
	{
		// No special actions
	}
}