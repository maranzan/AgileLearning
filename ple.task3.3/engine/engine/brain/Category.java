package engine.brain;

import Categories.BotCategory;
import Categories.PlayerCategory;

public abstract class Category {
	
	/*
	 * true if the two objects represent the same category
	 */
	public abstract boolean equals(Category c);

	/*
	 * true if this category specializes the given one.
	 */
	public abstract boolean specializes(Category c);
	
	public static final Category PLAYER = new PlayerCategory() ;
    // les adversaires du player
	public static final Category ADVERSARY = new BotCategory() ;
    // les alliés du player
	public static final Category TEAM = new PlayerCategory() ;
	
	//TODO
}


