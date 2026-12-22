package main;

import bricker.brick_strategies.*;
import danogl.GameManager;
import danogl.GameObject;
import danogl.collisions.Layer;
import danogl.components.CoordinateSpace;
import danogl.gui.*;
import danogl.gui.rendering.Renderable;
import danogl.gui.rendering.TextRenderable;
import danogl.util.Counter;
import danogl.util.Vector2;
import gameobjects.*;
import bricker.brickerutils.AssetPaths;
import bricker.brickerutils.GameConstants;
import bricker.brickerutils.TextConstants;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.util.*;
import java.util.List;

/**
 * Manages the Bricker game: initializes, updates state, handles win/loss.
 * Loads assets and responds to player actions.
 *
 * @author Eden Molkandov, Asaf Fluss.
 */
public class BrickerGameManager extends GameManager implements LifeAdder {

	// Keyboard input listener
	private UserInputListener inputListener;

	// Loads image assets
	private ImageReader imageReader;

	// Loads sound assets
	private SoundReader soundReader;

	// Controls the window (UI, framerate, dialogs)
	private WindowController windowController;

	// The main game ball
	private Ball ball;

	// The main user paddle
	private GameObject mainPaddle;

	// Dimensions of the game window
	private Vector2 windowDimensions;

	// Counter for number of bricks hit
	private Counter brickCounter;

	// Current number of lives
	private int lives = GameConstants.INITIAL_LIVES;

	// Number of brick rows and columns
	private int brickRows;
	private int brickCols;

	// Image for the normal ball
	private Renderable ballImage;

	// Image for the turbo ball
	private Renderable turboImage;

	// Text object showing lives count
	private TextRenderable livesText;

	// List of displayed heart icons
	private List<GameObject> heartObjects;


	/**
	 * Constructs the Bricker game manager with given window title and dimensions.
	 *
	 * @param windowTitle      Title of the game window.
	 * @param windowDimensions Size of the window in pixels.
	 */
	BrickerGameManager(String windowTitle, Vector2 windowDimensions) {
		super(windowTitle, windowDimensions);
	}

	/**
	 * Initializes all game objects, listeners, images and layout for the game.
	 *
	 * @param imageReader      Tool to read image assets.
	 * @param soundReader      Tool to read sound assets.
	 * @param inputListener    Keyboard input listener.
	 * @param windowController Controls the game window and framerate.
	 */
	@Override
	public void initializeGame(ImageReader imageReader, SoundReader soundReader,
							   UserInputListener inputListener, WindowController windowController) {
		super.initializeGame(imageReader, soundReader, inputListener, windowController);
		this.inputListener = inputListener;
		this.imageReader = imageReader;
		this.soundReader = soundReader;
		this.windowController = windowController;
		this.windowDimensions = windowController.getWindowDimensions();
		this.brickCounter = new Counter(0);
		this.heartObjects = new ArrayList<>();

		windowController.setTargetFramerate(GameConstants.TARGET_FRAMERATE);
		this.ballImage = imageReader.readImage(AssetPaths.BALL_IMAGE, true);
		this.turboImage = imageReader.readImage(AssetPaths.TURBO_IMAGE, true);

		createBackground();
		createBall();
		createUserPaddle();
		createWalls();
		createBricks();
		createHearts();
		createLives();
	}

	/**
	 * Updates game logic each frame: checks for turbo state and end-game condition.
	 *
	 * @param deltaTime Time since last frame in seconds.
	 */

	@Override
	public void update(float deltaTime) {
		super.update(deltaTime);
		turboCheck();
		checkForGameEnd();
	}

	/**
	 * Checks if the turbo effect should be deactivated based on current ball image.
	 */

	private void turboCheck() {
		if (ball.renderer().getRenderable().equals(turboImage)) {
			TurboStrategy.checkTurboDeactivation(ball);
		}
	}

