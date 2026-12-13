package rooms;
import objects.*;

/**
 * Class for the Pantry. This room holds the bottle that can collect the Tonic
 */
public class Pantry extends Room 
{
	private Boolean hasTakenBottle;
	private Boolean hasTakenSpiceJars;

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
				mundane. The Common Room is to the NORTH of you.
				""");

		SpiceJars spiceJars = new SpiceJars();
		Bottle emptyBottle = new Bottle();

		addItem(spiceJars);
		addItem(emptyBottle);

		this.hasTakenBottle = false;
		this.hasTakenSpiceJars = false;
	}

	/**
	 * Override method for examining this room
	 */
	@Override
	public void examine()
	{
		System.out.println("\nYou are in your home's " + getRoomName() + ".");
		
		if (hasTakenBottle && hasTakenSpiceJars)
		{
			this.setExaminationDescription("""

					The remaining dry goods appear mundane. The Common Room is to the NORTH of you.
					""");
		}

		else if (hasTakenBottle)
		{
			this.setExaminationDescription("""

					Among the pantry's contents, a pair of SPICE JARS stand out as items worth
					examining more closely. The remaining dry goods appear mundane. The Common
					Room is to the NORTH of you.
					""");
		}

		else if (hasTakenSpiceJars)
		{
			this.setExaminationDescription("""

					Among the pantry's contents, an empty BOTTLE stands out as items worth 
					examining more closely. The remaining dry goods appear munane. The Common 
					Room is to the NORTH of you.
						""");
		}

		else 
		{
			this.setExaminationDescription("""

					Among the pantry's contents, an empty BOTTLE and a pair of SPICE JARS stand 
					out as items worth examining more closely. The remaining dry goods appear 
					mundane. The Common Room is to the NORTH of you.
					""");
		}

		System.out.println(getExaminationDescription());
	}

	/**
	 * Sets whether the Player has taken the bottle
	 * @param value 		true if taken, otherwise false
	 */
	public void setHasTakenBottle(Boolean value)
	{
		this.hasTakenBottle = value;
	}

	/**
	 * Gets the value for whether the Player has taken the bottle
	 * @return			true if taken, otherwise false
	 */
	public Boolean getHasTakenBottle()
	{
		return hasTakenBottle;
	}

	/**
	 * Sets whether the Player has taken the spice jars
	 * @param value 		true if taken, otherwise false
	 */
	public void setHasTakenSpiceJars(Boolean value)
	{
		this.hasTakenSpiceJars = value;
	}

	/**
	 * Gets the value for whether the Player has taken the spice jars
	 * @return			true if taken, otherwise false
	 */
	public Boolean getHasTakenSpiceJars()
	{
		return hasTakenSpiceJars;
	}
}
