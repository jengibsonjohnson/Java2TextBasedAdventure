package objects;

import game.*;
import rooms.*;
import interfaces.*;
import java.util.ArrayList;
import enums.*;

/**
 * 3.1 Appropriate use of a Generic Class
 * @param <T>
 */
public class CookingPot <T extends InteractableObject> extends InteractableObject implements Usable, Reusable
{
	private ArrayList<T> ingredients;
	private Boolean isBrewed;
	private Boolean isBoiling;

	/**
	 * Default constructor, sets up list for ingredients
	 */
	public CookingPot()
	{
		super("COOKING POT","""
				Description for cooking pot
				""");

		ingredients = new ArrayList<>();
		this.isBoiling = false;
		this.isBrewed = false;
	}

	/**
	 * 
	 */
	@Override
	public Boolean useItem(Room currentRoom, InteractableObject item) 
	{
		// TODO Auto-generated method stub
		return null;
	}

	/**
	 * 
	 */
	@Override
	public String useMessage(Room playerCurrentRoom) 
	{
		// TODO Auto-generated method stub
		return null;
	}

	/**
	 * Add an ingredient to the pot
	 * @param ingredient
	 */
	public void addIngredient(T ingredient) 
	{
		// Check that the ingredient being passed is not null
		if (ingredient != null)
		{
			// And the ingredient hasn't already been added

		}
	}

	/**
	 * Get the ingredients already added to the pot
	 * @return
	 */
	public ArrayList<T> getIngredient()
	{
		return ingredients;
	}

	/**
	 * Check for whether the cooking pot has all the ingredients
	 * 3.1.a. Use of an Upper-bounded, lower-bounded, or unbounded wildcard when using the generic class
	 * @return
	 */
	public Boolean hasAllIngredients()
	{
		return false;
	}

	/**
	 * Check that the mixture is brewed/done
	 * @return
	 */
	public Boolean isBrewed()
	{
		return isBrewed;
	}

	/**
	 * Check that the mixture is boiling
	 * @return
	 */
	public Boolean isBoiling()
	{
		return isBoiling;
	}
}
