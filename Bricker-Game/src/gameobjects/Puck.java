package gameobjects;

import danogl.gui.Sound;
import danogl.gui.rendering.Renderable;
import danogl.util.Vector2;
import danogl.collisions.GameObjectCollection;

/**
 * A smaller ball (puck) spawned as part of a special strategy.
 * Behaves like a regular ball but does not affect lives.
 *
 * @author Eden Molkandov, Asaf Fluss.
 */
public class Puck extends Ball {

	// Access to all game objects for potential removal
	private final GameObjectCollection gameObjects;

	// Window size used for boundary checks or removal
	private final Vector2 windowDimensions;

	/**
	 * Creates a new puck object at a given position with given size and speed.
	 *
	 * @param center           Center position of the puck.
	 * @param image            Visual appearance of the puck.
	 * @param sound            Sound to play on collision.
	 * @param size             Size (diameter) of the puck.
	 * @param velocity         Initial velocity of the puck.
	 * @param gameObjects      Collection of game objects in the world.
	 * @param windowDimensions Window size, used to detect when puck leaves the screen.
	 */
	public Puck(Vector2 center, Renderable image, Sound sound, float size, Vector2 velocity,
				GameObjectCollection gameObjects, Vector2 windowDimensions) {
		super(Vector2.ZERO, new Vector2(size, size), image, sound);
		this.gameObjects = gameObjects;
		this.windowDimensions = windowDimensions;
		setCenter(center);
		setVelocity(velocity);
	}
}
