package game;

import enums.*;
import rooms.*;
import interfaces.*;
import objects.*;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.time.*;
import java.util.*;
import java.util.function.Consumer;
import java.util.function.Supplier;
import java.util.function.Function;

/**
 * Main class which controls the gameplay
 */
public class GameEngine 
{	
	/**
	 * Instantiate Logging Object to be used by the class
	 * Create locale and GameState Singleton
	 * 1.5 Proper use of the Static keyword
	 */
	final static Logger log = LogManager.getLogger();
	private static Scanner sc = new Scanner(System.in);
	private static Player player;
	private static Helper helper;
	private static GameState gameState = GameState.getInstance();
	private static Locale us = Locale.of("en", "US");
	private static ArrayList<Room> rooms = new ArrayList<Room>();
	private static GameData gameData;
	private static Notebook notebook;
	private static int gameSessionId;

	/**
	 * Initialize the Game data
	 * 
	 * @return		gameData
	 */
	private static GameData initializeGame()
	{
		// Instantiate room objects
		CommonRoom commonRoom = new CommonRoom();		
		Kitchen kitchen = new Kitchen();	
		NellsRoom nellsRoom = new NellsRoom();	
		NellsWorkshop NellsWorkshop = new NellsWorkshop();		
		Pantry pantry = new Pantry();		
		Courtyard courtyard = new Courtyard(commonRoom.getFrontDoor());		
		LlensRoom llensRoom = new LlensRoom();

		notebook = new Notebook();
		gameSessionId = notebook.generateGameSessionId();
		log.info("Game Initialized");

		rooms.add(commonRoom);
		rooms.add(kitchen);
		rooms.add(nellsRoom);
		rooms.add(NellsWorkshop);
		rooms.add(pantry);
		rooms.add(courtyard);
		rooms.add(llensRoom);

		// Set up exits
		commonRoom.setExit("north", nellsRoom);
		commonRoom.setExit("south", pantry);
		commonRoom.setExit("west", courtyard);
		commonRoom.setExit("east", kitchen);
		pantry.setExit("north", commonRoom);
		nellsRoom.setExit("south", commonRoom);
		nellsRoom.setExit("east", NellsWorkshop);
		NellsWorkshop.setExit("west", nellsRoom);
		courtyard.setExit("east", commonRoom);
		kitchen.setExit("west", commonRoom);
		kitchen.setExit("south", llensRoom);
		llensRoom.setExit("north", kitchen);

		// Set the Player object
		GameEngine.player = new Player(commonRoom);

		// Set the Game Data instance
		GameEngine.gameData = new GameData(player, new Helper());

		// Log game is initialized
		log.info("Game Initialized");

		/**
		 * Introduction to the game play
		 * Use the current time to drive the introduction message
		 * 2.1 Use of lambda expressions in at least five scenarios (#4)
		 * 5.3 Proper use of String localization
		 */
		Supplier<LocalTime> currentTime = () -> LocalTime.now();

		String greeting = gameState.getGreeting(us, currentTime);

		displayMessage(displayTitlescreen());

		// Display time-based greeting
		displayMessage(greeting);

		displayMessage("""

				You know you are in your house. But you are on the floor.

				Snow drifts in lazily through the open FRONT DOOR and settles near you. You simply 
				stare at it for a moment, confused.

				Then the pain arrives. A throbbing ache in your shoulder and a burning heat on your 
				cheek. Every muscle protests as you force yourself upright. You touch your shoulder 
				and pull away your hand with a hiss. Your injuries are fresh, but what happened?

				As you stand up, fighting the dizzyness, you search your memory. The last thing you 
				recall is an argument with your twin sister, Nell. 

				Raised voices. Anger. Fright. Then... nothing but darkness.

				Nell is nowhere to be seen.
				""");

		return gameData;
	}

	/**
	 * The Title Screen for the game
	 * 
	 * @return		the title screen to display
	 */
	private static String displayTitlescreen() 
	{
		return """
				\t\t=======================================================                              
				\t\t\t\t.~^ THE LAST RECIPE ^~.                                
				\t\t=======================================================

				\t\t\t\tA Text-Based Adventure

				\t\t\t\tby: Jen Gibson-Johnson

				\t\t=======================================================
				""";
	}

