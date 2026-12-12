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
				
				The stone HEARTH is cold and dark. Freshly swept and free of soot, it looks as though 
				it hasn't been used recently.	
				""");
	}

	/**
	 * Get flag that the fire was lit
	 * @return			true if the fire has been lit, otherwise false
	 */
	public Boolean getFireLit()
	{
		return fireLit;
	}

	/**
	 * Get flag that wood was added to fire
	 * @return			true if the wood has been added, otherwise false
	 */
	public Boolean getWoodAdded()
	{
		return woodAdded;
	}

	/**
	 * Get the flag that ashes were created
	 * @return			true if the ashes were created, otherwise false
	 */
	public Boolean getAshesCreated()
	{
		return ashesCreated;
	}

	/**
	 * Set flag that the fire was lit
	 * @param fireLit			true if the fire has been lit, otherwise false
	 */
	public void setFireLit(Boolean fireLit)
	{
		this.fireLit = fireLit;
	}

	/**
	 * Set flag that wood was added to fire
	 * @param woodAdded			true if wood has been added, otherwise false
	 */
	public void setWoodAdded(Boolean woodAdded)
	{
		this.woodAdded = woodAdded;
	}

	/**
	 * Set the flag that ashes were created
	 * @param ashesCreated		true if ashes created, otherwise false
	 */
	public void setAshesCreated(Boolean ashesCreated)
	{
		this.ashesCreated = ashesCreated;
	}

	/**
	 * Creates ashes in the room the player is in
	 * @param room		the Room that the Player is in
	 */
	public void createAshes(Room room)
	{
		if (room == null)
		{
			return;
		}
		
		Ashes ashes = new Ashes();
		room.addItem(ashes);
	}
}
