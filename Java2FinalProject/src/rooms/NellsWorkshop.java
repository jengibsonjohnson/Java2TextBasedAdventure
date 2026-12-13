package rooms;

/**
 * Class for Nell's Workshop. 
 * NOTE: In this stage of the game, the Player cannot interact with this Room but in the future, the Player will be able to
 */
public class NellsWorkshop extends Room 
{
	/**
	 * Default Constructor
	 */
	public NellsWorkshop() 
	{
		super("Nell's Workshop", """
				
				Workbenches crowd the workshop, covered with jars, tools, and brewing supplies.
				""", 
				"""
				
				Jars of test mixtures line the shelves. Their label hasitly stuck onto their sides with
				dates and notes in Nell's cramped handwriting. Observations and corrections are pinned 
				throughout the room. A cauldron simmers quietly in the corner, slowly bubbling with a 
				sweet-smelling aroma that makes your mouth water.
				""");
	}

	/**
	 * Override method for examining this room
	 */
	@Override
	public void examine()
	{
		System.out.println(getRoomName());
		System.out.println(getExaminationDescription());
	}
}