	/**
	 * Reset the game
	 */
	public static void resetGame()
	{
		// Clear rooms
		rooms.clear();

		// Reinitialize Game and Player
		gameData = initializeGame();

		if (gameData != null)
		{
			player = gameData.getPlayer();
			helper = gameData.getHelper();			
		}
	}

	/**
	 * Consumer was implemented here to handle displaying messages to the Player. The Consumer accepts 
	 * a String and outputs it to the console. This helper method is called game whenever Player feedback needs to display
	 * 
	 * @param message
	 */
	public static void displayMessage(String message)
	{
		Consumer<String> displayConsumer = text -> System.out.println(text);

		displayConsumer.accept(message);
	}

	/**
	 * Test method to display all rooms in descending alphabetical order. Uses the Room’s compareTo()
	 * method from the Comparable interface and allows the list to be sorted in another order (in
	 * this case, it is reverse-alphabetical
	 * 
	 * @param rooms		List of rooms
	 */
	public static void displayAllRooms(List<Room> rooms)
	{
		// Sort the rooms list reverse alphabetical
		Collections.sort(rooms, Collections.reverseOrder());

		// Print the room list
		rooms.forEach(room -> displayMessage(room.getRoomName()));
	}

	/**
	 * Main method which controls the overall gameplay
	 * 
	 * @param args
	 */
	public static void main(String[] args) 
	{
		try 
		{
			boolean isPlaying = true;

			// Initialize the game
			gameData = initializeGame();
			player = gameData.getPlayer();
			helper = gameData.getHelper();

			while (isPlaying && player != null && !Boolean.TRUE.equals(player.getIsGameOver()))
			{
				/**
				 * 8-10.1 Demonstration of reading/writing data from the console
				 */

				// Prevent a No Such Element Exception
				if (!sc.hasNextLine())
				{
					break;
				}

				// Get the input from the Player
				String command = sc.nextLine().toUpperCase().trim();			

				if(command.length() < 1)
				{
					displayMessage("""

							Please provide a command to continue.
							""");
				}
				else
				{
					// 4.2 Use of at least two of the built-in functional interfaces (#2)
					// This Function converts a String command from the Player into the corresponding Action enum
					Function<String, Action> commandParser = commandTest -> Action.valueOf(commandTest);

					// Find where the first space is to parse the verb first, no space will be -1
					int firstSpaceIndex = command.indexOf(" ");
					String verb;
					String noun = "";

					// If the there is only one word, then set the verb
					if (firstSpaceIndex == -1)
					{
						verb = command;
					}

					// Otherwise, parse up to the first space as the "verb" and then the rest goes into the "noun"
					else 
					{
						verb = command.substring(0, firstSpaceIndex).toUpperCase();
						noun = command.substring(firstSpaceIndex + 1).trim().toUpperCase();
					}

					// try to find the verb in the list of acceptable actions in the enumeration
					try 
					{
						// Set the Player's current Room
						Room currentRoom = player.getCurrentRoom();

						// 6.5 Use of assertions
						// Assertions verify that the Player always has a valid room assigned to them
						assert currentRoom != null : "Current room for Player should never be null";

						// If the currentRoom is ever null, throw an error and end the game
						if (currentRoom == null)
						{
							log.error("Current room was null");
							isPlaying = false;
							break;
						}

						// Convert the parsed verb into an Action enumeration
						Action action = commandParser.apply(verb);

						switch (action) 
						{
						case CREDITS:

							displayCredits();

							break;

						case HELP:

							// Show the game's help text
							helper.displayHelpText();

							break;

						case INVENTORY:

							// Display player inventory
							player.displayPlayerInventory();

							break;

						case NOTEBOOK:

							// Keep the notebook open while Player is using
							boolean notebookOpen = true;

							while (notebookOpen) 
							{
								String notebookAction;
								int notebookActionParsed = -1;

								// Display the notebook menu
								//notebook.AddNewNote("test note here");
								notebook.displayMenu();

								// Prevent a No Such Element Exception
								if (!sc.hasNextLine())
								{
									break;
								}

								// Get the input from the Player
								notebookAction = sc.nextLine().toUpperCase().trim();

								// Cast the value as an integer
								try 
								{
									notebookActionParsed = Integer.parseInt(notebookAction);
								}
								catch (NumberFormatException nf)
								{
									displayMessage("\nNot a valid selection.");
									//log.error(nf.getMessage());
								}

								switch (notebookActionParsed)
								{

								// Add a New Note
								case 1:

									String notebookAddNote;

									System.out.println("""

											What note would you like to add?
											""");

									notebookAddNote = sc.nextLine().trim();

									notebook.AddNewNote(notebookAddNote);

									break;

								// See All Notes
								case 2:

									ArrayList<String> notes = notebook.seeAllNotesForSession();

									if (notes.isEmpty())
									{
										displayMessage("""

												No notes have been recorded.
												""");
									}
									else
									{
										displayMessage("""

												================================================
												YOUR NOTEBOOK NOTES
												================================================""");

										for (String note : notes)
										{
											displayMessage(note);
										}
									}

									break;

								// Delete A Note
								case 3:

									String notebookDeleteNote;
									int notebookDeleteNoteParsed = -1;

									System.out.println("""

											What note would you like to delete?
											""");

									notebookDeleteNote = sc.nextLine().trim();

									try
									{
										notebookDeleteNoteParsed = Integer.parseInt(notebookDeleteNote);
									}
									catch (NumberFormatException nf)
									{
										displayMessage("\nNot a valid selection.");
										//log.error(nf.getMessage());
									}

									if (notebookDeleteNoteParsed > 0)
									{
										notebook.deleteNoteFromSession(notebookDeleteNoteParsed);
									}

									break;

								// Edit A Note
								case 4:

									String notebookEditNote;
									int notebookEditNoteParsed = -1;
									String updateText;

									System.out.println("""

											Which note would you like to edit?
											""");

									if (!sc.hasNextLine())
									{
										break;
									}

									// Get the input from the Player
									notebookEditNote = sc.nextLine().trim();

									try
									{
										notebookEditNoteParsed = Integer.parseInt(notebookEditNote);
									}
									catch (NumberFormatException nf)
									{
										displayMessage("\nNot a valid selection.");
										//log.error(nf.getMessage());
									}

									if (notebookEditNoteParsed > 0)
									{
										System.out.println("""

												What would you like to update the text to?
												""");

										if (!sc.hasNextLine())
										{
											break;
										}

										updateText = sc.nextLine().trim();

										notebook.updateExistingNoteInSession(updateText, notebookEditNoteParsed);
									}

									break;

								// Export
								case 5:
									
									notebook.exportNotesToFile();
									
									break;
									
								// Delete Export
								case 6:
									
									notebook.deleteExportFile();
									
									break;
									
								// Exit
								case 7:
									notebookOpen = false;
									System.out.println("");
									break;

								default:
									if (notebookActionParsed > 7)
									{
										displayMessage("\nNot a valid selection.");
									}
									break;
								}
							}

							break;

						case QUIT:

							displayMessage("""

									You have quit the game.
									""");

							log.info("Player quit game.");
							isPlaying = false;

							break;

						case ROOMS:

							// Display the rooms the player has visited
							player.displayVisitedRooms();

							break;

						case CLOSE:

							// Check if the object exists in the player's inventory or their current room
							InteractableObject objectToClose = null;

							// Check player's inventory first
							objectToClose = player.searchInventory(noun);

							// If not found, check the room's inventory
							if (objectToClose == null) 
							{
								objectToClose = currentRoom.searchInventory(noun);
							}

							// Close if found
							if (objectToClose != null && objectToClose instanceof Openable o) 
							{
								o.close(currentRoom);
								displayMessage(o.getOpenMessage());
							} 
							else 
							{
								displayMessage("""

										You cannot close that item.
										""");
							}

							break;

						case DRINK:

							InteractableObject itemToDrink = null;

							itemToDrink = player.searchInventory(noun);

							if (itemToDrink == null)
							{
								itemToDrink = currentRoom.searchInventory(noun);
							}

							// Drink if found
							if (itemToDrink != null && itemToDrink instanceof Drinkable d) 
							{
								Boolean drank = d.getDrinkEffect(player, currentRoom);

								// If the Player drinks the tonic, start the game over
								if (Boolean.TRUE.equals(drank))
								{
									if (itemToDrink instanceof Tonic)
									{
										resetGame();
									}
								}
							}
							else 
							{
								displayMessage("""

										You cannot drink that.
										""");
							}

							break;

						case DROP:

							// Check to see if the object exists in the player's inventory
							InteractableObject objectToDrop = player.searchInventory(noun);

							// If the object exists and can be dropped
							if (objectToDrop != null && objectToDrop instanceof Droppable d) 
							{
								// if so, drop the item (and add it to the current room's inventory)
								player.removeItem(objectToDrop);

								// Add it to room inventory
								currentRoom.addItem(objectToDrop);

								/**
								 * Tell the user it was dropped from their inventory
								 * 5.1.a Consider logging output to a database/flat file
								 */
								d.drop(currentRoom);
								displayMessage(d.getDropMessage(objectToDrop));
								log.info("Player dropped " + objectToDrop.getName());
							}

							else
							{
								// if they don't have the item, tell them they cannot drop it
								displayMessage("""

										You do not have that item to drop.
										""");
							}

							break;

						case EAT:

							InteractableObject objectToEat = null;

							// Check player's inventory first
							objectToEat = player.searchInventory(noun);

							// If not found, check the room's inventory
							if (objectToEat == null) 
							{
								objectToEat = currentRoom.searchInventory(noun);
							}

							// If found check if edible, otherwise give feedback
							if (objectToEat != null && objectToEat instanceof Edible e) 
							{
								e.eat(currentRoom);

							} 
							else 
							{
								displayMessage("""

										You cannot eat that.
										""");
							}	

							break;

							// Handle Examine/Look the same
						case EXAMINE:
						case LOOK:

							// Check if the player wants to examine the current room
							// Handles just typing "LOOK" or "EXAMINE," "EXAMINE ROOM," "LOOK AT ROOM," and "LOOK AROUND"
							if (noun == null 
							|| noun.isEmpty() 
							|| noun.equalsIgnoreCase("room") 
							|| noun.equalsIgnoreCase("around") 
							|| noun.equalsIgnoreCase("at room"))
							{
								currentRoom.examine();
							}

							else 
							{
								// If Player says to "Look AT something" drop the AT from the noun
								if (noun.startsWith("AT "))
								{
									noun = noun.substring(3).trim();
								}

								InteractableObject objectToExamine = null;

								// Check player's inventory first
								objectToExamine = player.searchInventory(noun);

								// If not found, check the room's inventory
								if (objectToExamine == null) 
								{
									objectToExamine = currentRoom.searchInventory(noun);
								}

								// Examine if found, otherwise give feedback
								if (objectToExamine != null) 
								{
									objectToExamine.examine();
								} 
								else 
								{
									displayMessage("""

											You don't see that item here.
											""");
								}
							}

							break;

						case GO:

							try {

								// Get the direction the user has provided with the "go" command
								Direction direction = Direction.valueOf(noun);

								if (direction != null)
								{
									// check if the direction the player chose has an exit
									Room newRoom = currentRoom.getExit(noun);

									// check if the Player is trying to get to Nell's Room when the door is locked
									if (currentRoom instanceof NellsRoom && direction == Direction.EAST)
									{
										ItemFinder<NellsDoor> doorFinder = new ItemFinder<>(NellsDoor.class);
										NellsDoor door = doorFinder.findFirstIn(currentRoom.getInventory()).orElse(null);

										if (door != null && Boolean.TRUE.equals(door.getIsLocked()))
										{
											displayMessage(door.getLockedMessage());
											break;
										}

										if (door != null && !Boolean.TRUE.equals(door.getIsOpen()))
										{
											displayMessage("""

													NELL'S DOOR to her workshop is closed.
													""");
											break;
										}
									}

									if (newRoom != null)
									{
										/**
										 * if so, update the player's current room to the neighboring room
										 * Add the visited room to the Player’s visited room list; the Set will
										 * prevent the room being added more than once so the Player will not
										 * see duplicate rooms when viewing the list
										 */
										player.setCurrentRoom(newRoom);
										player.visitRoom(newRoom);
										displayMessage(newRoom.getDescription());
										log.info("Player moved " + direction + " to " + newRoom.getRoomName());
									}

									else 
									{
										// if not, tell the player they cannot go that way
										displayMessage("""

												You cannot go that way.
												""");
									}
								}
							}
							// 6.2 Use of catch, multi-catch, and finally clauses (this is mult-catch)
							catch (IllegalArgumentException | NullPointerException e)
							{
								// Catches invalid strings and safely triggers your fallback feedback
								displayMessage("""

										Not a valid direction.
										""");
							}

							break;

						case KNOCK:

							InteractableObject knockTarget;

							// If the Player just typed "knock," prompt for target
							if (noun.isBlank())
							{
								displayMessage("""

										Knock on what?
										""");

								// Prevent a No Such Element Exception
								if (!sc.hasNextLine())
								{
									break;
								}

								// Get the input from the Player
								noun = sc.nextLine().toUpperCase().trim();

								// If the Player does not provide a target
								if (noun.isBlank())
								{
									displayMessage("""

											Nothing was chosen.
											""");
									break;
								}
							}

							// First try to see if exactly what the Player typed is a noun
							knockTarget = currentRoom.searchInventory(noun);

							// If not found but they typed "ON X", remove the ON and try again
							if (knockTarget == null && noun.startsWith("ON "))
							{
								// Trim the provided noun to remove the ON
								noun = noun.substring(3).trim();
								knockTarget = currentRoom.searchInventory(noun);
							}

							// If the target is knockable, then complete the Knock action
							if (knockTarget instanceof Knockable k)
							{
								k.knock(player);
								displayMessage(k.getKnockMessage());
							}

							// If the target was not found
							else if (knockTarget == null)
							{
								displayMessage("""

										You don't see that here.
										""");
							}

							// If the target was found but it isn't Knockable
							else
							{
								displayMessage("""

										You cannot knock on that.
										""");
							}

							break;

						case MOVE:

							// Check if the object exists in the player's inventory or their current room
							InteractableObject objectToMove = null;

							// Check player's inventory first
							objectToMove = player.searchInventory(noun);

							// If not found, check the room's inventory
							if (objectToMove == null) 
							{
								objectToMove = currentRoom.searchInventory(noun);
							}

							// Close if found
							if (objectToMove != null && objectToMove instanceof Moveable m) 
							{
								m.move();
								displayMessage(m.getMoveMessage());
							} 
							else 
							{
								displayMessage("""

										You cannot move that item.
										""");
							}

							break;

						case OPEN:

							// Check if the object exists in the player's inventory or their current room
							InteractableObject objectToOpen = null;

							// Check player's inventory first
							objectToOpen = player.searchInventory(noun);

							// If not found, check the room's inventory
							if (objectToOpen == null) 
							{
								objectToOpen = currentRoom.searchInventory(noun);
							}

							// Open if found
							if (objectToOpen != null && objectToOpen instanceof Openable o) 
							{
								o.open(currentRoom, player);
								displayMessage(o.getOpenMessage());
							} 
							else 
							{
								displayMessage("""

										You cannot open that item.
										""");
							}

							break;

						case READ:

							// check that the item is in the player's inventory
							InteractableObject objectToRead = player.searchInventory(noun);

							if (objectToRead != null)
							{
								// if it is, check to see it's able to be read
								if (objectToRead instanceof Legible l)
								{
									// if yes, then read the item
									l.read(player);
								}

								else
								{
									displayMessage("""

											You cannot read that.
											""");
								}
							}

							else 
							{
								// if no, tell the player they cannot do that
								displayMessage("""

										You do not have that item in your inventory.
										""");
							}

							break;

						case TAKE:

							/**
							 * Check to see if the object exists in the player's current room
							 * 2.2 Valid example of encapsulation in at least two scenarios (#2)
							 */
							InteractableObject objectToTake = currentRoom.searchInventory(noun);

							// If the object exists
							if (objectToTake != null) 
							{
								// Check that it can be added to the player's inventory (taken)
								if (objectToTake instanceof Takeable t)
								{
									// If yes, then add item to player inventory 
									player.addItem(objectToTake);

									// Remove it from room inventory
									currentRoom.removeItem(objectToTake);

									// Tell the user it was added to their inventory
									t.take(currentRoom);
									displayMessage(t.getPickupMessage(objectToTake));
									log.info("Player picked up " + objectToTake.getName());

								}

								// Check if the object is collectable
								// 6.1 Proper use of Try-Catch blocks
								else if (objectToTake instanceof Collectable c)
								{
									try 
									{
										c.canCollect(player, objectToTake, currentRoom);
										displayMessage(c.getCollectMessage(objectToTake));
									}
									catch (GameplayException e)
									{
										// 6.3 Use and creation of a custom exception
										displayMessage(e.getMessage());
									}
								}

								// If cannot be picked up, tell the player they cannot take that
								else
								{
									displayMessage("""

											You cannot take that.
											""");
								}
							}

							// If the object does not exist
							else
							{
								displayMessage("""

										That item does not exist here.
										""");
							}

							break;

						case USE:

							// Check to see if the object exists in the player's inventory
							InteractableObject objectToUse = player.searchInventory(noun);

							// If the object exists
							if (objectToUse != null)
							{
								if (objectToUse instanceof Usable u)
								{
									// Prompt user for what they want to use the object on (the target)
									displayMessage("\nUse " + objectToUse.getName() + " on what?\n");

									// Prevent a No Such Element Exception
									if (!sc.hasNextLine())
									{
										break;
									}

									// Get the input from the Player
									String target = sc.nextLine().toUpperCase().trim();

									// If not provided, give feedback
									if (target.isEmpty())
									{
										displayMessage("""

												Nothing was chosen.
												""");
										break;
									}

									// Check player's inventory first for the target, then the current room's inventory
									InteractableObject usageTarget = player.searchInventory(target);

									if (usageTarget == null)
									{
										usageTarget = currentRoom.searchInventory(target);
									}

									if (usageTarget != null)
									{
										// Use the item on the target
										Boolean usageSuccessful = u.useItem(player, currentRoom, usageTarget);

										/*
										 * 2.2 Valid example of encapsulation in at least two scenarios (#1)
										 */
										String message = u.getUseMessage(currentRoom);

										if (message != null && !message.isBlank())
										{
											displayMessage(message);											
										}
										else
										{
											displayMessage("\nYou cannot use " + objectToUse.getName().toUpperCase() + " on " + usageTarget.getName() + ".\n");
										}

										// If the Player successfully used the item but it wasn't Reusable, remove from inventory
										if (Boolean.TRUE.equals(usageSuccessful))
										{
											if (!(objectToUse instanceof Reusable))
											{
												player.removeItem(objectToUse);
											}
										}
									}

									// If the object doesn't exist in the Room or their inventory
									else
									{
										displayMessage("""

												You don't see that here.
												""");
									}
								}

								// If the object isn't Usable
								else
								{
									displayMessage("""

											You cannot use that item.
											""");
								}
							}
							else
							{
								// Tell the player they don't have that item
								displayMessage("""

										You do not have that item to use.
										""");
							}

							break;

						default:
							// Fallback code if no other case matches
							displayMessage("""

									Unknown action.
									""");
							break;
						}

						// Log that the Player ended the game
						if (Boolean.TRUE.equals(player.getIsGameOver()))
						{
							log.info("Player reached Game Over.");
						}
					}
					catch (IllegalArgumentException e)
					{
						displayMessage("\n" + verb + " is not a valid action.\n");
					}
				}
			}
		}
		//6.2 Use of catch, multi-catch, and finally clauses (this is catch)
		catch (Exception ex)
		{
			displayMessage(ex.toString());
			log.error(ex.getMessage());
		}
		//6.2 Use of catch, multi-catch, and finally clauses (this is finally)
		finally 
		{
			// Close the scanner instance
			if (sc != null)
			{
				sc.close();				
			}

			// Log the game session is over
			log.info("Game session ended");

			// Display thank you message
			displayMessage("Thanks for playing!");
		}
	}

	/**
	 * Display the credits for the game
	 * 
	 * 6.4 Proper disposal of resources (try-with resources block)
	 * 8-10.2 Demonstration of the FileReader and FileWriter classes
	 */
	public static void displayCredits()
	{
		try (FileReader fileReader = new FileReader("credits.txt");
				Scanner creditScanner = new Scanner(fileReader))
		{
			while (creditScanner.hasNextLine())
			{
				displayMessage(creditScanner.nextLine());
			}
		}
		catch (IOException e)
		{
			displayMessage("Credits file not found!");

		} 
	}
}
