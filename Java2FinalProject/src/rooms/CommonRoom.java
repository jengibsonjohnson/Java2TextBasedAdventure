package rooms;
import objects.*;

/**
 * Class for the Common Room, a Room a Player can enter and interact with. This is a hub to get to other Rooms and 
 * doesn't contain any InteractableObjects that move the gameplay forward
 */
public class CommonRoom extends Room 
{
	private InteractableObject frontDoor;
	
	/**
	 * Constructor for superclass name and this room's description, generates all the objects in the room
	 */
	public CommonRoom() 
	{
		super("Common Room", """
				
				A sturdy CHAIR and a worn BENCH sit empty in your Common Room. Nell's room is to the 
				NORTH of you, the Pantry to the SOUTH, a heavy wooden FRONT DOOR to the WEST opens 
				out to a Courtyard, and the Kitchen lies to the EAST. 
				""",
				"""
				The Common Room is warm and inviting, clearly the heart of the house. Years of use have 
				smoothed the arms of the sturdy CHAIR and left the BENCH polished in places. A faint 
				scent of herbs and freshly baked bread drifts in from the Kitchen to the EAST of you. 
				Nell's room is to the NORTH, the pantry to the SOUTH, and a heavy wooden FRONT DOOR to 
				the WEST opens out to a Courtyard.
				""");

		InteractableObject chair = new InteractableObject("CHAIR","""
				
				The chair looks surprisingly comfortable despite its plain design. A small cushion 
				rests on the seat, slightly flattened from regular use. It is Nell's favored spot
				for reading.
				""");
		InteractableObject bench = new InteractableObject("BENCH","""
				
				The bench is old but dependable. Deep scratches and worn patches after decades of 
				regular use, but it remains as sturdy as the day it was built.
				""");
		frontDoor = new FrontDoor();


		super.addItem(chair);
		super.addItem(bench);
		super.addItem(frontDoor);
	}

	/**
	 * Override method for examining this room
	 */
	@Override
	public void examine()
	{
		System.out.println("\nYou are in your house's " + getRoomName() + ".\n");
		System.out.println(getExaminationDescription());
	}
	
	/**
	 * Get the front door object (for use by Courtyard)
	 * @return			the front door object
	 */
	public InteractableObject getFrontDoor()
	{
		return frontDoor;
	}
}
