package objects;

import enums.*;
import game.*;
import interfaces.*;
import rooms.*;

/**
 * Class for Nell's Door, which is an InteractableObject
 */
public class NellsDoor extends InteractableObject implements Lockable, Openable, Knockable
{
	/* Variables */
	private String resultMessage = null;
	private String knockMessage = null;
	private Boolean isOpen;
	private Boolean isLocked;
	private String keyName = "Nell's Key";

	/**
	 * 
	 */
	public NellsDoor() 
	{
		super("Nell's Door", """
				The workshop door is locked.

				You press an ear against the wood. For a moment, there's nothing. Then comes the 
				sound of movement from within. A scrape. A shuffle. Something bumps lightly against 
				the floor.

				"Nell?" you call.

				Silence.
				""");
		this.lock();
		isOpen = false;
	}

	/**
	 * Lock the object 
	 */
	@Override
	public void lock()
	{
		this.isLocked = true;
	}

	/** 
	 * Method to handle unlocking an object with specific item/key 
	 */
	@Override
	public boolean unlock(InteractableObject key)
	{
		resultMessage = null;

		// Check if correct key was provided
		if (key != null && key.getName().equalsIgnoreCase(keyName))
		{
			// Unlock the door
			this.isLocked = false;

			// Display successful message to player
			resultMessage = ("You unlock " + getName() + " with " + key.getName());
			return true;
		}
		else
		{
			// Display unsuccessful message to player
			resultMessage = ("That key does not fit " + getName());
			return false;
		}
	}

	/** 
	 * Message presented to player when attempting to interact with locked object 
	 */
	@Override
	public String getLockedMessage()
	{
		resultMessage = getName() + " is firmly locked. You'll need to find a way to unlock it.";

		return resultMessage;
	}

	@Override
	public void open() 
	{
		resultMessage = null;

	}

	@Override
	public void close() 
	{
		resultMessage = null;

	}

	@Override
	public String openMessage() 
	{
		return resultMessage;
	}

	@Override
	public Boolean isLocked() 
	{
		return isLocked;
	}

	@Override
	public void knock(Player player)
	{
		knockMessage = null;

		// Check to see if Player has Nell's book
		NellsBook notes = (NellsBook) player.getInventory().stream()
				.filter(item -> item instanceof NellsBook)
				.findFirst()
				.orElse(null);

		// First check to see if the Player has the tonic
		if (player.hasItem("TONIC"))
		{
			knockMessage = """
					
					Relief fills Nell's voice for the first time all day.

					"You finished it? Thank you."

					A thump sounds from inside the workshop, followed by a sharp intake of breath.

					"I don't know how much longer I could've held on."

					The silence stretches for several seconds.

					"I'm so sorry, Llen."

					Another pause.

					"...For earlier... what I did to you. For all of it."

					You hear movement near the door.

					"The tonic should work. It has to."

					Her voice drops to almost a whisper.

					"I'm ready when you are."
					""";
		}
		else if (notes != null && notes.hasBeenRead())
		{
			knockMessage = """
					
					"Have you made the tonic?"

					Before you can answer, she lets out a frustrated sigh.

					"Then don't open this door."

					Something scrapes across the floor inside the workshop.

					"I'm serious, Llen. Finish the tonic first."

					The silence that follows lasts a little too long.

					"Please. I don't want to hurt you. Not again."
					""";
		}
		else if (notes != null)
		{
			knockMessage = """
					
					Nell's voice comes through the door, tight and unsteady.

					"Llen, did you find my notes yet?"

					Something bumps against the far side of the door.

					"Read them. Everything you need is in there."

					"And whatever you do, don't open this door."
					""";
		}
		else
		{
			knockMessage = """
					
					Nell's voice comes through the door, tight and unsteady.

					"Llen, don't open the door."

					You start to speak, but she cuts you off.

					"Please. Just trust me. Look through my room. Everything you need is there."

					A muffled thump sounds from within the workshop.

					"And no matter what you hear, don't force your way in."
					""";
		}
	}

	@Override
	public String getKnockMessage() 
	{
		return knockMessage;
	}
}
