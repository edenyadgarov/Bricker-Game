package bricker.brick_strategies;

import danogl.GameObject;
import danogl.collisions.GameObjectCollection;
import danogl.collisions.Layer;
import danogl.gui.ImageReader;
import danogl.gui.rendering.Renderable;
import danogl.util.Counter;
import danogl.util.Vector2;
import gameobjects.FallingHeart;
import gameobjects.LifeAdder;

import static bricker.brickerutils.AssetPaths.HEART_IMAGE;


/**
 * A collision strategy that grants the player an extra life
 * by spawning a falling heart when a brick is destroyed.
 *
 * @author Eden Molkandov, Asaf Fluss.
 */
public class ExtraLifeStrategy implements CollisionStrategy {
	// Manages all game objects
	private final GameObjectCollection gameObjects;

	// Loads the heart image
	private final ImageReader imageReader;

	// Window dimensions
	private final Vector2 windowDimensions;

	// Interface to add a life
	private final LifeAdder lifeAdder;

	// Brick hit counter
	private Counter counter;

	// Path to the heart image
	private static final String HEART_IMAGE_PATH = HEART_IMAGE;

	/**
	 * Constructs a new ExtraLifeStrategy to spawn a falling heart when a brick is hit.
	 *
	 * @param gameObjects       The collection to add/remove game objects.
	 * @param imageReader       The image reader to load the heart image.
	 * @param windowDimensions  Dimensions of the game window (for sizing and placement).
	 * @param lifeAdder         Logic for adding a life when heart is collected.
	 * @param counter           Counter to track destroyed bricks.
	 */
	public ExtraLifeStrategy(GameObjectCollection gameObjects, ImageReader imageReader,
							 Vector2 windowDimensions, LifeAdder lifeAdder, Counter counter) {
		this.gameObjects = gameObjects;
		this.imageReader = imageReader;
		this.windowDimensions = windowDimensions;
		this.lifeAdder = lifeAdder;
		this.counter = counter;
	}

	/**
	 * Handles a collision: removes the brick, increments the counter,
	 * and spawns a falling heart at the brick's location.
	 *
	 * @param thisObj  The brick object being hit.
	 * @param otherObj The object that collided with the brick (usually the ball).
	 */
	@Override
	public void onCollision(GameObject thisObj, GameObject otherObj) {
		addHeart(thisObj.getCenter());
		gameObjects.removeGameObject(thisObj, Layer.STATIC_OBJECTS);
		counter.increment();
	}

	/**
	 * Creates a FallingHeart object at the given location.
	 * This heart falls downward and may add a life if collected by the paddle.
	 *
	 * @param brickCenter The center position of the brick that was hit.
	 */
	private void addHeart(Vector2 brickCenter) {
		Renderable heartImage = imageReader.readImage(HEART_IMAGE_PATH, true);
		Vector2 heartSize = new Vector2(windowDimensions.x() / 20f, windowDimensions.x() / 20f);
		Vector2 heartPos = brickCenter.subtract(heartSize.mult(0.5f));

		FallingHeart heart = new FallingHeart(
				heartPos,
				heartSize,
				heartImage,
				gameObjects,
				windowDimensions,
				lifeAdder
		);
		gameObjects.addGameObject(heart);
	}
}
