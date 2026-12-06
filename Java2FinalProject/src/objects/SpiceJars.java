package objects;

import interfaces.*;
import rooms.*;

public class SpiceJars extends InteractableObject implements Takeable, Droppable
{

	public SpiceJars() 
	{
		super("SPICE JARS", """
				
				Two glass jars sit on the shelf, one filled with dried rosemary and the other with 
				crushed peppercorns. Faded labels cling to their sides.
				""");
	}

	@Override
	public void drop() 
	{
		// No special action
	}

	@Override
	public void take()
	{
		// No special action
	}
}
