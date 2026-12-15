package objects;

import game.ItemFinder;
import interfaces.*;
import rooms.*;

/**
 * Class for the hidden compartment beneath Nell's rug. This compartment holds a Key that will open Nell's Door to her workshop
 */
public class HiddenCompartment extends InteractableObject implements Openable
{
	private String resultMessage;	// Message describing the result of opening or closing the hatch
	private Boolean isOpen;			// Tracks whether the hatch is open or closed
	private Boolean isKeyCreated;	// Tracks whether the key has been created so it's only created once
	private Boolean isKeyTaken;		// Tracks whether the key has been taken by the Player

	/**
	 * Default constructor
	 */
	public HiddenCompartment() 
	{
		super("HATCH", """

				A square wooden HATCH is built into the floor. An iron ring serves as its handle.
				""");

		setIsOpen(false);
		setIsKeyCreated(false);
		setIsKeyTaken(false);

	}

	/**
	 * Get the result of the most recent open or close action
	 * 
	 * @return 		the result message for the Player
	 */
	@Override
	public String getOpenMessage() 
	{
		return resultMessage;		
	}

	/**
	 * Open the hatch and reveal the hidden compartment
	 * 
	 * @param currentRoom 		the Player's current room
	 * @param player			the Player
	 */
	@Override
	public void open(Room currentRoom, Player player) 
	{
		resultMessage = null;
		
		// Verify we have both the currentRoom and player objects
		if (currentRoom == null || player == null)
		{
			return;
		}
		
		// Check if the key is in the room (true) or not in the room (false)
		boolean keyFinder = new ItemFinder<> (Key.class).findFirstIn(currentRoom.getInventory()).isPresent();
		
		// If the Player tries to open the hatch when it's already open
		if (Boolean.TRUE.equals(getIsOpen()))
		{
			resultMessage = "\nThe HATCH is already open.\n";
		}
		
		// If the key has been created (but not taken) or the key hasn't been created because the Player hasn't opened the hatch before
		else if (keyFinder || !Boolean.TRUE.equals(getIsKeyCreated()))
		{
			resultMessage = 
					"""

					You lift the HATCH and peer into the compartment below. Tucked inside is a brass
					KEY hanging from a thin silver chain.
					""";	

			setIsOpen(true);

			// Create the Key object if it hasn't been created yet
			if (!Boolean.TRUE.equals(getIsKeyCreated()))
			{
				Key key = new Key();
				currentRoom.addItem(key);
				setIsKeyCreated(true);
			}
		}
		
		// Otherwise, the key is not in the room and has been taken by the Player
		else
		{
			resultMessage = 
					"""

					You lift the HATCH and peer into the compartment below. It is empty.
					""";	

			setIsOpen(true);
		}
	}
	
	/**
	 * Close the hatch to conceal the compartment
	 * 
	 * @param currentRoom			the Player's current room
	 */
	@Override
	public void close(Room currentRoom) 
	{
		resultMessage = null;
		
		// Verify the currentRoom exists before continuing
		if (currentRoom == null)
		{
			return;
		}

		// If the Hatch is already closed
		if (!isOpen)
		{
			resultMessage = "\nThe HATCH is already closed.";
		}
		else
		{
			resultMessage = """

					You lower the HATCH back into place. The wooden panel settles neatly into the
					floorboards, once again concealing the compartment below.
					""";	

			setIsOpen(false);
		}
	}
	
	/**
	 * Get the isOpen value for the object
	 * 
	 * @return 		true if open, false if closed
	 */
	@Override
	public Boolean getIsOpen() 
	{
		return isOpen;
	}

	/**
	 * Set whether the hatch is currently open
	 * 
	 * @param value 	true means the object is open, false means is is closed
	 */
	@Override
	public void setIsOpen(Boolean value)
	{
		this.isOpen = value;
	}
	
	/**
	 * Gets whether the key has been created
	 * 
	 * @return				true if the key has been created, otherwise false
	 */
	public Boolean getIsKeyCreated()
	{
		return isKeyCreated;
	}

	/**
	 * Set whether the key has been created
	 * 
	 * @param value				true if the key has been created, otherwise false
	 */
	public void setIsKeyCreated(Boolean value)
	{
		this.isKeyCreated = value;
	}
	
	/**
	 * Gets whether the key has been taken
	 * 
	 * @return				true if the key has been taken, otherwise false
	 */
	public Boolean getIsKeyTaken()
	{
		return isKeyTaken;
	}

	/**
	 * Set whether the key has been taken
	 * 
	 * @param value				true if the key has been taken, otherwise false
	 */
	public void setIsKeyTaken(Boolean value)
	{
		this.isKeyTaken = value;
	}
}
