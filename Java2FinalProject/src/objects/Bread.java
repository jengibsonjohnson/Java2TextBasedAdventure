package objects;
import interfaces.*;
import rooms.Kitchen;
import rooms.Room;

import java.util.function.Supplier;
import java.util.function.UnaryOperator;

/**
 * Class for Bread InteractableObject. This item can be eaten.
 */
public class Bread extends InteractableObject implements Edible
{
	private int slices;
	private Boolean isEaten;

	/**
	 * Default constructor
	 * Creates a loaf of bread with a random number of slices. The Supplier functional interface is used to 
	 * generate the starting slices count when the Bread object is created
	 */
	public Bread() 
	{
		super("BREAD", """

				A freshly baked loaf of sliced BREAD with a golden crust. Its warm, inviting aroma 
				lingers in the kitchen.	
				""");

		// Generate a random number of slices of bread between 3 and 6
		Supplier<Integer> randomSlices = () -> (int)(Math.random() * 4) + 3;

		slices = randomSlices.get();
		setIsEaten(false);
	}

	/**
	 * Consumes one slice of Bread and displays the updated slice count to the Player. Once all
	 * slices are consumed, the Bread can no longer be eaten
	 */
	@Override
	public void eat(Room currentRoom) 
	{
		// If all the bread has been eaten
		if (Boolean.TRUE.equals(getIsEaten()))
		{		
			System.out.println("\n" + getAllEatenMessage());
			return;
		}

		// Use the UnaryOperator interface. It accepts the current bread slice count and returns
		// the updated count after a slice has been consumed
		UnaryOperator<Integer> eatSlice = count -> count - 1;

		slices = eatSlice.apply(slices);
		
		// If there are no more slices, set that the bread eaten
		if (slices == 0)
		{
			setIsEaten(true);
			
			System.out.println(getEatMessage());
			System.out.println(getAllEatenMessage());
			
			// Update the room object to reflect that all bread has been eaten
			if (currentRoom instanceof Kitchen k)
			{
				k.setHasEatenAllBread(true);
			}
			
			return;
		}

		// Display eat message and how many slices remain
		System.out.println(getEatMessage());
		System.out.println("Slices remaining: " + slices + "\n");
	}

	/**
	 * Indicates whether all the slices of the bread have been consumed
	 * 
	 * @return		true if there are no slices remaining, otherwise false
	 */
	@Override
	public Boolean getIsEaten() 
	{
		return isEaten;
	}

	/**
	 * Indicates all the slices of the bread have been consumed
	 * 
	 * @param		true if there are no slices remaining, otherwise false
	 */
	@Override
	public void setIsEaten(Boolean value) 
	{
		this.isEaten = value;
	}

	/**
	 * Gets the message displayed when the Player eats a slice of bread
	 * 
	 * @return 		the message to display
	 */
	@Override
	public String getEatMessage() 
	{
		return """

				You eat a slice of BREAD. It is plain, hearty, and filling, but it offers no 
				restorative effects.
				""";
	}

	/** 
	 * Message presented to player when the item is no longer available to eat
	 * 
	 * @return		the message to present to the Player
	 */
	@Override
	public String getAllEatenMessage() 
	{
		return """
				There is no more BREAD to eat.
				""";
	}
}
