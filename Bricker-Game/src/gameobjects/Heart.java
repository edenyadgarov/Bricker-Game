package gameobjects;

import danogl.GameObject;
import danogl.gui.rendering.Renderable;
import danogl.util.Vector2;

/**
 * A static heart icon representing one life in the game.
 *
 * @author Eden Molkandov, Asaf Fluss.
 */
public class Heart extends GameObject {

	/**
	 * Creates a heart object in the game.
	 *
	 * @param topLeftCorner Top-left position of the heart.
	 * @param dimensions    Size of the heart.
	 * @param renderable    Image or shape shown for the heart.
	 */
	public Heart(Vector2 topLeftCorner, Vector2 dimensions, Renderable renderable) {
		super(topLeftCorner, dimensions, renderable);
	}

	/**
	 * No behavior on update – the heart is static.
	 *
	 * @param deltaTime Time since last frame.
	 */
	@Override
	public void update(float deltaTime) {
		super.update(deltaTime);
	}
}
