package objects;

import interfaces.*;

/**
 * Abstract base class for ingredients that can be collected and used in brewing recipes.
 * Ingredients can be taken, dropped, and used by the player.
 */
public abstract class Ingredient extends InteractableObject implements Brewable, Usable, Takeable, Droppable
{
	/**
	 * Creates a new ingredient
	 * 
	 * @param name			the name of the ingredient
	 * @param description	the description shown when the ingredient is examined
	 */
	public Ingredient(String name, String description)
	{
		super(name, description);
	}
}
