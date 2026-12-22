package bricker.brick_strategies;

import danogl.GameObject;

/**
 * An interface for defining different behaviors when a collision occurs
 * between two game objects (e.g., brick and ball).
 * Used to apply the Strategy design pattern to brick collisions.
 *
 * @author Eden Molkandov, Asaf Fluss.
 */
public interface CollisionStrategy {

	/**
	 * Handles the logic to be executed when a collision occurs.
	 *
	 * @param obj1 The first game object (usually the brick).
	 * @param obj2 The second game object (usually the ball).
	 */
	void onCollision(GameObject obj1, GameObject obj2);
}
