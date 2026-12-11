package objects;

import interfaces.*;
import rooms.*;

public class NellsRug extends InteractableObject implements Moveable
{
	private String resultMessage;
	private HiddenCompartment hiddenCompartment;

	public NellsRug(NellsRoom nellsRoom)
	{
		super("RUG", """

				Kneeling down for a closer look, you notice faint scuff marks on the floorboards
				around the edges of the RUG. Someone appears to have moved it more than once,
				despite its age and condition.
				""");
		
		// Add the Hidden Compartment to the room
		hiddenCompartment = new HiddenCompartment();
		nellsRoom.addItem(hiddenCompartment);	
	}

	@Override
	public void move() 
	{
		resultMessage = """

				You pull the RUG aside, revealing a square wooden HATCH concealed beneath it.
				A small iron ring is set into the center of the panel, nearly invisible beneath
				years of dust. Whatever lies below was clearly meant to remain hidden.
				""";

	}

	@Override
	public String moveMessage() 
	{
		return resultMessage;
	}
}
