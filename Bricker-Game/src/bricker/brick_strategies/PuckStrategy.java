
package bricker.brick_strategies;

import danogl.collisions.Layer;
import danogl.util.Counter;
import gameobjects.Puck;
import danogl.GameObject;
import danogl.collisions.GameObjectCollection;
import danogl.gui.ImageReader;
import danogl.gui.SoundReader;
import danogl.gui.Sound;
import danogl.gui.rendering.Renderable;
import danogl.util.Vector2;

import java.util.Random;

import static bricker.brickerutils.GameConstants.BALL_RADIUS;

/**
 * A collision strategy that spawns two additional puck balls
 * when a brick is destroyed. The pucks move in random directions
 * and do not cost lives if they fall.
 *
 * @author Eden Molkandov, Asaf Fluss.
 */
public class PuckStrategy implements CollisionStrategy {

	// Path to puck image asset
	private static final String PUCK_IMAGE_PATH = "assets/mockBall.png";

	// Path to puck sound asset
	private static final String PUCK_SOUND_PATH = "assets/blop.wav";

	// Size multiplier for puck radius relative to main ball
	private static final float PUCK_SIZE_RATIO = 0.75f;

	// Speed of puck movement
	private static final float PUCK_SPEED = 300f;

	// Random generator for puck directions
	private static final Random random = new Random();

	// Game object collection to add/remove objects
	private final GameObjectCollection gameObjects;

	// Image used for rendering the puck
	private final Renderable puckImage;

	// Sound effect for puck collision
	private final Sound puckSound;

	// Dimensions of the game window
	private final Vector2 windowDimensions;

	// Counter for destroyed bricks
	private Counter counter;

	/**
	 * Constructs a PuckStrategy instance.
	 *
	 * @param gameObjects       Game object collection.
	 * @param imageReader       Loads puck image.
	 * @param soundReader       Loads puck sound.
	 * @param windowDimensions  Window size for positioning pucks.
	 * @param counter           Counter for destroyed bricks.
	 */
	public PuckStrategy(GameObjectCollection gameObjects,
						ImageReader imageReader,
						SoundReader soundReader,
						Vector2 windowDimensions,
						Counter counter) {
		this.gameObjects = gameObjects;
		this.puckImage = imageReader.readImage(PUCK_IMAGE_PATH, true);
		this.puckSound = soundReader.readSound(PUCK_SOUND_PATH);
		this.windowDimensions = windowDimensions;
		this.counter = counter;
	}

	/**
	 * Spawns two pucks at the brick's location in random directions,
	 * removes the brick, and increments the brick counter.
	 *
	 * @param thisObj  The brick object.
	 * @param otherObj The object that collided with the brick (e.g., ball).
	 */
	@Override
	public void onCollision(GameObject thisObj, GameObject otherObj) {
		float puckSize = BALL_RADIUS * PUCK_SIZE_RATIO;
		for (int i = 0; i < 2; i++) {
			Puck puck = new Puck(
					thisObj.getCenter(),
					puckImage,
					puckSound,
					puckSize,
					randomDirection(),
					gameObjects,
					windowDimensions);
			gameObjects.addGameObject(puck);
		}
		gameObjects.removeGameObject(thisObj, Layer.STATIC_OBJECTS);
		this.counter.increment();
	}

	/**
	 * Generates a velocity vector pointing in a random direction
	 * within the upper half of the unit circle.
	 *
	 * @return A new velocity vector for the puck.
	 */
	private static Vector2 randomDirection() {
		double angle = random.nextDouble() * Math.PI;
		float velocityX = (float) Math.cos(angle) * PUCK_SPEED;
		float velocityY = (float) Math.sin(angle) * PUCK_SPEED;
		return new Vector2(velocityX, velocityY);
	}
}
