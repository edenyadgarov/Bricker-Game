package gameobjects;

/**
 * An interface for objects that can add a life to the player.
 * Used to avoid direct dependency on the game manager.
 *
 * @author Eden Molkandov, Asaf Fluss.
 */
public interface LifeAdder {

	/**
	 * Adds a life to the player.
	 */
	void tryAddLife();
}
