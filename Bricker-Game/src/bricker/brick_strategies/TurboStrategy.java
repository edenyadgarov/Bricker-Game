package bricker.brick_strategies;

import danogl.GameObject;
import danogl.collisions.Collision;
import danogl.collisions.GameObjectCollection;
import danogl.collisions.Layer;
import danogl.gui.ImageReader;
import danogl.gui.rendering.Renderable;
import danogl.util.Counter;
import gameobjects.Ball;

/**
 * A collision strategy that temporarily boosts the speed of the main ball
 * and changes its appearance. The effect ends after a few collisions.
 *
 * @author Eden Molkandov, Asaf Fluss.
 */
public class TurboStrategy implements CollisionStrategy {
	// Speed multiplier applied to the ball
	private static final double TURBO_FACTOR = 1.4;

	// Path to the red ball image used in turbo mode
	private static final String RED_BALL_PATH = "assets/redball.png";

	// Image reader to load the red ball texture
	private final ImageReader imageReader;

	// Renderable representing the original ball appearance
	private static Renderable originalBallRenderable;

	// Game object collection to add/remove objects
	private final GameObjectCollection gameObjects;

	// Reference to the ball currently in turbo mode (if any)
	private static Ball turboBall = null;

	// Renderable representing the turbo ball appearance
	private static Renderable turboBallRenderable;

	// Collision count when turbo mode started
	private static int turboStartCollisionCount;

	// Counter to track destroyed bricks
	private Counter counter;

	/**
	 * Constructs a TurboStrategy with game resources.
	 *
	 * @param gameObjects Collection to manage game objects
	 * @param imageReader Loads the red ball image
	 * @param originalBallRenderable The normal ball image used for comparison
	 * @param counter Counts destroyed bricks
	 */
	public TurboStrategy(GameObjectCollection gameObjects, ImageReader imageReader, Renderable originalBallRenderable,
						 Counter counter) {
		this.gameObjects = gameObjects;
		this.imageReader = imageReader;
		this.counter = counter;
		TurboStrategy.originalBallRenderable = originalBallRenderable;
		TurboStrategy.turboBallRenderable = imageReader.readImage(RED_BALL_PATH, true);
	}


	/**
	 * Handles collision: applies turbo effect if main ball collided.
	 *
	 * @param obj1 The object being hit (usually the brick)
	 * @param obj2 The object that hits (usually the ball)
	 */
	@Override
	public void onCollision(GameObject obj1, GameObject obj2) {
		if (obj2 instanceof Ball ball) {
			boolean isMainBall = ball.renderer().getRenderable().equals(originalBallRenderable);
			turboStartCollisionCount = ball.getCollisionCounter();
			if (isMainBall) {
				activateTurbo(ball);
			}
		}
		gameObjects.removeGameObject(obj1, Layer.STATIC_OBJECTS);
		this.counter.increment();
	}

	/**
	 * Activates turbo mode: speeds up the ball and changes its appearance.
	 *
	 * @param ball The ball to apply turbo effect to
	 */
	private void activateTurbo(Ball ball) {
		turboBall = ball;
		ball.setVelocity(ball.getVelocity().mult((float) TURBO_FACTOR));
		Renderable redBallRenderable = imageReader.readImage(RED_BALL_PATH, true);
		ball.renderer().setRenderable(redBallRenderable);
		System.out.println("Turbo activated for main ball: " + ball);
	}

	/**
	 * Deactivates turbo mode: restores original speed and appearance.
	 *
	 * @param ball The ball to deactivate turbo on
	 */
	private static void deactivateTurbo(Ball ball) {
		if (turboBall != null && turboBall.equals(ball)) {
			turboBall = null;
			ball.setVelocity(ball.getVelocity().mult((float) (1.0 / TURBO_FACTOR)));
			ball.renderer().setRenderable(originalBallRenderable);
			System.out.println("Turbo deactivated for ball: " + ball);
		}
	}

	/**
	 * Checks if turbo should be deactivated based on collision count.
	 *
	 * @param ball The ball to check
	 */
	public static void checkTurboDeactivation(Ball ball) {
		if (ball.renderer().getRenderable().equals(turboBallRenderable)) {
			if (ball.getCollisionCounter() >= turboStartCollisionCount + 6) {
				deactivateTurbo(ball);
			}
		}
	}
}
