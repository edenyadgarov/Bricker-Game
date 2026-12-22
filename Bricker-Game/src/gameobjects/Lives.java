package gameobjects;

import danogl.GameObject;
import danogl.gui.rendering.TextRenderable;
import danogl.util.Vector2;

/**
 * A text box that shows the number of lives left in the game.
 * Appears at the top of the screen.
 *
 * @author Eden Molkandov, Asaf Fluss.
 */
public class Lives extends GameObject {

	/**
	 * Creates a lives text object to display remaining lives.
	 *
	 * @param topLeftCorner Top-left position of the text.
	 * @param dimensions    Size of the text box.
	 * @param renderable    Text showing number of lives (as TextRenderable).
	 */
	public Lives(Vector2 topLeftCorner, Vector2 dimensions, TextRenderable renderable) {
		super(topLeftCorner, dimensions, renderable);
	}

	/**
	 * No behavior on update – lives text is static.
	 *
	 * @param deltaTime Time since last frame.
	 */
	@Override
	public void update(float deltaTime) {
		super.update(deltaTime);
	}
}
