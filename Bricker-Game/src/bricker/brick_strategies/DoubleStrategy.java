package bricker.brick_strategies;

import danogl.GameObject;
import danogl.collisions.GameObjectCollection;
import danogl.collisions.Layer;
import danogl.util.Counter;
import gameobjects.Brick;

/**
 * A collision strategy that executes two different strategies simultaneously.
 * Intended for bricks that are assigned a combined behavior.
 * Adjusts the brick destruction counter to avoid double counting.
 *
 * @author Eden Molkandov, Afaf Fluss.
 */
public class DoubleStrategy implements CollisionStrategy {
	// Game object manager
	private final GameObjectCollection gameObjects;
	// First wrapped strategy
	private final CollisionStrategy firstStrategy;
	// Second wrapped strategy
	private final CollisionStrategy secondStrategy;
	// Counter for destroyed bricks
	private Counter counter;

	/**
	 * Constructs a double strategy.
	 *
	 * @param gameObjects Collection managing all game objects
	 * @param first First strategy to execute
	 * @param second Second strategy to execute
	 * @param counter Shared brick destruction counter
	 */
	public DoubleStrategy(GameObjectCollection gameObjects, CollisionStrategy first,
						  CollisionStrategy second, Counter counter) {
		this.gameObjects = gameObjects;
		this.firstStrategy = first;
		this.secondStrategy = second;
		this.counter = counter;
	}

/**
 * Handles a collision event by triggering both wrapped strategies.
 * Ensures that the brick destruction counter is only incremented once,
 *
 * @param thisObj The brick (or object) this strategy is attached to.
 * @param otherObj The object that collided with the brick (e.g., ball).
 * */
	@Override
	public void onCollision(GameObject thisObj, GameObject otherObj) {
		firstStrategy.onCollision(thisObj, otherObj);
		secondStrategy.onCollision(thisObj, otherObj);
		counter.decrement();
		if(firstStrategy instanceof DoubleStrategy) {
			counter.decrement();
		}
		if(secondStrategy instanceof DoubleStrategy) {
			counter.decrement();
		}
	}
}
