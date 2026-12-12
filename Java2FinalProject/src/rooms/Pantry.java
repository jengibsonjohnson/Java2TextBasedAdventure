package rooms;
import objects.*;

/**
 * Class for the Pantry. This room holds the bottle that can collect the Tonic
 */
public class Pantry extends Room 
{
	/**
	 * Default Constructor for superclass name and this room's description
	 */
	public Pantry() 
	{
		super("Pantry", """
				
				A narrow pantry occupies this small space. Wooden shelves line the walls from floor 
				to ceiling, crowded with jars, sacks, and storage bins. The air is cool and dry, 
				carrying the faint scent of flour, herbs, and old wood. Everything appears neatly 
				organized, though a thin layer of dust has settled on some of the less-used items.
				The Common Room is to the NORTH of you.
				""",
				"""
				
				Among the pantry's contents, an empty BOTTLE and a pair of SPICE JARS stand 
				out as items worth examining more closely. The remaining dry goods appear 
				mundane. The common room is to the NORTH of you.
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
		System.out.println("You are in your home's " + getRoomName() + ".");
		System.out.println(getExaminationDescription());
	}
}
