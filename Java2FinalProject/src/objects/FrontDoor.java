package objects;

import interfaces.*;
import rooms.*;

/**
 * Class for the Front Door InteractableObject
 */
public class FrontDoor extends InteractableObject implements Openable
{
	// Variables
	private Boolean isOpen = true;
	private String resultMessage = null;

	/**
	 * Default constructor
	 */
	public FrontDoor()
	{
		super("FRONT DOOR", """

				This sturdy front door has clearly weathered many seasons. Its iron hinges are slightly
				tarnished, but the door itself remains solid and dependable.	
				""");
	}

	/**
	 * Open the door
	 */
	public void open(Room currentRoom)
	{
		resultMessage = null;

		if(isOpen == false)
		{
			this.isOpen = true;
			resultMessage = """

					You open the FRONT DOOR with a squeak. To the WEST, you can see the courtyard 
					beyond.			
					""";
		}
		else
		{
			resultMessage = """

					The FRONT DOOR is already open.			
					""";
		}
	}

	/**
	 * Close the door
	 */
	public void close()
	{
		resultMessage = null;
		
		if(isOpen == true)
		{
			this.isOpen = false;			
			resultMessage = """

					The FRONT DOOR closes with a sharp squeak of its iron hinges. The draft you felt
					previously is gone.		
					""";
		}
		else
		{
			resultMessage = """

					The FRONT DOOR is already closed.			
					""";
		}
	}

	/**
	 * Get the result of the most recent open or close action
	 * @return 		the result message for the Player
	 */
	@Override
	public String getOpenMessage() 
	{
		return resultMessage;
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

	/**
	 * Set whether the hatch is currently open
	 * @param value 	true means the object is open, false means is is closed
	 */
	@Override
	public void setIsOpen(Boolean value) 
	{
		this.isOpen = value;		
	}	
}
