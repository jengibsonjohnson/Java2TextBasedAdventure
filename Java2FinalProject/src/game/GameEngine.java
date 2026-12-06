package game;
import enums.*;
import rooms.*;
import interfaces.*;
import objects.*;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.ResourceBundle;
import java.util.Scanner;
import java.util.function.Supplier;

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
	private static Player player;
	private static Helper helper;
	private static GameState gameState = GameState.getInstance();
	private static Locale us = Locale.of("en", "US");
	private static ArrayList<Room> rooms = new ArrayList<Room>();

	/**
	 * Initialize the Game data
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

		rooms.add(commonRoom);
		rooms.add(kitchen);
		rooms.add(nellsRoom);
		rooms.add(NellsWorkshop);
		rooms.add(pantry);
		rooms.add(courtyard);
		rooms.add(llensRoom);

		//displayAllRooms(rooms);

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

		// Create the Player object
		Player player = new Player(commonRoom);

		// Create the Game Data instance
		GameData gameData = new GameData(player, new Helper());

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

		//System.out.println(gameState.toString());

		System.out.println(greeting);

		System.out.println("""

				You know you are in your house. But you are on the floor.

				Snow drifts in lazily through the open FRONT DOOR and settles near you. You simply 
				stare at it for a moment, confused.

				Then the pain arrives. A throbbing ache in your shoulder and a burning heat on your 
				cheek. Every muscle protests as you force yourself upright. You touch your shoulder 
				and pull away your hand with a hiss. The injuries are fresh, but what happened?

				As you stand up, fighting the dizzyness, you search your memory. The last thing you 
				recall is an argument with your twin sister, Nell. 

				Raised voices. Anger. Fright. Then, nothing but darkness.

				Nell is nowhere to be seen.
				""");

		return gameData;
	}

	/**
	 * Test method to display all rooms in descending alphabetical order. Uses the Room’s compareTo()
	 * method from the Comparable interface and allows the list to be sorted in another order (in
	 * this case, it is reverse-alphabetical
	 * @param rooms		List of rooms
	 */
	public static void displayAllRooms(List<Room> rooms)
	{
		// Sort the rooms list reverse alphabetical
		Collections.sort(rooms, Collections.reverseOrder());

		// Print the room list
		rooms.forEach(room -> System.out.println(room.getRoomName()));
	}

	/**
	 * Main method which controls the overall gameplay
	 * @param args
	 */
	public static void main(String[] args) 
	{
		try 
		{
			Scanner sc = new Scanner(System.in);
			boolean isPlaying = true;

			// Initialize the game
			GameData gameData = initializeGame();
			player = gameData.getPlayer();
			helper = gameData.getHelper();

			while (isPlaying == true)
			{
				/**
				 * 8-10.1 Demonstration of reading/writing data from the console
				 */
				String command = sc.nextLine().toUpperCase().trim();

				if(command.length() < 1)
				{
					System.out.println("""
							
							Please provide a command to continue.
							
							""");
				}
				else
				{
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
						Action action = Action.valueOf(verb);

						switch (action) 
						{
						case HELP:

							// Show the game's help text
							helper.displayHelpText();

							break;

						case INVENTORY:

							// Display player inventory
							player.displayPlayerInventory();

							break;

						case QUIT:

							System.out.println("""
									
									You have quit the game.
									
									""");
							log.info("Game Quit");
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
								objectToClose = player.getCurrentRoom().searchInventory(noun);
							}

							// Close if found
							if (objectToClose != null && objectToClose instanceof Openable o) 
							{
								o.close();
							} 
							else 
							{
								System.out.println("""
										
										You cannot close that item.
										
										""");
							}

							break;

						case DRINK:

							InteractableObject itemToDrink = null;

							itemToDrink = player.searchInventory(noun);

							if (itemToDrink == null)
							{
								itemToDrink = player.getCurrentRoom().searchInventory(noun);
							}

							// Close if found
							if (itemToDrink != null && itemToDrink instanceof Drinkable d) 
							{
								Boolean drank = d.drinkEffect(player, player.getCurrentRoom());

								// If the Player drinks the tonic, start the game over
								if (drank && itemToDrink instanceof Tonic)
								{
									gameData = initializeGame();
									player = gameData.getPlayer();
									helper = gameData.getHelper();
								}
							}
							else 
							{
								System.out.println("""
										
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
								player.getCurrentRoom().addItem(objectToDrop);

								/**
								 * Tell the user it was dropped from their inventory
								 * 5.1.a Consider logging output to a database/flat file
								 */
								d.drop();
								System.out.println(d.dropMessage(objectToDrop));
								log.info("Player dropped up " + objectToDrop.getName());
							}

							else
							{
								// if they don't have the item, tell them they cannot drop it
								System.out.println("""
										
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
								objectToEat = player.getCurrentRoom().searchInventory(noun);
							}

							// If found check if edible, otherwise give feedback
							if (objectToEat != null && objectToEat instanceof Edible e) 
							{
								e.eat();

							} 
							else 
							{
								System.out.println("""
										
										You cannot eat that.
										
										""");
							}	

							break;

						case EXAMINE:

							// Check if the player wants to examine the current room
							if (noun == null || noun.isEmpty() || noun.equalsIgnoreCase("room"))
							{
								player.getCurrentRoom().examine();
							}

							else 
							{
								InteractableObject objectToExamine = null;

								// Check player's inventory first
								objectToExamine = player.searchInventory(noun);

								// If not found, check the room's inventory
								if (objectToExamine == null) 
								{
									objectToExamine = player.getCurrentRoom().searchInventory(noun);
								}

								// Examine if found, otherwise give feedback
								if (objectToExamine != null) 
								{
									objectToExamine.examine();
								} 
								else 
								{
									System.out.println("""
											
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
									Room newRoom = player.getCurrentRoom().getExit(noun);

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
										System.out.println(newRoom.getDescription());
										log.info("Player moved " + direction + " to " + newRoom.getRoomName());
									}

									else 
									{
										// if not, tell the player they cannot go that way
										System.out.println("""
												
												You cannot go that way.
												
												""");
									}
								}
							}
							catch (IllegalArgumentException e)
							{
								// Catches invalid strings and safely triggers your fallback feedback
								System.out.println("""
										
										Not a valid direction.
										
										""");
							}

							break;

						case KNOCK:

							InteractableObject knockTarget;

							// If the Player just typed knock, prompt for target
							if (noun.isBlank())
							{
								System.out.println("""
										
										Knock on what?
										
										""");
								noun = sc.nextLine().toUpperCase().trim();

								// If the Player does not provide a target
								if (noun.isBlank())
								{
									System.out.println("""
											
											Nothing was chosen.
											
											""");
									break;
								}
							}

							// First try exactly what the Player typed
							knockTarget = player.getCurrentRoom().searchInventory(noun);

							// If not found and they typed "ON X", remove the ON and try again
							if (knockTarget == null && noun.startsWith("ON "))
							{
								noun = noun.substring(3).trim();
								knockTarget = player.getCurrentRoom().searchInventory(noun);
							}

							if (knockTarget instanceof Knockable k)
							{
								k.knock(player);
								System.out.println(k.getKnockMessage());
							}
							else if (knockTarget == null)
							{
								System.out.println("""
										
										You don't see that here.
										
										""");
							}
							else
							{
								System.out.println("""
										
										You cannot knock on that.
										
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
								objectToOpen = player.getCurrentRoom().searchInventory(noun);
							}

							// Close if found
							if (objectToOpen != null && objectToOpen instanceof Openable o) 
							{
								o.open();
								System.out.println(o.openMessage());
							} 
							else 
							{
								System.out.println("""
										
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
									l.read();
								}

								else
								{
									System.out.println("""
											
											You cannot read that.
											
											""");
								}
							}

							else 
							{
								// if no, tell the player they cannot do that
								System.out.println("""
										
										You do not have that item in your inventory.
										
										""");
							}

							break;

						case TAKE:

							/**
							 * Check to see if the object exists in the player's current room
							 * 2.2 Valid example of encapsulation in at least two scenarios (#2)
							 */
							InteractableObject objectToTake = player.getCurrentRoom().searchInventory(noun);

							// If the object exists
							if (objectToTake != null) 
							{
								// Check that it can be added to the player's inventory (taken)
								if (objectToTake instanceof Takeable t)
								{
									// If yes, then add item to player inventory 
									player.addItem(objectToTake);

									// Remove it from room inventory
									player.getCurrentRoom().removeItem(objectToTake);

									// Tell the user it was added to their inventory
									t.take();
									System.out.println(t.pickupMessage(objectToTake));
									log.info("Player picked up " + objectToTake.getName());

								}

								// Check if the object is collectable
								// 6.1 Proper use of Try-Catch blocks
								else if (objectToTake instanceof Collectable c)
								{
									try 
									{
										c.canCollect(player, objectToTake);
										System.out.println(c.collectMessage(objectToTake));
									}
									catch (GameplayException e)
									{
										// 6.3 Use and creation of a custom exception
										System.out.println(e.getMessage());
									}
								}

								// If cannot be picked up, tell the player they cannot take that
								else
								{
									System.out.println("""
											
											You cannot take that.
											
											""");
								}
							}

							// If the object does not exist
							else
							{
								System.out.println("""
										
										That item does not exist here.
										
										""");
							}

							break;

						case USE:

							// Check to see if the object exists in the player's inventory
							InteractableObject objectToUse = player.searchInventory(noun);
							Room currentRoom = player.getCurrentRoom();

							// If the object exists
							if (objectToUse != null)
							{
								if (objectToUse instanceof Usable u)
								{
									// Prompt user for what they want to use the object on (the target)
									System.out.println("Use " + objectToUse.getName() + " on what?");

									String target = sc.nextLine().toUpperCase().trim();

									if (target.isEmpty())
									{
										System.out.println("""
												
												Nothing was chosen.
												
												""");
										break;
									}

									// Check player's inventory first for the target, then the current room's inventory
									InteractableObject usageTarget = player.searchInventory(target);

									if (usageTarget == null)
									{
										usageTarget = player.getCurrentRoom().searchInventory(target);
									}

									if (usageTarget != null)
									{
										// Use the item on the target
										Boolean usageSuccessful = u.useItem(player, player.getCurrentRoom(), usageTarget);

										/*
										 * 2.2 Valid example of encapsulation in at least two scenarios (#1)
										 */
										String message = u.useMessage(currentRoom);

										if (message != null && !message.isBlank())
										{
											System.out.println(message);											
										}
										else
										{
											System.out.println("You cannot use " + objectToUse.getName() + " on " + usageTarget.getName() + ".");
										}

										if (usageSuccessful)
										{
											if (!(objectToUse instanceof Reusable))
											{
												player.removeItem(objectToUse);
											}
										}
									}
									else
									{
										System.out.println("""
												
												You don't see that here.
												
												""");
									}
								}
								else
								{
									System.out.println("""
											
											You cannot use that item.
											
											""");
								}
							}
							else
							{
								// If not, tell the player they don't have that item
								System.out.println("""
										
										You do not have that item.
										
										""");
							}

							break;

						default:
							// Fallback code if no other case matches
							System.out.println("""
									
									Unknown action.
									
									""");
							break;
						}
					}

					catch (IllegalArgumentException e)
					{
						System.out.println(verb + " is not a valid action.");
					}
				}
			}
		}
		catch (Exception ex)
		{
			System.out.println(ex.toString());
		}
		finally 
		{
			//			log.info("Hello World, Again!");
			//			log.warn("Application warning");
			//			log.error("Something wrong happened");
		}
	}
}
