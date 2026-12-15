package objects;

import interfaces.*;
import game.*;
import rooms.*;

/**
 * Class for Nell's Door, which is an InteractableObject. The Player can unlock (via Key) or break down the door with the Axe
 */
public class NellsDoor extends InteractableObject implements Lockable, Openable, Knockable, Breakable
{
	private String resultMessage = null;
	private String knockMessage = null;
	private String breakMessage = null;
	private Boolean isOpen;
	private Boolean isLocked;
	private Boolean isBroken;
	private String keyName = "KEY";

	/**
	 * Default constructor for Nell's Door, default is that is it locked, closed, and unbroken
	 */
	public NellsDoor() 
	{
		super("NELL'S DOOR", """

				The workshop door is locked.

				You press an ear against the wood. For a moment, there's nothing. Then comes the 
				sound of movement from within. A scrape. A shuffle. Something bumps lightly against 
				the floor.

				"Nell?" you call.

				Silence.
				""");
		this.lock();
		isOpen = false;
		isBroken = false;
	}

	/**
	 * Lock the door 
	 */
	@Override
	public void lock()
	{
		setIsLocked(true);
	}

	/** 
	 * Method to handle unlocking an object with specific item/key 
	 * 
	 * @param key		the object the Player is using as a Key
	 * @return			true if the key was used, otherwise false
	 */
	@Override
	public Boolean unlock(InteractableObject key)
	{
		resultMessage = null;

		// Check if correct key was provided
		if (key != null && key.getName().equalsIgnoreCase(keyName))
		{
			// Unlock the door
			setIsLocked(false);

			// Display successful message to player
			resultMessage = "\nYou unlock " + getName().toUpperCase() + " with " + key.getName().toUpperCase() + ".\n";
			return true;
		}
		else
		{
			// Display unsuccessful message to player
			resultMessage = ("\nThat key does not fit " + getName().toUpperCase() + "\n");
			return false;
		}
	}

	/** 
	 * Message presented to player when attempting to interact with locked object 
	 * 
	 * @return		the message to display to the Player
	 */
	@Override
	public String getLockedMessage()
	{
		resultMessage = """

				%s is firmly locked. You'll need to find a way to unlock it. If Nell in in her
				workshop, maybe you can ask to be let in.
				""".formatted(getName().toUpperCase());

		return resultMessage;
	}

	/**
	 * Action taken when the Player attempts to open Nell's Door
	 * 
	 * @param currentRoom		the Player's current room
	 * @param player			the current Player
	 */
	@Override
	public void open(Room currentRoom, Player player) 
	{
		// verify we have the current Room and player objects before continuing
		if (currentRoom == null || player == null)
		{
			return;
		}
		
		// Check to see if the door is locked
		if (Boolean.TRUE.equals(getIsLocked()))
		{
			resultMessage = getLockedMessage();
			return;
		}

		// If the player has created the Tonic, Nell regains control and Player is victorious
		if (player.getHasCreatedTonic())
		{
			resultMessage = getVictoryMessage();
			this.setIsOpen(true);
			player.setIsGameOver(true);
		}

		// If Player has not provided Tonic, Nell attacks Player and loses game
		else
		{
			resultMessage = getGameOverMessage(player);
			this.setIsOpen(true);
			player.setIsGameOver(true);
		}
	}

