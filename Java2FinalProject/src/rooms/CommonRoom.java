package rooms;

import enums.*;
import interfaces.*;
import game.*;
import objects.*;

/**
 * Class for the Common Room, a Room a Player can enter and interact with
 */
public class CommonRoom extends Room 
{
	private InteractableObject frontDoor;
	
	/*
	 * Constructor for superclass name and this room's description, generates all the objects in the room
	 */
	public CommonRoom() 
	{
		super("Common Room", """
				
				A cozy, well-maintained common room. A sturdy CHAIR and a worn BENCH sit nearby. Nell's 
				room is to the NORTH of you, the pantry to the SOUTH, a heavy wooden FRONT DOOR to the 
				WEST opens out to a courtyard, and the kitchen lies to the EAST. 
				""",
				"""
				The common room is warm and inviting, clearly the heart of the house. Years of use have 
				smoothed the arms of the sturdy CHAIR and left the BENCH polished in places. A faint 
				scent of herbs and freshly baked bread drifts in from the kitchen.
				""");

		InteractableObject chair = new InteractableObject("CHAIR","""
				
				The chair looks surprisingly comfortable despite its plain design. A small cushion 
				rests on the seat, slightly flattened from regular use. It seems to be a favorite 
				spot for reading.
				""");
		InteractableObject bench = new InteractableObject("BENCH","""
				
				The bench is old but dependable. Deep scratches and worn patches hint at decades of 
				regular use, yet it remains as sturdy as the day it was built.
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
	 * Override method for what happens when a player enters the room
	 */
	@Override
	public void onEnter(Player player, GameState state) 
	{
		// TODO Auto-generated method stub

	}
	
	/**
	 * Get the front door object (for use by Courtyard)
	 * @return
	 */
	public InteractableObject getFrontDoor()
	{
		return frontDoor;
	}
}
