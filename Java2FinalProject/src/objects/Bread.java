package objects;

import game.*;
import rooms.*;
import interfaces.*;

import java.util.function.Supplier;
import java.util.function.UnaryOperator;

import enums.*;

/**
 * Class for Bread InteractableObject 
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
				fills the kitchen.	
				""");

		// Generate a random number of slices of bread between 3 and 6
		Supplier<Integer> randomSlices = () -> (int)(Math.random() * 4) + 3;

		slices = randomSlices.get();
		isEaten = false;
	}

	/**
	 * Consumes on slice of Bread and displays the updated slice count to the Player. Once all
	 * slices are consumed, the Bread can no longer be eaten
	 */
	@Override
	public void eat() 
	{
		if (slices == 0)
		{
			System.out.println("\nThere is no more bread to eat.\n");
			return;
		}

		// Use the UnaryOperator interface. It accepts the current bread slice count and returns
		// the updated count after a slice has been consumed
		UnaryOperator<Integer> eatSlice = count -> count - 1;

		slices = eatSlice.apply(slices);

		System.out.println(getEatMessage());

		System.out.println("Slices remaining: " + slices + "\n");
	}

	/**
	 * Indicated whether all the slices of the bread have been consumed
	 * 
	 * @return		true if there are no slices remaining, otherwise false
	 */
	@Override
	public Boolean getIsEaten() 
	{
		return isEaten;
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

				You eat a slice of bread. It is plain, hearty, and filling, though it offers no 
				restorative effects.
				""";
	}
}