	/**
	 * Get the VICTORY message for the Player
	 * 
	 * @return		the text to display to the Player
	 */
	private String getVictoryMessage() 
	{
		resultMessage = """

				You push open NELL'S DOOR.

				Nell stands at the far side of the room, tense and restless. Broken tools and destroyed 
				books are strewn about her workshop.

				Her eyes lock on to you and for a brief moment, you fear you are too late to help her.

				You hold out the TONIC.

				She is across the room quicker than humanly possible and snatches the TONIC from your 
				fingers. With trembling hands, she drinks everything from the BOTTLE and lets out a
				shuttering breath. So do you, not realizing you had been holding yours since opening 
				the door.

				The tension leaves Nell's body. The wild look in her eyes fades, replaced with awareness 
				and lucidity.

				"It worked," she whispers, "it finally worked." 

				Nell lowers herself into her work chair and stretches her neck. Rubbing her temples she 
				says, "I didn't understand why or what was happening, but I've been fighting this rage 
				for weeks. I don't know where this curse came from, but it changes me. Makes me feel...
				inhuman. This brew won't cure it, but it lets me think clearly."

				She looks at me, apologetic. "I'm sorry for attacking you, Llen, I tried to finish 
				before you came home from chopping wood, but I was too late. I managed to lock myself 
				away here, but not before hurting you and knocking you unconscious. I truly am sorry 
				about that. But you figured it out! You knew what had to be done, you saved me." 
				
				She giggles, "I guess there is an alchemist in there somewhere, deep down."

				For the first time since waking from your unconscious you feel a sense of peace. Nell's 
				affliction may cause more questions than answers, but for right now, she is safe. 

				CONGRATULATIONS, YOU WIN!
				.
				.
				.
				.
				.
				""";

		return resultMessage;
	}

	/**
	 * Get the GAME OVER message for the Player
	 * 
	 * @return		the Game Over message to display for the Player
	 */
	public String getGameOverMessage(Player player)
	{
		// If the player breaks the door, then he is holding the Axe and will protect himself
		if (Boolean.TRUE.equals(getIsBroken()))
		{
			resultMessage = """

					The room beyond is dark and unnaturally still. For a brief moment, you think it is 
					empty. Which is odd, considering you heard Nell's screams in here only moments ago.

					Then something moves in your peripheral vision.

					Nell emerges from the shadows on all fours, her movements jerky and unnatural. Her 
					eyes are wild and unrecognizing, fixed on you with the look of a predator surveying its 
					prey. Whatever illness has consumed her has left little of the woman you knew behind. 
					This is both your sister and not your sister.

					She lunges at you, aiming at your throat.
					
					Before you can think of alternatives, your self-preservation instinct takes over. You
					swing the AXE in a wide arc and bring it down heavily towards the feral face coming
					towards you. The AXE find its home in the middle of Nell's chest with a squelchy 
					thunk.
					
					Nell staggers backwards clutching at the weapon to remove it, but your years of chopping
					wood have sunk the AXE deeply, and her bloodied hands do not have the strength to remove
					it. She drops to her knees, whispers something you cannot hear, and falls over.

					NELL HAS DIED.	
					.
					.
					.
					.
					.
					""";
		}
		// Else the Player has used the key to open the door and Nell will attack him
		else 
		{
			resultMessage = """

					You push open NELL'S DOOR.

					The room beyond is dark and unnaturally still. For a brief moment, you think it is 
					empty. Which is odd, considering you heard shuffling in here only moments ago.

					Then something moves in your peripheral vision.

					Nell emerges from the shadows on all fours, her movements jerky and unnatural. Her 
					eyes are wild and unrecognizing, fixed on you with the look of a predator surveying its 
					prey. Whatever illness has consumed her has left little of the woman you knew behind. 
					This is both your sister and not your sister.

					Before you can react, she lunges, aiming for your throat.

					Pain explodes through your chest as you are thrown to the floor. The last thing you see 
					is Nell's feral face looming over you as darkness closes in.

					YOU HAVE DIED.	
					.
					.
					.
					.
					.
					""";	
		}

		return resultMessage;
	}

	/**
	 * Close Nell's Door
	 * 
	 * @param currentRoom		the Player's current Room
	 */
	@Override
	public void close(Room currentRoom) 
	{
		resultMessage = null;
	}

	/**
	 * Get the message for when the door is opened
	 * 
	 * @return 		the message to display the Player
	 */
	@Override
	public String getOpenMessage() 
	{
		return resultMessage;
	}

	/**
	 * Get the door's isLocked value
	 * 
	 * @return		true if the door is locked, else false
	 */
	@Override
	public Boolean getIsLocked() 
	{
		return isLocked;
	}

	/**
	 * Set the Door to be locked or unlock based on passed in value
	 * @param value		true if locking, false if unlocked
	 */
	public void setIsLocked(Boolean value)
	{
		this.isLocked = value;
	}

