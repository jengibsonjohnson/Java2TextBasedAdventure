package objects;

import rooms.*;
import java.util.*;

/**
 * Class for CookingPot, where the Player will create the Tonic of Clarity
 */
public class CookingPot extends InteractableObject
{
	private ArrayList<Ingredient> ingredients;
	private Boolean isBrewed;
	private Boolean isBoiling;
	private Boolean isCollected;
	private String resultMessage = null;

	/**
	 * Default constructor, sets up list for ingredients
	 */
	public CookingPot()
	{
		super("COOKING POT","""

				A black iron pot hangs over the HEARTH. A murky liquid fills the bottom, releasing an 
				acrid smell that immediately discourages you from drinking it.		
				""");

		ingredients = new ArrayList<>();
		setIsBoiling(false);
		setIsBrewed(false);
		setIsCollected(false);
	}

	/**
	 * Add an ingredient to the pot
	 * 2.1 Use of lambda expressions in at least five scenarios (#5)
	 * 
	 * @param ingredient	the ingredient the Player is trying to add
	 * @param currentRoom	the Player's current room
	 * @param player		the current Player
	 * @return 				true if the ingredient was added, otherwise false
	 */
	public Boolean addIngredient(Ingredient ingredient, Room currentRoom, Player player) 
	{
		resultMessage = null;
		
		// Check if any of the parameters are null
		if (ingredient == null || ingredient.getName() == null || currentRoom == null || player == null)
		{
			return false;
		}

		// Check if Player has started fire
		if (!player.getHasStartedFire())
		{
			resultMessage = """

					You hesitate. Without any heat, ingredients will never combine properly. Maybe you
					have some KINDLING in your inventory.
					""";

			return false;
		}

		// Check if Player has read Nell's book to get the recipe
		if (!player.getHasReadNellsBook())
		{
			resultMessage = """

					You hesitate. Throwing ingredients together at random seems unwise without knowing
					the proper recipe. Maybe there is a BOOK that can tell you the proper method.
					""";

			return false;
		}

		// If the ingredient has already been added
		if (cookingPotHasIngredient(ingredient.getName()))
		{
			resultMessage = """

					That ingredient is already in the COOKING POT.
					""";

			return false;
		}

		// Once all checks pass, add the validated ingredient
		ingredients.add(ingredient);

		// Evaluate mixture state & set feedback message
		// If all ingredients in recipe have been added, create the Tonic
		if (hasAllIngredients(this))
		{
			setIsBrewed(true);
			setIsBoiling(false);
			resultMessage = """

					As you swirl the mixture around, you see the liquid turn a shimmery blue. 
					According to Nell's BOOK, this is the TONIC she was trying to create.
					""";

			if (currentRoom instanceof Kitchen k)
			{
				k.addItem(new Tonic());
			}
		}

		// If the Player has added them in the intended order, check for Lily & Rose
		else if (cookingPotHasIngredient("ROSE") && cookingPotHasIngredient("LILY"))
		{
			// Both flowers are now in the pot
			setIsBoiling(true);
			resultMessage = """

					The mixture starts to boil violently, gurgling and roiling. According 
					to Nell's BOOK, a pinch of ASHES should calm it.
					""";
		}
		else
		{
			// Single flower (with or without ashes) or ashes alone: react to what was JUST added
			String addedName = ingredient.getName().toUpperCase();

			// Update the result message based on what the Player added to the pot
			switch (addedName)
			{
			case "ROSE" -> resultMessage = """

					The velvety red petals of the ROSE sink into the mixture with a soft hiss.
					""";
			case "LILY" -> resultMessage = """

					The thin white petals of the LILY sink into the mixture with a soft hiss.
					""";
			case "ASHES" -> resultMessage = """

					The pinch of ASHES settles into the COOKING POT, clouding the murky liquid.
					""";
			default -> resultMessage = """

					You add the %s to the COOKING POT.
					""".formatted(ingredient.getName());
			}
		}

		// Sync the cooking pot's examine description to its current state
		updateDescription();

		return true;
	}

