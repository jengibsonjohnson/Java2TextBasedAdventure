package objects;

import java.util.ArrayList;

import rooms.*;

/**
 * Class for Flowers. Player can examine these to create new Rose, Lily, Sage, and Daisy objects
 */
public class Flowers extends InteractableObject
{
	// Variables
	private Kitchen kitchen;
	private Boolean hasBeenExamined;

	/**
	 * Default constructor
	 */
	private Flowers() 
	{
		super("FLOWERS","""

				A small, fragrant bouquet of the last surviving FLOWERS before the winter sets in. 
				Nestled in the greenery, you spot a velvety red ROSE, a cluster of SAGE, a delicate 
				white LILY, and the slender petals of a cream-colored DAISY.		
				""");
		this.hasBeenExamined = false;
	}

	/**
	 * Constructor with the Kitchen Room input to tie the room to the flowers so 
	 * new objects can be created in the same room
	 * 
	 * @param kitchen		the Kitchen Room object to create the flowers in
	 */
	public Flowers(Kitchen kitchen)
	{
		this();

		if (kitchen == null)
		{
			return;
		}

		this.kitchen = kitchen;
	}

	/**
	 * When the Player examines the flowers, new object are created they can also examine further
	 */
	@Override
	public void examine()
	{
		// Ensure the kitchen object exists before trying to add objects to it
		if (kitchen == null)
		{
			return;
		}

		// If the flowers haven't been examined yet, create the new sub-flower objects
		if(!hasBeenExamined)
		{
			// Create the new flower objects
			Daisy daisy = new Daisy();
			Sage sage = new Sage();
			Rose rose = new Rose();
			Lily lily = new Lily();

			kitchen.addItem(daisy);
			kitchen.addItem(sage);
			kitchen.addItem(rose);
			kitchen.addItem(lily);

			// Show description
			System.out.println(getDescription());

			// Set that it has been examined
			hasBeenExamined = true;
		}
		else
		{
			// Build an array list for the flowers still in the vase
			ArrayList<String> flowersRemaining = new ArrayList<>();

			// If the rose hasn't been taken
			if (!kitchen.getHasTakenRose())
			{
			    flowersRemaining.add("a velvety red ROSE");
			}

			// If the sage hasn't been taken
			if (!kitchen.getHasTakenSage())
			{
			    flowersRemaining.add("a cluster of SAGE");
			}

			// If the lily hasn't been taken
			if (!kitchen.getHasTakenLily())
			{
			    flowersRemaining.add("a delicate white LILY");
			}

			// If the daisy hasn't been taken
			if (!kitchen.getHasTakenDaisy())
			{
			    flowersRemaining.add("a cream-colored DAISY");
			}

			String description;

			// If all flowers have been taken, use default description
			if (flowersRemaining.isEmpty())
			{
			    description = """
			            
			            A small, fragrant bouquet of the last surviving FLOWERS before the winter sets in.
			            There are no other flowers that you can name in the vase.
			            """;
			}
			else
			{
				// Build the description from what is left in the vase
			    String flowerText = String.join(", ", flowersRemaining);

			    int lastComma = flowerText.lastIndexOf(",");

			    if (flowersRemaining.size() > 1)
			    {
			        flowerText =
			            flowerText.substring(0, lastComma)
			            + " and"
			            + flowerText.substring(lastComma + 1);
			    }

			    description = """
			            
			            A small, fragrant bouquet of FLOWERS before the winter sets in. Nestled in the greenery,
			            you spot %s.
			            """.formatted(flowerText);
			}

			// Set the new description
			setDescription(description);
			
			// Display to the Player
			System.out.println(getDescription());
		}
	}
}
