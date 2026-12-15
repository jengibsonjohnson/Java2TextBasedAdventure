package objects;

import interfaces.*;
import rooms.*;

/**
 * Class for Nell's Rug. This is an InteractableObject that can be moved
 */
public class NellsRug extends InteractableObject implements Moveable
{
	private String resultMessage;
	private HiddenCompartment hiddenCompartment;
	private Boolean hasRugBeenMoved;

	/**
	 * Default constructor for Nell's rug
	 * 
	 * @param nellsRoom		NellsRoom object used when new InteractableObjects are added
	 */
	public NellsRug(NellsRoom nellsRoom)
	{
		super("RUG", """

				Kneeling down for a closer look, you notice faint scuff marks on the floorboards
				around the edges of the RUG. Someone appears to have moved it more than once,
				despite its age and condition.
				""");

		// Set the rug as unmoved
		this.hasRugBeenMoved = false;
	}

	/**
	 * Get whether the Player has already moved the rug aside to reveal the hidden compartment
	 * 
	 * @return		true is the rug has been moved, otherwise false
	 */
	public Boolean getHasRugBeenMoved()
	{
		return hasRugBeenMoved;
	}

	/**
	 * Set whether the Player has moved the rug
	 * 
	 * @param value		true is the rug has been moved, otherwise false
	 */
	public void setHasRugBeenMoved(Boolean value)
	{
		this.hasRugBeenMoved = value;
	}

	/**
	 * Sets the message to display to the Player when they attempt to move the rug
	 * 
	 * @param currentRoom 			the Player's current room
	 */
	@Override
	public void move(Room currentRoom) 
	{
		if(!hasRugBeenMoved)
		{
			resultMessage = """

					You pull the RUG aside, revealing a square wooden HATCH concealed beneath it.
					A small iron ring is set into the center of the panel, nearly invisible beneath
					years of dust. Whatever lies below was clearly meant to remain hidden.
					""";

			setHasRugBeenMoved(true);

			// Add the Hidden Compartment to the room
			if (currentRoom instanceof NellsRoom n)
			{
				hiddenCompartment = new HiddenCompartment();
				n.addItem(hiddenCompartment);
			}
		}
		else
		{
			resultMessage = """

					The RUG has already been moved aside, revealing a square wooden HATCH concealed
					beneath it. A small iron ring is set into the center of the panel, nearly invisible 
					beneath years of dust.
					""";
		}
	}

	/**
	 * The message displayed to the Player 
	 * 
	 * @return 		the message to display
	 */
	@Override
	public String getMoveMessage() 
	{
		return resultMessage;
	}
}