	/**
	 * Game action when the Player knocks on Nell's Door
	 * 
	 * @param player		the current Player
	 */
	@Override
	public void knock(Player player)
	{
		knockMessage = null;
		
		// Verify we have the player object
		if (player == null)
		{
			return;
		}

		// Check to see if Player has Nell's book using generic ItemFinder class
		ItemFinder<NellsBook> bookFinder = new ItemFinder<>(NellsBook.class);
		NellsBook notes = bookFinder.findFirstIn(player.getInventory()).orElse(null);

		Boolean hasFoundKey = player.getHasFoundKey();
		Boolean hasReadNotes = player.getHasReadNellsBook();

		// First check to see if the Player has the TONIC and has the KEY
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

		// If the Player has the TONIC but not the KEY
		else if (player.hasItem("TONIC"))
		{
			knockMessage = """

					"You finished it? Thank you, Llen."

					Relief fills Nell's voice for the first time all day. A thump sounds from inside 
					the workshop, followed by a sharp intake of breath.

					"But you'll need the KEY to my workshop. It's under the RUG. Please hurry."
					""";
		}

		// If the Player decides to pull a Kool-Aid Man and bust through the door instead
		else if (Boolean.TRUE.equals(isBroken))
		{
			knockMessage = getGameOverMessage(player);
			this.setIsOpen(true);
			player.setIsGameOver(true);
		}

		// If the Player has read Nell's notes
		else if (Boolean.TRUE.equals(hasReadNotes))
		{
			knockMessage = """

					"Have you made the TONIC?"

					Before you can answer, she lets out a frustrated sigh.

					"Then don't open this door. I'm serious, Llen. Finish the TONIC first."

					Something scrapes across the floor inside the workshop. You think she may be
					barricading the door, but you can't be sure. You hear a faint sniffle.

					"Please. I don't want to hurt you. Not again."	
					""";
		}

		// If the Player has the BOOK but has not read the notes
		else if (notes != null)
		{
			knockMessage = """

					Nell's voice comes through the door, tight and unsteady.

					"Llen, did you find my notes yet?"

					Something bumps against the far side of the door.

					"Read them. Everything you need is in there. And whatever you do, don't open 
					this door."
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

	/**
	 * Get the message when the player knocks on Nell's Door
	 * 
	 * @return		the message to display to the Player
	 */
	@Override
	public String getKnockMessage() 
	{
		return knockMessage;
	}

	/**
	 * Get the status of Nell's Door
	 * 
	 * @return		true if the door is open, else false
	 */
	@Override
	public Boolean getIsOpen() 
	{
		return isOpen;
	}

	/**
	 * Set the open value for Nell's Door
	 * 
	 * @param value		true if opening the door, else false
	 */
	@Override
	public void setIsOpen(Boolean value) 
	{
		this.isOpen = value;		
	}

	/**
	 * Break the item and set the break message for the Player
	 * 
	 * @param player		the current Player
	 */
	@Override
	public void breakItem(Player player) 
	{
		// Ensure we have a player object before continuing
		if (player == null)
		{
			return;
		}
		
		System.out.print("""

				You repeatedly strike the door with the AXE until the weakened wood gives way. NELL'S 
				DOOR tears free of its hinges and crashes to the floor, leaving the doorway open. You
				hear Nell screaming from inside her workshop.
				""");

		setIsBroken(true);
		setIsLocked(false);

		breakMessage = getGameOverMessage(player);
		this.setIsOpen(true);
		player.setIsGameOver(true);
	}

	/**
	 * Pass the break message to display to the Player
	 * 
	 * @return			the message to display
	 */
	@Override
	public String getBreakMessage() 
	{
		return breakMessage;
	}

	/**
	 * Set whether the door is currently broken
	 * 
	 * @param value 	true means the object is broken, false means is is intact
	 */
	@Override
	public void setIsBroken(Boolean value) 
	{
		this.isBroken = value;		
	}

	/**
	 * Get the isBroken value for the object
	 * 
	 * @return 		true if broken, false if intact
	 */
	@Override
	public Boolean getIsBroken() 
	{
		return isBroken;
	}
}
