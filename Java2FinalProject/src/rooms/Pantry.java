package rooms;

import game.*;
import objects.*;
import interfaces.*;
import enums.*;

/**
 * Class for the Pantry, a Room a Player can enter and interact with
 */
public class Pantry extends Room 
{
	// Constructor for superclass name and this room's description
	public Pantry() 
	{
		super("Pantry", """
				
				A narrow pantry occupies this small space. Wooden shelves line the walls from floor 
				to ceiling, crowded with jars, sacks, and storage bins. The air is cool and dry, 
				carrying the faint scents of flour, herbs, and old wood. Everything appears neatly 
				organized, though a thin layer of dust has settled on some of the less-used items.
				""",
				"""
				
				Among the pantry's contents, an empty BOTTLE and a pair of SPICE JARS stand 
				out as items worth examining more closely. The remaining dry goods appear 
				mundane.
				""");
		
		SpiceJars spiceJars = new SpiceJars();
		Bottle emptyBottle = new Bottle();
		
		addItem(spiceJars);
		addItem(emptyBottle);
	}

	/**
	 * Override method for examining this room
	 */
	@Override
	public void examine()
	{
		System.out.println("You are in your home's " + getRoomName() + "\n");
		System.out.println(getExaminationDescription());
	}

	@Override
	public void onEnter(Player player, GameState state) 
	{
		// TODO Auto-generated method stub
		
	}
}
