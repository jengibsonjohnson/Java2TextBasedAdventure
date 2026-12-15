package rooms;
import objects.*;

/**
 * Class for the Courtyard, a Room a Player can enter and interact with. This Room contains the Axe and Firewood. The Firewood is used
 * to build a fire in the Hearth. The Axe can be used to destroy the Door to Nell's Workshop.
 */
public class Courtyard extends Room 
{
	private Boolean hasTakenAxe;
	private Boolean hasTakenFirewood;

	/**
	 * Default Constructor, generates all the objects in the room
	 * 
	 * @param frontDoor			the Front Door Object as this is shared with the Common Room
	 */
	public Courtyard(InteractableObject frontDoor) 
	{
		super("Courtyard", """

				You feel the air change and the temperature drop significantly as you step out into 
				the Courtyard. You feel an early winter storm coming soon. Barely visible snowflakes
				swirl in the breeze.  
				""",
				"""
				Against a large oak tree, you see a stack of FIREWOOD and an AXE. 

				That's right, you remember you were chopping wood before... There isn't much accumulated 
				snow on these items, so you guess it's been only a handful of hours.

				You don't see any footprints other than your own.	
				""");

		Axe axe = new Axe();
		Firewood firewood = new Firewood();

		super.addItem(axe);
		super.addItem(firewood);
		super.addItem(frontDoor);
		
		setHasTakenAxe(false);
		setHasTakenFirewood(false);
	}

	/**
	 * Override method for examining this room
	 */
	@Override
	public void examine()
	{
		System.out.println("\nYou are in your house's " + getRoomName() + ". Your FRONT DOOR is to the EAST.");

		if (hasTakenAxe && hasTakenFirewood)
		{
			this.setExaminationDescription("""
					
					You survey the large oak tree and see wood shavings and twig debris. 

					That's right, you remember you were chopping wood before... There isn't much accumulated 
					snow here, so you guess it's been only a handful of hours.

					You don't see any footprints other than your own.				
					""");
		}

		else if (hasTakenAxe)
		{
			this.setExaminationDescription("""
					
					Against a large oak tree, you see a stack of FIREWOOD. 

					That's right, you remember you were chopping wood before... There isn't much accumulated 
					snow on them, so you guess it's been only a handful of hours.

					You don't see any footprints other than your own.				
					""");
		}

		else if (hasTakenFirewood)
		{
			this.setExaminationDescription("""
					
					Against a large oak tree, you see an AXE. 

					That's right, you remember you were chopping wood before... There isn't much accumulated 
					snow on it, so you guess it's been only a handful of hours.

					You don't see any footprints other than your own.				
					""");
		}

		else 
		{
			this.setExaminationDescription("""
					
					Against a large oak tree, you see a stack of FIREWOOD and an AXE. 

					That's right, you remember you were chopping wood before... There isn't much accumulated 
					snow on these items, so you guess it's been only a handful of hours.

					You don't see any footprints other than your own.				
					""");
		}

		System.out.println(getExaminationDescription());
	}

	/**
	 * Get if the Player has taken the Axe
	 * 
	 * @return		true if is taken, otherwise false
	 */
	public Boolean getHasTakenAxe()
	{
		return hasTakenAxe;
	}

	/**
	 * Get if the Player has taken the Firewood
	 * 
	 * @return		true if is taken, otherwise false
	 */
	public Boolean getHasTakenFirewood()
	{
		return hasTakenFirewood;
	}

	/**
	 * Set that the Player has taken the Axe
	 * 
	 * @param value			true if is taken, otherwise false
	 */
	public void setHasTakenAxe(Boolean value)
	{
		this.hasTakenAxe = value;
	}

	/**
	 * Set that the Player has taken the Firewood
	 * 
	 * @param value			true if is taken, otherwise false
	 */
	public void setHasTakenFirewood(Boolean value)
	{
		this.hasTakenFirewood = value;
	}

}
