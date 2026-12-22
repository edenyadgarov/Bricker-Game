package gameobjects;

import danogl.GameObject;
import danogl.collisions.Collision;
import danogl.collisions.GameObjectCollection;
import danogl.gui.rendering.Renderable;
import danogl.util.Vector2;

/**
 * A falling heart that gives an extra life when caught by the paddle.
 * If missed, it disappears when exiting the screen.
 *
 * @author Eden Molkandov, Asaf Fluss.
 */
public class FallingHeart extends GameObject {

	// Falling speed of the heart
	private static final float FALL_SPEED = 100f;

	// Game object collection for removing the heart
	private final GameObjectCollection gameObjects;

	// Size of the screen – used to check when heart goes out off-screen
	private final Vector2 windowDimensions;

	// Interface to call life adding logic
	private final LifeAdder lifeAdder;

	/**
	 * Creates a new FallingHeart object that drops down the screen.
	 *
	 * @param position         Top-left start position of the heart.
	 * @param size             Width and height of the heart.
	 * @param renderable       Visual representation of the heart.
	 * @param gameObjects      All game objects – used for removal.
	 * @param windowDimensions Size of screen – to detect when heart leaves.
	 * @param lifeAdder        Allows giving extra life if collected.
	 */
	public FallingHeart(Vector2 position, Vector2 size, Renderable renderable,
						GameObjectCollection gameObjects, Vector2 windowDimensions,
						LifeAdder lifeAdder) {
		super(position, size, renderable);
		this.setVelocity(Vector2.DOWN.mult(FALL_SPEED));
		this.gameObjects = gameObjects;
		this.windowDimensions = windowDimensions;
		this.lifeAdder = lifeAdder;
	}

	/**
	 * Handles collision with the paddle.
	 * If collected by main paddle, adds a life and removes itself.
	 *
	 * @param other     The object colliding with the heart.
	 * @param collision Collision data (unused).
	 */
	@Override
	public void onCollisionEnter(GameObject other, Collision collision) {
		if (other.getTag().equals("mainPaddle")) {
			lifeAdder.tryAddLife();
			gameObjects.removeGameObject(this);
		}
	}

	/**
	 * Updates the heart's position.
	 * If it goes out of screen, removes itself.
	 *
	 * @param deltaTime Time since last frame.
	 */
	@Override
	public void update(float deltaTime) {
		super.update(deltaTime);
		if (getTopLeftCorner().y() > windowDimensions.y()) {
			gameObjects.removeGameObject(this);
		}
	}
}
