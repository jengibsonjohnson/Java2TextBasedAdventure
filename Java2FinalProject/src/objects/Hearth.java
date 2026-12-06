package objects;

import interfaces.*;
import rooms.*;

/**
 * Class for Hearth InteractableObejct
 */
public class Hearth extends InteractableObject
{
	private Boolean fireLit = false;
	private Boolean woodAdded = false;
	private Boolean ashesCreated = false;

	/**
	 * Default constructor
	 */
	public Hearth()
	{
		super("HEARTH", """
				
				The stone hearth is cold and dark. Freshly swept and free of ashes, it looks as though 
				it hasn't been used recently.	
				""");
	}

	/**
	 * Get flag that the fire was lit
	 * @return
	 */
	public Boolean getFireLit()
	{
		return fireLit;
	}

	/**
	 * Get flag that wood was added to fire
	 * @return
	 */
	public Boolean getWoodAdded()
	{
		return woodAdded;
	}

	/**
	 * Get the flag that ashes were created
	 * @return
	 */
	public Boolean getAshesCreated()
	{
		return ashesCreated;
	}

	/**
	 * Set flag that the fire was lit
	 * @param fireLit
	 */
	public void setFireLit(Boolean fireLit)
	{
		this.fireLit = fireLit;
	}

	/**
	 * Set flag that wood was added to fire
	 * @param woodAdded
	 */
	public void setWoodAdded(Boolean woodAdded)
	{
		this.woodAdded = woodAdded;
	}

	/**
	 * Set the flag that ashes were created
	 * @param ashesCreated
	 */
	public void setAshesCreated(Boolean ashesCreated)
	{
		this.ashesCreated = ashesCreated;
	}

	/**
	 * Creates ashes in the room the player is in
	 * @param room
	 */
	public void createAshes(Room room)
	{
		Ashes ashes = new Ashes();
		room.addItem(ashes);
	}
}
