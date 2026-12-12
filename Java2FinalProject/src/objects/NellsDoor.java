package objects;

import interfaces.*;
import game.*;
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
	private String keyName = "KEY";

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
	public Boolean unlock(InteractableObject key)
	{
		resultMessage = null;

		// Check if correct key was provided
		if (key != null && key.getName().equalsIgnoreCase(keyName))
		{
			// Unlock the door
			this.isLocked = false;

			// Display successful message to player
			resultMessage = ("\nYou unlock " + getName() + " with " + key.getName());
			return true;
		}
		else
		{
			// Display unsuccessful message to player
			resultMessage = ("\nThat key does not fit " + getName());
			return false;
		}
	}

	/** 
	 * Message presented to player when attempting to interact with locked object 
	 */
	@Override
	public String getLockedMessage()
	{
		resultMessage = "\n" + getName() + " is firmly locked. You'll need to find a way to unlock it.\n";

		return resultMessage;
	}

	@Override
	public void open(Room currentRoom, Player player) 
	{
		// Check to see if the door is locked
		if (getIsLocked())
		{
			resultMessage = getLockedMessage();
			return;
		}
		
		// If the player has created the Tonic, Nell regains control and Player is victorious
		if (player.getHasCreatedTonic())
		{
			resultMessage = getVictoryMessage();
		}
		
		// If Player has not provided Tonic, Nell attacks Player and loses game
		else
		{
			resultMessage = getGameOverMessage();
		}
	}

	private String getVictoryMessage() 
	{
		resultMessage = """
				
				You push open Nell's door.
				
				Nell stands at the far side of th room, tense and restless. Broken tools and destroyed 
				books are strewn about her workshop.
				
				Nell's eyes lock on to you and for a brief moment, you fear you are too late to help her.
				
				You hold out the TONIC.
				
				She is across the room quicker than humanly possible and snatches the TONIC from your 
				hands. With trembling hands, she drinks everything from the BOTTLE. She lets out a 
				shuttering breath, and so do you, not realizing you had been holding yours since opening 
				the door.
				
				The tension leaves Nell's body. The wild look in her eyes fades, replaced with awareness 
				and lucidity.
				
				"It worked," she whispers, "it finally worked." 
				
				Nell lowers herself into her work chair and stretches her neck. Rubbing her temples she 
				says, "I didn't understand why or what was happening, but I've been fighting this rage 
				for weeks. I don't know where this curse came from, but it changes me. This brew won't 
				cure it, but it lets me think, it lets me remember.
				
				She looked at me, apologetic. "I'm sorry for attacking you, Llen, I tried to finish 
				before you came home from chopping wood, but I was too late. I managed to lock myself 
				away here, but not before hurting you and knocking you unconscious. I truly am sorry 
				about that. But you figured it out, you knew what had to be done, you saved me." She 
				giggled, "I guess there is an alchemist in there somewhere, deep down."
				
				For the first time since waking with no memory, you feel a sense of pease. Nell's 
				afflication may cause more questions than answers, but for right now, she is safe. 
				
				CONGRATULATIONS, YOU WIN!
				""";
	
		return resultMessage;
	}

	public String getGameOverMessage()
	{
		resultMessage = """
				
				You push open Nell's door.

				The room beyond is dark and unnaturally still. For a brief moment, you think it is 
				empty. Which is odd, considering you heard shuffling in here only moments ago.

				Then something moves in your peripheral vision.

				Nell emerges from the shadows on all fours, her movements jerky and unnatural. Her 
				eyes are wild and unrecognizing, fixed on you with predatory intent. Whatever illness 
				has consumed her has left little of the woman you knew behind. This is both your sister 
				and not your sister.

				Before you can react, she lunges, aiming for your throat.

				Pain explodes through your chest as you are thrown to the floor. The last thing you see 
				is Nell's feral face looming over you as darkness closes in.

				YOU HAVE DIED.	
				""";

		return resultMessage;
	}

	@Override
	public void close(Room currentRoom) 
	{
		resultMessage = null;
	}

	@Override
	public String getOpenMessage() 
	{
		return resultMessage;
	}

	@Override
	public Boolean getIsLocked() 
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
		
		Boolean hasFoundKey = player.getHasFoundKey();
		Boolean hasReadNotes = player.getHasReadNellsBook();

		// First check to see if the Player has the tonic
		if (player.hasItem("TONIC") && Boolean.TRUE.equals(hasFoundKey))
		{
			knockMessage = """

					"You finished it? Thank you."

					Relief fills Nell's voice for the first time all day. A thump sounds from inside 
					the workshop, followed by a sharp intake of breath.

					"I don't know how much longer I could've held on."

					The silence stretches for several seconds.

					"I'm so sorry, Llen... For earlier... what I did to you. For all of it."

					You hear movement near the door.

					"I'm ready when you are."
					""";
		}
		else if (player.hasItem("TONIC"))
		{
			knockMessage = """

					"You finished it? Thank you, Llen."

					Relief fills Nell's voice for the first time all day. A thump sounds from inside 
					the workshop, followed by a sharp intake of breath.

					"But you'll need the KEY to my workshop. It's under the RUG. Please hurry."
					""";
		}
		
		else if (Boolean.TRUE.equals(hasReadNotes))
		{
			knockMessage = """

					"Have you made the TONIC?"

					Before you can answer, she lets out a frustrated sigh.

					"Then don't open this door."

					Something scrapes across the floor inside the workshop. You think she may be
					barricading the door, but you can't be sure.

					"I'm serious, Llen. Finish the TONIC first."

					The silence that follows lasts a little too long. You hear a faint sniffle.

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

					"Please, just trust me. Look through my room. Everything you need is there."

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

	@Override
	public Boolean getIsOpen() 
	{
		return isOpen;
	}

	@Override
	public void setIsOpen(Boolean value) 
	{
		this.isOpen = value;		
	}
}
