package objects;

import interfaces.Droppable;
import interfaces.Legible;
import interfaces.Takeable;

/**
 * Class for the Page found in Nell's Room. It can be read, added to inventory, and dropped.
 */
public class Page extends InteractableObject implements Takeable, Droppable, Legible
{
	private Boolean hasBeenRead;
	private final String text = """

			One side contains a list of herbs, flowers, and minerals, many of which have been
			crossed out and replaced with alternatives. A note in the margin reads,
			'There must be a better way.'

			The other side details several failed experiments. Words such as 'clarity,'
			'recovery,' and 'side effects' appear repeatedly among the messy calculations.
			Without greater context, little of it makes sense to you.
			""";

	/**
	 * Default constructor
	 */
	public Page()
	{
		super("PAGE", """
				
				The PAGE contains a list of ingredients with several entries crossed out, while another 
				section mentions repeated "failed attempts." The meaning is unclear. Maybe if you read
				it more closely it would make more sense.
				""");

		setHasBeenRead(false);

	}

	/**
	 * Special actions on dropping the page
	 */
	@Override
	public void drop() 
	{
		// No special drop actions
	}

	/**
	 * Special actions on taking the page
	 */
	@Override
	public void take() 
	{
		// No special take actions
	}

	/**
	 * Display the page contents to the Player
	 * 
	 * @param player 		the current Player
	 */
	@Override
	public void read(Player player) 
	{
		// Verify a player has been passed in
		if (player == null)
		{
			return;
		}
		
		System.out.println(text);
		setHasBeenRead(true);
	}
	
	/**
	 * Get whether the page has been read by the Player
	 * 
	 * @return		true if has been read, false if has not been read
	 */
	@Override
	public Boolean getHasBeenRead() 
	{
		return hasBeenRead;
	}

	/**
	 * Set the value for has been read by the Player
	 * 
	 * @param value 		true if has been read, otherwise false
	 */
	@Override
	public void setHasBeenRead(Boolean value) 
	{
		this.hasBeenRead = value;
	}
}
