package gameobjects;

import bricker.brick_strategies.StrategyFactory;
import danogl.GameObject;
import danogl.gui.UserInputListener;
import danogl.gui.rendering.Renderable;
import danogl.collisions.Collision;
import danogl.collisions.GameObjectCollection;
import danogl.util.Vector2;

/**
 * A temporary extra paddle created by a brick strategy.
 * Disappears after being hit 4 times by balls.
 *
 * @author Eden Molkandov, Asaf Fluss.
 */
public class ExtraPaddle extends Paddle {

	// Max hits allowed before paddle disappears
	private static final int MAX_HITS = 4;

	// Counts how many times this paddle was hit
	private int hitCount = 0;

	// Reference to game object collection for removal
	private final GameObjectCollection gameObjects;

	/**
	 * Creates a new ExtraPaddle object.
	 *
	 * @param topLeftCorner     Initial position of the paddle.
	 * @param dimensions        Width and height of the paddle.
	 * @param renderable        Visual appearance of the paddle.
	 * @param inputListener     Listens to user key input.
	 * @param gameObjects       All active game objects.
	 * @param windowDimensions  Screen size (used in super).
	 */
	public ExtraPaddle(Vector2 topLeftCorner, Vector2 dimensions, Renderable renderable,
					   UserInputListener inputListener, GameObjectCollection gameObjects,
					   Vector2 windowDimensions) {
		super(topLeftCorner, dimensions, renderable, inputListener, windowDimensions);
		this.gameObjects = gameObjects;
	}

	/**
	 * Handles paddle collision. After 4 hits, the paddle removes itself.
	 *
	 * @param other     The object colliding with this paddle.
	 * @param collision Info about the collision.
	 */
	@Override
	public void onCollisionEnter(GameObject other, Collision collision) {
		super.onCollisionEnter(other, collision);
		if (other instanceof Ball) {
			hitCount++;
		}
		if (hitCount >= MAX_HITS) {
			gameObjects.removeGameObject(this);
			StrategyFactory.removeExtraPaddleCreated();
		}
	}
}