	/**
	 * Check for whether an ingredient with the same name has already been added
	 * 
	 * @param name		the name of the ingredient to check for
	 * @return			true if matching ingredient is found, otherwise false
	 */
	private Boolean cookingPotHasIngredient(String name)
	{
		// If no name passed into method, return false
		if (name == null)
		{
			return false;
		}
		
		// Return true if the ingredient was found
		return getIngredients().stream().anyMatch(item -> item.getName().equalsIgnoreCase(name));
	}

	/**
	 * Update the cooking pot's description to match its current brewing or boiling state
	 */
	private void updateDescription()
	{
		if (Boolean.TRUE.equals(getIsCollected()))
		{
			super.setDescription("""

					A black iron pot hangs over the HEARTH. The remnants of the shimmery blue TONIC
					cling to the sides of the vessel, but not enough to collect.
					""");
		}
		
		if (Boolean.TRUE.equals(getIsBrewed()))
		{
			super.setDescription("""

					A black iron pot hangs over the HEARTH. A shimmery blue TONIC swirls within.
					""");
		}
		
		else if (Boolean.TRUE.equals(getIsBoiling()))
		{
			super.setDescription("""

					A black iron pot hangs over the HEARTH. A murky liquid is boiling violently, 
					releasing an acrid smell that immediately discourages you from drinking it.
					""");
		}
		
		else if (!ingredients.isEmpty())
		{
			super.setDescription("""

					A black iron pot hangs over the HEARTH. A murky liquid shimmers at the bottom, 
					releasing an acrid smell that immediately discourages you from drinking it.
					""");
		}
	}

	/**
	 * Get the ingredients already added to the pot
	 * 
	 * @return		the array list of ingredients
	 */
	public ArrayList<Ingredient> getIngredients()
	{
		return ingredients;
	}

	/**
	 * Check for whether the cooking pot has all the ingredients
	 * 
	 * @param pot	the CookingPot object
	 * @return		true if the CookingPot has all required ingredients, otherwise false
	 */
	public static Boolean hasAllIngredients(CookingPot pot)
	{
		if (pot == null)
		{
			return false;
		}

		// Check if the cooking pot has all the ingredients
		Boolean hasRose = pot.getIngredients().stream()
				.anyMatch(item -> 
				item != null &&
				item.getName() != null &&
				item.getName().equalsIgnoreCase("ROSE"));
		Boolean hasLily = pot.getIngredients().stream()
				.anyMatch(item -> 
				item != null &&
				item.getName() != null &&	
				item.getName().equalsIgnoreCase("LILY"));
		Boolean hasAshes = pot.getIngredients().stream()
				.anyMatch(item -> 
				item != null &&
				item.getName() != null &&	
				item.getName().equalsIgnoreCase("ASHES"));

		if (hasRose && hasLily && hasAshes)
		{
			return true;
		}
		else
		{
			return false;
		}

	}

	/**
	 * Check that the mixture is brewed/done
	 * 
	 * @return		true if the mixture is brewed, otherwise false
	 */
	public Boolean getIsBrewed()
	{
		return isBrewed;
	}
	
	/**
	 * Sets the status of the mixture to that it is brewed
	 * 
	 * @param value		true if the mixture is brewed, otherwise false
	 */
	public void setIsBrewed(Boolean value)
	{
		this.isBrewed = value;
	}

	/**
	 * Check that the mixture is boiling
	 * 
	 * @return		true if the mixture is boiling, otherwise false
	 */
	public Boolean getIsBoiling()
	{
		return isBoiling;
	}
	
	/**
	 * Sets the status of the mixture to that it is boiling
	 * 
	 * @param value		true if the mixture is boiling, otherwise false
	 */
	public void setIsBoiling(Boolean value)
	{
		this.isBoiling = value;
	}
	
	/**
	 * Check that the mixture is collected
	 * 
	 * @return		true if has been collected, otherwise false
	 */
	public Boolean getIsCollected()
	{
		return isCollected;
	}

	/**
	 * Sets the status of the mixture when the Player collects it
	 * 
	 * @param value		true if has been collected, otherwise false
	 */
	public void setIsCollected(Boolean value)
	{
		this.isCollected = value;
	}
	
	/**
	 * Get the result message
	 * 
	 * @return		the message to display to the Player
	 */
	public String getResultMessage()
	{
		return resultMessage;
	}
}
