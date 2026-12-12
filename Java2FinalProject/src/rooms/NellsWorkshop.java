package rooms;

/**
 * Class for Nell's Workshop. At this stage of the game, the Player cannot interact with this Room
 */
public class NellsWorkshop extends Room 
{
	/**
	 * Default Constructor
	 */
	public NellsWorkshop() 
	{
		super("Nell's Workshop", """
				Workbenches crowd the workshop, covered with jars, tools, and brewing supplies. A 
				large window lets in pale light while something bubbles quietly nearby.
				""", 
				"""
				Half-finished remedies cover the benches. Jars of test mixtures line the shelves, 
				and notes filled with observations and corrections are pinned throughout the room. 
				A cauldron simmers quietly in the corner.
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
