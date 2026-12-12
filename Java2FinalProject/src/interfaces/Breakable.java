package interfaces;

import objects.*;

/**
 * Breakable interface indicates whether an object can be broken or damaged (like from the Player using
 * the AXE or the fire tools from the Kitchen)
 */
public interface Breakable 
{
	public void breakItem(Player player);
	
	public String getBreakMessage();
	
	public void setIsBroken(Boolean value);
	
	public Boolean getIsBroken();
}
