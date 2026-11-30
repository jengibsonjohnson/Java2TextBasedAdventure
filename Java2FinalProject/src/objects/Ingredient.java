package objects;

import interfaces.Brewable;
import interfaces.Droppable;
import interfaces.Takeable;
import interfaces.Usable;
import rooms.Room;

public abstract class Ingredient extends InteractableObject implements Brewable, Usable, Takeable, Droppable
{
	public Ingredient(String name, String description)
	{
		super(name, description);
	}
}
