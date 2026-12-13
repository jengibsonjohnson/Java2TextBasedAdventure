package rooms;
import objects.*;

/**
 * Class for the Kitchen, a Room a Player can enter and interact with. This room contains the Hearth where the Player can
 * build a fire (with Kindling and Firewood) to create Ashes. The room also contains the Cooking Pot where the Player can
 * create the Tonic.
 */
public class Kitchen extends Room 
{
	private Boolean hasTakenRose;
	private Boolean hasTakenLily;
	private Boolean hasTakenSage;
	private Boolean hasTakenDaisy;
	/**
	 * Default Constructor for superclass name and this room's description, creates objects for use by the Player
	 */
	public Kitchen() 
	{
		super("Kitchen", """

				You enter the Kitchen. The air smells faintly of fresh bread and woodsmoke, with a 
				central TABLE, a stone HEARTH, and a vase of FLOWERS visible at a glance. The Common
				Room is to the WEST and your room is to the SOUTH.
				""",
				"""
				The Kitchen holds the faint scent of fresh bread and burning firewood. A sturdy TABLE 
				surrounded by several CHAIRS occupies the center of the room. A loaf of BREAD rests 
				beside a worn CUTTING BOARD and a sharp KNIFE. A vase of fresh FLOWERS brightens the 
				space. To one side, a stone HEARTH supports a blackened COOKING POT, while a set of
				fire tools hangs within easy reach.

				The Common Room is to the WEST and your room is to the SOUTH.
				""");

		InteractableObject table = new InteractableObject("TABLE", """

				A solid wooden table scarred by hundreds of meals, conversations, and daily work. 
				Despite the scratches and stains, it remains sturdy and well cared for.
				""");

		InteractableObject chairs = new InteractableObject("CHAIRS", """

				Several simple wooden chairs surround the table. Though plain, they appear comfortable 
				enough for long meals and friendly gatherings.
				""");

		InteractableObject cuttingBoard = new InteractableObject("CUTTING BOARD", """

				A thick wooden cutting board marked by countless knife cuts. Years of use have left 
				its surface worn but functional.
				""");

		InteractableObject knife = new InteractableObject("KNIFE", """

				The blade is clean and sharp, its wooden handle worn smooth.
				""");

		InteractableObject bread = new Bread();
		InteractableObject hearth = new Hearth();
		InteractableObject flowers = new Flowers(this);	
		CookingPot cookingPot = new CookingPot();	

		super.addItem(table);
		super.addItem(chairs);
		super.addItem(knife);
		super.addItem(bread);
		super.addItem(cuttingBoard);
		super.addItem(hearth);
		super.addItem(flowers);
		super.addItem(cookingPot);

		hasTakenRose = false;
		hasTakenLily = false;
		hasTakenSage = false;
		hasTakenDaisy = false;
	}

	/**
	 * Override method for examining this room
	 */
	@Override
	public void examine()
	{
		System.out.println("\nYou are in the " + getRoomName() + ".\n");
		System.out.println(getExaminationDescription());
	}

	/**
	 * Get if the Player has taken the Rose object
	 * 
	 * @return 		true if has taken, otherwise false
	 */
	public Boolean getHasTakenRose()
	{
		return hasTakenRose;
	}

	/**
	 * Get if the Player has taken the Lily object
	 * 
	 * @return 		true if has taken, otherwise false
	 */
	public Boolean getHasTakenLily()
	{
		return hasTakenLily;
	}

	/**
	 * Get if the Player has taken the Sage object
	 * 
	 * @return 		true if has taken, otherwise false
	 */
	public Boolean getHasTakenSage()
	{
		return hasTakenSage;
	}

	/**
	 * Get if the Player has taken the Daisy object
	 * 
	 * @return 		true if has taken, otherwise false
	 */
	public Boolean getHasTakenDaisy()
	{
		return hasTakenDaisy;
	}

	/**
	 * Set if the Player has taken the Rose object 
	 * @param value			true if has taken, otherwise false
	 */
	public void setHasTakenRose(Boolean value)
	{
		this.hasTakenRose = value;
	}

	/**
	 * Set if the Player has taken the Lily object 
	 * @param value			true if has taken, otherwise false
	 */
	public void setHasTakenLily(Boolean value)
	{
		this.hasTakenLily = value;
	}

	/**
	 * Set if the Player has taken the Sage object 
	 * @param value			true if has taken, otherwise false
	 */
	public void setHasTakenSage(Boolean value)
	{
		this.hasTakenSage = value;
	}

	/**
	 * Set if the Player has taken the Daisy object 
	 * @param value			true if has taken, otherwise false
	 */
	public void setHasTakenDaisy(Boolean value)
	{
		this.hasTakenDaisy = value;
	}
}