	/**
	 * Checks whether the player won or lost the game, and handles reset or exit.
	 */
	private void checkForGameEnd() {
		double ballHeight = ball.getCenter().y();
		String prompt = "";

		if (brickCols * brickRows == brickCounter.value()
				|| inputListener.isKeyPressed(KeyEvent.VK_W)) {
			prompt = TextConstants.WIN_PROMPT;
		} else if (ballHeight > windowDimensions.y()) {
			lives--;
			removeHearts();
			createHearts();
			updateLives();
			if (lives == 0) {
				prompt = TextConstants.LOSE_PROMPT;
			} else {
				nextRound();
			}
		}
		if (!prompt.isEmpty()) {
			if (windowController.openYesNoDialog(prompt)) {
				lives = GameConstants.INITIAL_LIVES;
				windowController.resetGame();
			} else {
				windowController.closeWindow();
			}
		}
	}

	/**
	 * Starts a new round by repositioning the ball at the center of the screen.
	 */
	private void nextRound() {
		ball.setCenter(windowDimensions.mult(GameConstants.BALL_START_FACTOR));
	}

	/**
	 * Creates the main ball with starting speed, direction, and adds it to the game.
	 */
	private void createBall() {
		Sound collisionSound = soundReader.readSound(AssetPaths.COLLISION_SOUND);
		ball = new Ball(Vector2.ZERO,
				new Vector2(GameConstants.BALL_RADIUS * 2, GameConstants.BALL_RADIUS * 2),
				ballImage, collisionSound);
		float ballVelX = GameConstants.BALL_INITIAL_SPEED_X;
		float ballVelY = GameConstants.BALL_INITIAL_SPEED_Y;
		if (new Random().nextBoolean()) {
			ballVelX = -ballVelX;
			ballVelY = -ballVelY;
		}
		ball.setVelocity(new Vector2(ballVelX, ballVelY));
		ball.setCenter(windowDimensions.mult(GameConstants.BALL_START_FACTOR));
		gameObjects().addGameObject(ball);
	}

	/**
	 * Creates the user-controlled paddle and places it at the bottom of the screen.
	 */
	private void createUserPaddle() {
		Renderable paddleImage = imageReader.readImage(AssetPaths.PADDLE_IMAGE,
				false);
		mainPaddle = new Paddle(Vector2.ZERO,
				new Vector2(GameConstants.PADDLE_WIDTH, GameConstants.PADDLE_HEIGHT),
				paddleImage, inputListener, windowDimensions);
		mainPaddle.setCenter(new Vector2(
				windowDimensions.x() / GameConstants.HALF,
				windowDimensions.y() - GameConstants.PADDLE_Y_OFFSET));
		mainPaddle.setTag(TextConstants.MAIN_PADDLE_TAG);
		gameObjects().addGameObject(mainPaddle);
	}

	/**
	 * Creates invisible walls around the play area to restrict ball movement.
	 */
	private void createWalls() {
		GameObject leftWall = new GameObject(Vector2.ZERO,
				new Vector2(GameConstants.WALL_WIDTH, windowDimensions.y()), null);
		GameObject rightWall = new GameObject(
				new Vector2(windowDimensions.x() - GameConstants.WALL_WIDTH, 0),
				new Vector2(GameConstants.WALL_WIDTH, windowDimensions.y()), null);
		GameObject topWall = new GameObject(
				new Vector2(0, windowDimensions.x() / 20f + GameConstants.WALL_WIDTH),
				new Vector2(windowDimensions.x(), GameConstants.WALL_WIDTH), null);
		gameObjects().addGameObject(leftWall);
		gameObjects().addGameObject(rightWall);
		gameObjects().addGameObject(topWall);
	}

	/**
	 * Adds a background image to the game window.
	 */
	private void createBackground() {
		Renderable bg = imageReader.readImage(AssetPaths.BACKGROUND_IMAGE, false);
		GameObject background = new GameObject(Vector2.ZERO, windowDimensions, bg);
		background.setCoordinateSpace(CoordinateSpace.CAMERA_COORDINATES);
		gameObjects().addGameObject(background, Layer.BACKGROUND);
	}

