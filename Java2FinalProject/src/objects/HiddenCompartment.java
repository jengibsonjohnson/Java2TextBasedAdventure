package objects;

import interfaces.*;
import rooms.*;

/**
 * Class for the hidden compartment beneath Nell's rug
 */
public class HiddenCompartment extends InteractableObject implements Openable
{
	private String resultMessage;	// Message describing the result of opening or closing the hatch
	private Boolean isOpen;			// Tracks whether the hatch is open or closed

	/**
	 * Default constructor
	 */
	public HiddenCompartment() 
	{
		super("HATCH", """

				A square wooden HATCH is built into the floor. An iron ring serves as its handle.
				""");

		setIsOpen(false);
	}

	/**
	 * Get the result of the most recent open or close action
	 * @return 		the result message for the Player
	 */
	@Override
	public String openMessage() 
	{
		return resultMessage;		
	}

	/**
	 * Open the hatch and reveal the hidden compartment
	 */
	@Override
	public void open(Room currentRoom) 
	{
		resultMessage = null;

		if (isOpen)
		{
			resultMessage = "\nThe HATCH is already open.";
		}
		else
		{
			resultMessage = 
					"""

					You lift the hatch and peer into the compartment below. Tucked inside is a brass
					KEY hanging from a thin silver chain.
					""";	

			setIsOpen(true);
			
			Key key = new Key();
			currentRoom.addItem(key);
			
		}
	}

	/**
	 * Set whether the hatch is currently open
	 * @param value 	true means the object is open, false means is is closed
	 */
	public void setIsOpen(Boolean value)
	{
		this.isOpen = value;
	}

	/**
	 * Close the hatch to conceal the compartment
	 */
	@Override
	public void close() 
	{
		resultMessage = null;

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
	 * @return 		true if open, false if closed
	 */
	@Override
	public Boolean getIsOpen() 
	{
		return isOpen;
	}
}
