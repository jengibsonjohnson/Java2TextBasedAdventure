package objects;

/**
 * Class for Desk, which is an InteractableObject. The desk contains a Page of Nell's Notes.
 */
public class Desk extends InteractableObject
{
	private Boolean hasPageBeenTaken;
	
	/**
	 * Default constructor
	 */
	public Desk()
	{
		super("DESK", """

				Nell's DESK is covered with notes and sketches. There is a PAGE of notes here.
				""");
		
		setHasPageBeenTaken(false);
	}
	
	/**
	 * Gets whether the Player has taken the page
	 * 
	 * @return		true if the page has been taken, otherwise false
	 */
	public Boolean getHasPageBeenTaken()
	{
		return hasPageBeenTaken;
	}
	
	/**
	 * Sets whether the Player has taken the page
	 * 
	 * @param value		true if the page has been taken, otherwise false
	 */
	public void setHasPageBeenTaken(Boolean value)
	{
		this.hasPageBeenTaken = value;
	}
}
