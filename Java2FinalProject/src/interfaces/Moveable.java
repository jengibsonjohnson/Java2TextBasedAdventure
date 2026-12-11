package interfaces;

public interface Moveable 
{
	/**
	 * Method to handle moving an object
	 */
	public void move();
	
	/**
	 * Message presented to player when attempting to move an object 
	 * 
	 * @return		the message to display to Player
	 */
	public String getMoveMessage();

}
