package gameobjects;

import danogl.GameObject;
import danogl.gui.UserInputListener;
import danogl.gui.rendering.Renderable;
import danogl.util.Vector2;

import java.awt.event.KeyEvent;

/**
 * A paddle controlled by the user to bounce the ball.
 * Can move left and right within the window boundaries.
 *
 * @author Eden Molkandov, Asaf Fluss.
 */
public class Paddle extends GameObject {

	// Paddle movement speed
	private static final float MOVEMENT_SPEED = 300;

	// Listens to user keyboard input
	private final UserInputListener inputListener;

	// Window size used to restrict paddle movement
	private Vector2 windowDimensions;

	/**
	 * Creates a new Paddle instance.
	 *
	 * @param topLeftCorner  Initial top-left position of the paddle.
	 * @param dimensions     Paddle width and height.
	 * @param renderable     Visual representation of the paddle.
	 * @param inputListener  Reads user input (keyboard arrows).
	 * @param windowDimensions Used to restrict paddle movement inside the screen.
	 */
	public Paddle(Vector2 topLeftCorner, Vector2 dimensions, Renderable renderable,
				  UserInputListener inputListener, Vector2 windowDimensions) {
		super(topLeftCorner, dimensions, renderable);
		this.inputListener = inputListener;
		this.windowDimensions = windowDimensions;
	}

	/**
	 * Updates the paddle's position based on user input.
	 * Prevents the paddle from going outside the screen.
	 *
	 * @param deltaTime Time passed since last update.
	 */
	@Override
	public void update(float deltaTime) {
		super.update(deltaTime);
		Vector2 movementDir = Vector2.ZERO;

		if (inputListener.isKeyPressed(KeyEvent.VK_LEFT)) {
			movementDir = movementDir.add(Vector2.LEFT);
		}
		if (inputListener.isKeyPressed(KeyEvent.VK_RIGHT)) {
			movementDir = movementDir.add(Vector2.RIGHT);
		}

		setVelocity(movementDir.mult(MOVEMENT_SPEED));

		float clampedX = Math.max(0,
				Math.min(getTopLeftCorner().x(), windowDimensions.x() - getDimensions().x()));
		setTopLeftCorner(new Vector2(clampedX, getTopLeftCorner().y()));
	}
}
