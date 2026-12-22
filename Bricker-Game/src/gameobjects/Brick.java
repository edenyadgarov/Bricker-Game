package gameobjects;

import bricker.brick_strategies.CollisionStrategy;
import danogl.GameObject;
import danogl.collisions.Collision;
import danogl.gui.rendering.Renderable;
import danogl.util.Vector2;

/**
 * A brick that the ball can hit. It uses a CollisionStrategy to define
 * what happens when it is hit (e.g. disappear, spawn, etc).
 *
 * @author Eden Molkandov, Asaf Fluss.
 */
public class Brick extends GameObject {

	// Strategy to define what happens when this brick is hit
	private final CollisionStrategy collisionStrategy;

	// True if this brick has already been hit
	public boolean isHit;

	/**
	 * Creates a new Brick object.
	 *
	 * @param topLeftCorner   Position of the brick in the window.
	 * @param dimensions      Width and height of the brick.
	 * @param renderable      Visual image of the brick.
	 * @param collisionStrategy The behavior this brick will use upon collision.
	 */
	public Brick(Vector2 topLeftCorner, Vector2 dimensions,
				 Renderable renderable, CollisionStrategy collisionStrategy) {
		super(topLeftCorner, dimensions, renderable);
		this.collisionStrategy = collisionStrategy;
		this.isHit = false;
	}

	/**
	 * Handles what happens when the brick is hit.
	 * Calls the strategy and marks this brick as hit.
	 *
	 * @param other     The object that collided with this brick.
	 * @param collision Collision data.
	 */
	@Override
	public void onCollisionEnter(GameObject other, Collision collision) {
		super.onCollisionEnter(other, collision);
		collisionStrategy.onCollision(this, other);
		isHit = true;
	}
}
