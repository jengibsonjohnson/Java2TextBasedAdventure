package game;

import java.time.LocalTime;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.ResourceBundle;
import java.util.function.Supplier;

/**
 * Handles time-of-day evaluation and localized text for the game. GameState is Singleton.
 * 
 * 2.3 Use of the Singleton pattern
 * 1.1 Proper use of visibility modifiers
 */
public class GameState 
{
	/**
	 * 1.6 Proper use of the final keyword
	 * 
	 * The static keyword ensures the instance belongs to the class rather than
	 * an individual object. Being final prevents the value from being changed or
	 * reassigned which means only one GameState instance can exist
	 */
	private static final GameState GAME_STATE_INSTANCE = new GameState();
	private Locale currentLocale;
	private LocalTime initializedGameTime;
	
	/**
	 * Private constructor used by the Singleton pattern
	 * Prevents external classes from creating additional GameState instances
	 */
	private GameState()
	{
		// Default locale
		currentLocale = Locale.US;
		initializedGameTime = LocalTime.now();
	}
	
	/**
	 * Get the single game instance
	 * @return 		the sole GameState instance shared throughout the application
	 */
	public static GameState getInstance()
	{
		return GAME_STATE_INSTANCE;
	}
	
	/**
     * Get the appropriate localized greeting that matches the given time
     * 
     * 5.1 Use of dates and times in your application
     * 
     * 4.2 Use of at least two of the built-in functional interfaces (#1) 
     * Uses a Supplier<LocalTime> to provide the current time when the greeting is evaluated.
     * 
     * @param locale      	the locale used to select the resource bundle
     * @param currentTime 	the time of day evaluated
	 * @return				the greeting to be displayed
	 */
	public String getGreeting(Locale locale, Supplier<LocalTime> currentTime)
	{
		if (locale == null)
		{
			return "";
		}
		
		if (currentTime == null)
		{
			return "";
		}
		
		// Set the locale and current Time
		currentLocale = locale;
		this.initializedGameTime = currentTime.get();
		
		// Determine the correct localized text to use
		if (!initializedGameTime.isAfter(LocalTime.of(6, 0, 0)))
		{
			return getLocalizedText(locale, "EarlyMorning");
		}
		else if (!initializedGameTime.isAfter(LocalTime.of(11, 59, 59)))
		{
			return getLocalizedText(locale, "Morning");
		}
		else if (!initializedGameTime.isAfter(LocalTime.of(12, 59, 59)))
		{
			return getLocalizedText(locale, "Noon");
		}
		else if (!initializedGameTime.isAfter(LocalTime.of(20, 59, 59)))
		{
			return getLocalizedText(locale, "Afternoon");
		}
		else
		{
			return getLocalizedText(locale, "Evening");
		}
	}
	
	/**
     * Loads the resource bundle for the specified locale, looks up the message key,
     * and returns the resulting text. Wrapped in try/catch block in case the resource
     * is missing and return a fallback value
     * 
     * 5.3.a Use of a Resource Bundle
     * 
     * @param locale 	the target locale for bundle
     * @param key    	the key corresponding to the message
	 * @return			the localized text associated with the specified key
	 */
	private String getLocalizedText(Locale locale, String key)
	{
		try 
		{
			ResourceBundle rb = ResourceBundle.getBundle("Game", locale);
			return rb.getString(key);			
		}
		catch (MissingResourceException e)
		{
			return key;
		}
		
	}
	
	/**
	 * Provide a String representation of the current GameState. Displays the initialized
	 * game time and current locale for testing/debugging purposes
	 * 
	 * 1.4.a Including override of .toString() in at least one scenario
	 * 
	 * @return		formatted String containing GameState information
	 */
	@Override
	public String toString()
	{
		return "GameState [initializedGameTime = " + initializedGameTime + ", locale = " + currentLocale + "]";
	}
	
	/**
     * Test helper method that accepts a time and locale to verify text output. Will check that currentTime
     * is provided and provided feedback if not supplied.
     *
     * @param currentTime the simulated time to test
     * @param locale      the locale to test against the resource bundle
     */
    public void testGreeting(Locale locale, Supplier<LocalTime> currentTime) 
    {
        if (currentTime == null)
        {
        	System.out.println("No time supplier provided in test");
        	return;
        }
    	
    	System.out.println("Testing time = " + currentTime + " & locale = " + locale);
        
        // System.out.println(getGreeting(locale, currentTime));
    }
}