	/**
	 * Creates the brick layout at the top of the screen using a strategy factory.
	 */
	private void createBricks() {
		Renderable brickImage = imageReader.readImage(AssetPaths.BRICK_IMAGE, false);
		float spacing = GameConstants.BRICK_SPACING;
		float brickWidth = (windowDimensions.x() - GameConstants.WALL_WIDTH * 2
				- (brickCols - 1) * spacing) / brickCols;
		float startY = GameConstants.PADDLE_Y_OFFSET
				+ GameConstants.PADDLE_HEIGHT + GameConstants.PADDLE_TO_BRICK_SPACING;
		for (int row = 0; row < brickRows; row++) {
			for (int col = 0; col < brickCols; col++) {
				float x = GameConstants.WALL_WIDTH + col * (brickWidth + spacing);
				float y = startY + row * (GameConstants.BRICK_HEIGHT + spacing);
				CollisionStrategy strategy = StrategyFactory.createStrategy(gameObjects(), imageReader,
						soundReader, inputListener, windowController,
						brickCounter, windowDimensions, this);
				GameObject brick = new Brick(new Vector2(x, y),
						new Vector2(brickWidth, GameConstants.BRICK_HEIGHT),
						brickImage, strategy);
				gameObjects().addGameObject(brick, Layer.STATIC_OBJECTS);
			}
		}
	}

	/**
	 * Displays heart icons on the screen to represent the player's current lives.
	 */
	private void createHearts() {
		Renderable heartImage = imageReader.readImage(AssetPaths.HEART_IMAGE, false);
		float heartSize = windowDimensions.x() / 20f;
		Vector2 heartPos = new Vector2(GameConstants.HEART_START_X, GameConstants.LIVES_LABEL_Y);
		for (int i = 0; i < lives; i++) {
			GameObject heart = new Heart(heartPos,
					new Vector2(heartSize, heartSize), heartImage);
			heartPos = heartPos.add(new Vector2(heartSize + GameConstants.HEART_SPACING, 0));
			gameObjects().addGameObject(heart, Layer.STATIC_OBJECTS);
			heartObjects.add(heart);
		}
	}

	/**
	 * Removes all currently displayed heart icons from the game.
	 */
	private void removeHearts() {
		for (GameObject heart : heartObjects) {
			gameObjects().removeGameObject(heart, Layer.STATIC_OBJECTS);
		}
		heartObjects.clear();
	}

	/**
	 * Displays the lives counter text on the screen.
	 */
	private void createLives() {
		Vector2 livesPos = new Vector2(GameConstants.LIVES_LABEL_X, GameConstants.LIVES_LABEL_Y);
		float size = windowDimensions.x() / 20f;
		livesText = new TextRenderable(TextConstants.LIVES_LABEL + lives);
		livesText.setColor(Color.GREEN);
		GameObject livesObject = new Lives(livesPos, new Vector2(size, size), livesText);
		gameObjects().addGameObject(livesObject, Layer.STATIC_OBJECTS);
	}

	/**
	 * Updates the lives counter text and color based on the current number of lives.
	 */
	private void updateLives() {
		livesText.setString(TextConstants.LIVES_LABEL + lives);
		if (lives > 2) {
			livesText.setColor(Color.GREEN);
		} else if (lives == 2) {
			livesText.setColor(Color.YELLOW);
		} else if (lives == 1) {
			livesText.setColor(Color.RED);
		}
	}

	/**
	 * Attempts to increase life by 1, if not at maximum. Updates hearts and label.
	 */
	@Override
	public void tryAddLife() {
		if (lives < GameConstants.MAX_LIVES) {
			lives++;
			updateLives();
			removeHearts();
			createHearts();
		}
	}

	/**
	 * Starts the game loop.
	 */
	@Override
	public void run() {
		super.run();
	}

	/**
	 * Launches the Bricker game with optional custom brick layout.
	 *
	 * @param args Optional: number of brick columns and rows.
	 */
	public static void main(String[] args) {
		Vector2 winSize = new Vector2(GameConstants.DEFAULT_WINDOW_WIDTH,
				GameConstants.DEFAULT_WINDOW_HEIGHT);
		BrickerGameManager game = new BrickerGameManager(TextConstants.WINDOW_TITLE, winSize);
		if (args.length == 2) {
			game.brickCols = Integer.parseInt(args[0]);
			game.brickRows = Integer.parseInt(args[1]);
		} else {
			game.brickRows = GameConstants.DEFAULT_BRICK_ROWS;
			game.brickCols = GameConstants.DEFAULT_BRICK_COLS;
		}
		game.run();
	}
}
