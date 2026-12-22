package bricker.brick_strategies;

import danogl.GameObject;
import danogl.collisions.GameObjectCollection;
import danogl.collisions.Layer;
import danogl.util.Counter;
import gameobjects.Brick;
import gameobjects.Puck;

/**
 * A basic implementation of the CollisionStrategy interface.
 * Removes the brick from the game when hit and increments the score counter.
 * This is the default behavior for a brick when it is struck by a ball.
 *
 * @author Eden Molkandov, Asaf Fluss.
 */
public class BasicCollisionStrategy implements CollisionStrategy {

	// Game objects manager
	private final GameObjectCollection gameObjects;

	// Brick hit counter
	private Counter counter;

	/**
	 * Constructs a basic collision strategy.
	 *
	 * @param gameObjects The game object collection to remove the brick from.
	 * @param counter     The counter to increment when a brick is hit.
	 */
	public BasicCollisionStrategy(GameObjectCollection gameObjects, Counter counter) {
		this.gameObjects = gameObjects;
		this.counter = counter;
	}

	/**
	 * Removes the brick from the game and increments the counter
	 * if it was not already hit before.
	 *
	 * @param obj1 The brick object to remove.
	 * @param obj2 The colliding object (usually the ball).
	 */
	@Override
	public void onCollision(GameObject obj1, GameObject obj2) {
		if(obj1 instanceof Brick && !((Brick) obj1).isHit){
			System.out.println("collision with brick detected");
			gameObjects.removeGameObject(obj1, Layer.STATIC_OBJECTS);
			this.counter.increment();
		}
	}
}
