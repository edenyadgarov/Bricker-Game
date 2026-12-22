package gameobjects;

import danogl.GameObject;
import danogl.collisions.Collision;
import danogl.gui.Sound;
import danogl.gui.rendering.Renderable;
import danogl.util.Vector2;

/**
 * A bouncing ball used in the game. Changes direction when hitting objects, and plays a sound.
 * Counts meaningful collisions with game objects (like paddle or bricks).
 *
 * @author Eden Molkandov, Asaf Fluss.
 */
public class Ball extends GameObject {

	// Sound to play when the ball hits an object
	private final Sound collisionSound;

	// Ball hit counter
	private int collisionCounter = 0;

	/**
	 * Creates a new Ball instance.
	 *
	 * @param topLeftCorner The ball's initial top-left position on screen.
	 * @param dimensions    The size (width and height) of the ball.
	 * @param renderable    The image or shape that shows the ball on screen.
	 * @param collisionSound A sound effect to play when the ball hits something.
	 */
	public Ball(Vector2 topLeftCorner, Vector2 dimensions,
				Renderable renderable, Sound collisionSound) {
		super(topLeftCorner, dimensions, renderable);
		this.collisionSound = collisionSound;
	}

	/**
	 * Called when the ball hits another object.
	 * Changes direction and plays sound, unless the object is a FallingHeart.
	 *
	 * @param other     The object the ball collided with.
	 * @param collision Info about where and how the collision happened.
	 */
	@Override
	public void onCollisionEnter(GameObject other, Collision collision) {
		if (other instanceof FallingHeart) {
			return; // Don't bounce or play sound for hearts
		}
		super.onCollisionEnter(other, collision);
		Vector2 newVel = getVelocity().flipped(collision.getNormal());
		setVelocity(newVel);
		collisionSound.play();

		// Count only real, meaningful collisions (not with hearts)
		if (other instanceof Brick || other instanceof Paddle || other instanceof Ball) {
			this.collisionCounter++;
		}
	}

	/**
	 * @return The number of important collisions (with Brick, Paddle, or Ball).
	 */
	public int getCollisionCounter() {

		return this.collisionCounter;
	}
}
