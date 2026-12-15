package objects;
import rooms.*;

/**
 * Class for Hearth InteractableObject. This object can be interacted with to make a fire and the Tonic for Nell
 */
public class Hearth extends InteractableObject
{
	private Boolean fireLit = false;
	private Boolean woodAdded = false;
	private Boolean ashesCreated = false;
	private Boolean ashesTaken = false;

	/**
	 * Default constructor
	 */
	public Hearth()
	{
		super("HEARTH", """
				
				The stone HEARTH is cold and dark. Freshly swept and free of soot, it looks as though 
				it hasn't been used recently. It's chilly in here, maybe a fire would be a good idea.
				Maybe you have something in your inventory that can start help start a fire.
				""");
	}

	/**
	 * Get flag that the fire was lit
	 * 
	 * @return			true if the fire has been lit, otherwise false
	 */
	public Boolean getFireLit()
	{
		return fireLit;
	}

	/**
	 * Get flag that wood was added to fire
	 * 
	 * @return			true if the wood has been added, otherwise false
	 */
	public Boolean getWoodAdded()
	{
		return woodAdded;
	}

	/**
	 * Get the flag that ashes were created
	 * 
	 * @return			true if the ashes were created, otherwise false
	 */
	public Boolean getAshesCreated()
	{
		return ashesCreated;
	}

	/**
	 * Set flag that the fire was lit
	 * 
	 * @param fireLit			true if the fire has been lit, otherwise false
	 */
	public void setFireLit(Boolean fireLit)
	{
		// Verify a value is passed into the method
		if (fireLit == null)
		{
			return;
		}
		
		this.fireLit = fireLit;
	}

	/**
	 * Set flag that wood was added to fire
	 * 
	 * @param woodAdded			true if wood has been added, otherwise false
	 */
	public void setWoodAdded(Boolean woodAdded)
	{
		// Verify a value is passed into the method
		if (woodAdded == null)
		{
			return;
		}
		
		this.woodAdded = woodAdded;
	}

	/**
	 * Set the flag that ashes were created
	 * 
	 * @param ashesCreated		true if ashes created, otherwise false
	 */
	public void setAshesCreated(Boolean ashesCreated)
	{
		// Verify a value is passed into the method
		if (ashesCreated == null)
		{
			return;
		}
		
		this.ashesCreated = ashesCreated;
	}
	
	/**
	 * Set the flag that ashes were taken
	 * 
	 * @param value			true if ashes taken, otherwise false
	 */
	public void setAshesTaken(Boolean value)
	{
		// Verify a value is passed into the method
		if (value == null)
		{
			return;
		}
		this.ashesTaken = value;
	}
	
	/**
	 * Get whether the ashes have been created
	 * 
	 * @return			true if ashes taken, otherwise false
	 */
	public Boolean getAshesTaken()
	{
		return this.ashesTaken;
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
