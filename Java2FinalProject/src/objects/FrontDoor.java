package objects;

import interfaces.*;
import rooms.*;

/**
 * Class for the Front Door InteractableObject
 */
public class FrontDoor extends InteractableObject implements Openable, Breakable
{
	// Variables
	private Boolean isOpen = true;
	private Boolean isBroken = false;
	private String resultMessage = null;
	private String breakMessage = null;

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
	 * 
	 * @param currentRoom		the Player's current Room
	 * @param player			the Player
	 */
	public void open(Room currentRoom, Player player)
	{
		resultMessage = null;

		if(isOpen == false)
		{
			this.isOpen = true;

			// Player can only shut the door if they are in the Common Room or the Courtyard
			if (currentRoom instanceof CommonRoom)
			{
				resultMessage = """

						You open the FRONT DOOR with a squeak. To the WEST, you can see the courtyard 
						beyond.			
						""";				
			}
			else if (currentRoom instanceof Courtyard)
			{
				resultMessage = """

						You open the FRONT DOOR with a squeak. To the EAST, you can see the Common Room 
						beyond.			
						""";	
			}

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
	 * 
	 * @param currentRoom		the Player's current Room
	 */
	public void close(Room currentRoom)
	{
		resultMessage = null;

		if(isOpen == true)
		{
			this.isOpen = false;			

			// Player can only shut the door if they are in the Common Room or the Courtyard
			if (currentRoom instanceof CommonRoom) 
			{
				resultMessage = """

						The FRONT DOOR closes with a sharp squeak of its iron hinges. The draft you felt
						previously is gone.		
						""";
			}
			else if (currentRoom instanceof Courtyard)
			{
				resultMessage = """

						The FRONT DOOR closes with a sharp squeak of its iron hinges.		
						""";
			}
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
	 * 
	 * @return 		the result message for the Player
	 */
	@Override
	public String getOpenMessage() 
	{
		return resultMessage;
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
	 * Get the isBroken value for the object
	 * 
	 * @return 		true if broken, false if intact
	 */
	@Override
	public Boolean getIsBroken() 
	{
		return isBroken;
	}	

	/**
	 * Set whether the door is currently open
	 * 
	 * @param value 	true means the object is open, false means is is closed
	 */
	@Override
	public void setIsOpen(Boolean value) 
	{
		this.isOpen = value;		
	}

	/**
	 * Set whether the door is currently broken
	 * 
	 * @param value 	true means the object is broken, false means is is intact
	 */
	@Override
	public void setIsBroken(Boolean value)
	{
		this.isBroken = value;
	}

	/**
	 * Break the item and set the break message for the Player
	 * 
	 * @param player		the current Player
	 */
	@Override
	public void breakItem(Player player) 
	{
		breakMessage = """

				You repeatedly strike the door with the AXE until the weakened wood gives way. The 
				FRONT DOOR tears free of its hinges and crashes to the floor, leaving the doorway open.
				""";

		setIsBroken(true);
	}

	/**
	 * Pass the break message to display to the Player
	 * 
	 * @return		the message to display to the Player
	 */
	@Override
	public String getBreakMessage() 
	{
		return breakMessage;
	}
}
