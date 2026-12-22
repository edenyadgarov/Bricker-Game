package bricker.brick_strategies;

import danogl.GameObject;
import danogl.collisions.Layer;
import danogl.util.Counter;
import danogl.util.Vector2;
import danogl.gui.rendering.Renderable;
import danogl.gui.UserInputListener;
import gameobjects.ExtraPaddle;
import danogl.collisions.GameObjectCollection;

/**
 * A collision strategy that adds an extra paddle when triggered.
 * Ensures only one extra paddle can be added at a time using a flag.
 * The paddle appears at the center of the window and is removed after several hits.
 *
 * @author Eden Molkandov, Asaf Fluss.
 */
public class ExtraPaddleStrategy implements CollisionStrategy {
	private static final int PADDLE_HEIGHT = 20;
	private static final int PADDLE_WIDTH = 150;
	// Game object manager
	private final GameObjectCollection gameObjects;

	// Window dimensions for paddle positioning
	private final Vector2 windowDimensions;

	// Renderable for the paddle appearance
	private final Renderable paddleImage;

	// User input listener for paddle control
	private final UserInputListener inputListener;

	// Counter for destroyed bricks
	private Counter counter;

	/**
	 * Constructs a strategy that spawns an extra paddle if none exists.
	 *
	 * @param gameObjects       Collection to manage game objects.
	 * @param inputListener     Listener to control paddle movement.
	 * @param windowDimensions  Size of the window, used to position paddle.
	 * @param paddleImage       Image used to render the extra paddle.
	 * @param counter           Counter to track destroyed bricks.
	 */
	public ExtraPaddleStrategy(GameObjectCollection gameObjects, UserInputListener inputListener,
							   Vector2 windowDimensions, Renderable paddleImage, Counter counter) {
		this.gameObjects = gameObjects;
		this.windowDimensions = windowDimensions;
		this.paddleImage = paddleImage;
		this.inputListener = inputListener;
		this.counter = counter;
	}

	/**
	 * On collision, adds an extra paddle if not already created,
	 * then removes the brick and increments the score.
	 *
	 * @param collidingObject The brick being hit.
	 * @param collidedWith    The ball or object that hit the brick.
	 */
	@Override
	public void onCollision(GameObject collidingObject, GameObject collidedWith) {
		if (!StrategyFactory.getExtraPaddleCreated()) {
			ExtraPaddle extraPaddle = new ExtraPaddle(Vector2.ZERO,
					new Vector2(PADDLE_WIDTH, PADDLE_HEIGHT),
					paddleImage, inputListener, gameObjects, windowDimensions);
			extraPaddle.setCenter(new Vector2(windowDimensions.x() / 2,
					windowDimensions.y() / 2));
			gameObjects.addGameObject(extraPaddle);
			StrategyFactory.extraPaddleCreated();
		}
		gameObjects.removeGameObject(collidingObject, Layer.STATIC_OBJECTS);
		counter.increment();
	}
}