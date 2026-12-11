package objects;

import game.*;
import rooms.*;
import interfaces.*;
import java.util.ArrayList;
import enums.*;

/**
 * Class for CookingPot, where the Player will create the Tonic of Clarity
 */
public class CookingPot extends InteractableObject implements Usable, Reusable
{
	private ArrayList<Ingredient> ingredients;
	private Boolean isBrewed;
	private Boolean isBoiling;
	private String resultMessage = null;

	/**
	 * Default constructor, sets up list for ingredients
	 */
	public CookingPot()
	{
		super("COOKING POT","""

				A black iron pot hangs over the hearth. A murky liquid fills the bottom, releasing an 
				acrid smell that immediately discourages you from drinking it.		
				""");

		ingredients = new ArrayList<>();
		this.isBoiling = false;
		this.isBrewed = false;
	}

	/**
	 * 
	 */
	@Override
	public Boolean useItem(Player player, Room currentRoom, InteractableObject item) 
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
	 * 2.1 Use of lambda expressions in at least five scenarios (#5)
	 * @param ingredient
	 */
	public void addIngredient(Ingredient ingredient, Room currentRoom, Player player) 
	{
		resultMessage = null;

		if(!player.getHasStartedFire())
		{
			resultMessage = """

					You hesistate. Without any heat, the ingredients will never combine properly.
					""";
			return;
		}

		if(!player.getHasReadNellsBook())
		{
			resultMessage = """

					You hesitate. Throwing ingredients together at random seems unwise without knowing
					the proper recipe. Maybe there is a BOOK that can tell you the proper method.
					""";
			return;
		}

		if (ingredient == null)
		{
			return;
		}

		// Check that the ingredient being passed is not null
		if (ingredient != null)
		{
			// Check if the ingredient being added doesn't match what's already there
			if (getIngredients().stream().noneMatch(item -> item.getName().equalsIgnoreCase(ingredient.getName())))
			{
				// Add the ingredient hasn't already been added
				ingredients.add(ingredient);

				// Check if all the ingredients have been added
				if (hasAllIngredients(this))
				{
					this.isBrewed = true;
					this.isBoiling = false;
					resultMessage = """

							As you swirl the mixture around, you see the liquid turn a shimmery blue. 
							According to Nell's notes, this is the TONIC she was trying to create.
							""";
					
					super.setDescription("""
							
							A black iron pot hangs over the hearth. A shimmery blue TONIC swirls within.
							""");

					if (currentRoom instanceof Kitchen k)
					{
						Tonic tonic = new Tonic();
						k.addItem(tonic);
					}

				}
				else
				{
					boolean hasRose = this.getIngredients().stream().anyMatch(item -> item.getName().equalsIgnoreCase("ROSE"));
					boolean hasLily = this.getIngredients().stream().anyMatch(item -> item.getName().equalsIgnoreCase("LILY"));

					if (hasRose && hasLily)
					{
						this.isBoiling = true;
						resultMessage = """

								The mixture starts to boil violently, gurgling and roiling. According 
								to Nell's notes, a pinch of ASHES should calm it.
								""";
						
						super.setDescription("""
								
								A black iron pot hangs over the hearth. A murky liquid is boiling violently, 
								releasing an acrid smell that immediately discourages you from drinking it.	
								""");
					}
					else if (hasRose)
					{
						resultMessage = """

								The velvety red petal of the ROSE sink into the mixture with a soft hiss.	
								""";
						
						super.setDescription("""
								
								A black iron pot hangs over the hearth. A murky liquid shimmers at the bottom, 
								releasing an acrid smell that immediately discourages you from drinking it.	
								""");
					}
					else if (hasLily)
					{
						resultMessage = """

								The thin white petals of the LILY sink into the mixture with a soft hiss.
								""";
						
						super.setDescription("""
								
								A black iron pot hangs over the hearth. A murky liquid shimmers at the bottom, 
								releasing an acrid smell that immediately discourages you from drinking it.	
								""");
					}
				}
			}
			else
			{
				resultMessage = """

						That ingredient is already in the COOKING POT.	
						""";
			}
		}
	}

	/**
	 * Get the ingredients already added to the pot
	 * @return
	 */
	public ArrayList<Ingredient> getIngredients()
	{
		return ingredients;
	}

	/**
	 * Check for whether the cooking pot has all the ingredients
	 * @param pot
	 * @return
	 */
	public static Boolean hasAllIngredients(CookingPot pot)
	{
		if (pot == null)
		{
			return false;
		}

		boolean hasRose = pot.getIngredients().stream()
				.anyMatch(item -> 
				item != null &&
				item.getName() != null &&
				item.getName().equalsIgnoreCase("ROSE"));
		boolean hasLily = pot.getIngredients().stream()
				.anyMatch(item -> 
				item != null &&
				item.getName() != null &&	
				item.getName().equalsIgnoreCase("LILY"));
		boolean hasAshes = pot.getIngredients().stream()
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
	 * @return
	 */
	public Boolean getIsBrewed()
	{
		return isBrewed;
	}

	/**
	 * Check that the mixture is boiling
	 * @return
	 */
	public Boolean getIsBoiling()
	{
		return isBoiling;
	}

	/**
	 * Get the result message
	 * @return
	 */
	public String getResultMessage()
	{
		return resultMessage;
	}
}
