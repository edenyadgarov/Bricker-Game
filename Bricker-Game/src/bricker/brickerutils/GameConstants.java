package bricker.brickerutils;

/**
 * All numeric constants used across the game (e.g., dimensions, speeds, limits).
 * Organized here to avoid magic numbers in the code.
 *
 * @author Eden Molkandov, Asaf Fluss.
 */
public class GameConstants {

	// Paddle properties
	public static final int PADDLE_HEIGHT = 20;
	public static final int PADDLE_WIDTH = 150;
	public static final float PADDLE_Y_OFFSET = 30f;

	// Ball properties
	public static final float BALL_RADIUS = 25f;
	public static final float BALL_SPEED = 250f;
	public static final float BALL_INITIAL_SPEED_X = BALL_SPEED;
	public static final float BALL_INITIAL_SPEED_Y = BALL_SPEED;
	public static final float BALL_START_FACTOR = 0.5f;

	// Game environment
	public static final int WALL_WIDTH = 10;
	public static final int TARGET_FRAMERATE = 80;
	public static final float HALF = 2f;

	// Brick settings
	public static final int BRICK_HEIGHT = 15;
	public static final int DEFAULT_BRICK_ROWS = 7;
	public static final int DEFAULT_BRICK_COLS = 8;
	public static final float BRICK_SPACING = 5f;
	public static final float PADDLE_TO_BRICK_SPACING = 20f;

	// Lives
	public static final int MAX_LIVES = 4;
	public static final int INITIAL_LIVES = 3;
	public static final float HEART_START_X = 55f;
	public static final float HEART_SPACING = 5f;
	public static final int LIVES_LABEL_X = 10;
	public static final int LIVES_LABEL_Y = 10;

	// Window size (for default initialization)
	public static final int DEFAULT_WINDOW_WIDTH = 800;
	public static final int DEFAULT_WINDOW_HEIGHT = 600;
}