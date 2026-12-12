package objects;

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
				
				A small, fragrant bouquet of the last surviving blooms before the winter sets in. 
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
		// If the flowers haven't been examined yet, create the new sub-flower objects
		if(!hasBeenExamined)
		{
			// Ensure the kitchen object exists before trying to add objects to it
			if (kitchen == null)
			{
				return;
			}
			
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
			// Show description only
			System.out.println(getDescription());
		}
	}
}
