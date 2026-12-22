package bricker.brick_strategies;

import danogl.collisions.GameObjectCollection;
import danogl.gui.*;
import danogl.gui.rendering.Renderable;
import danogl.util.Counter;
import danogl.util.Vector2;
import gameobjects.Ball;
import gameobjects.LifeAdder;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Factory class for creating collision strategies for bricks.
 * Handles the logic for basic, special, and combined strategies.
 * Limits the number of special and double strategies in use.
 *
 * @author Eden Molkandov, Asaf Fluss.
 */
public class StrategyFactory {

	// Probability of using a basic strategy
	private static final float BASIC_PROBABILITY = 0.5f;

	// Random generator for strategy selection
	private static final Random random = new Random();

	// Limit on the number of special strategies
	private static final int MAX_SPECIAL_BEHAVIORS = 3;

	// Limit on the number of double strategies
	private static final int MAX_DOUBLE_LAYERS = 2;

	// Paths to assets used in strategies
	private static final String PADDLE_IMAGE_PATH = "assets/paddle.png";
	private static final String BALL_IMAGE_PATH = "assets/ball.png";
	private static final String TURBO_SOUND_PATH = "assets/blop.wav";

	// Shared game resources
	private static Sound collisionSound;
	private static GameObjectCollection gameObjects;
	private static ImageReader imageReader;
	private static SoundReader soundReader;
	private static UserInputListener inputListener;
	private static WindowController windowController;
	private static Counter brickCounter;
	private static Vector2 windowDimensions;
	private static Renderable mainBallRenderable;
	private static Renderable paddleImage;
	private static boolean extraPaddleCreated = false;
	private static LifeAdder lifeAdder;

	/**
	 * Initializes dependencies and creates a collision strategy.
	 *
	 * @param gameObjects       Game object collection to manage objects
	 * @param imageReader       Reader for loading images
	 * @param soundReader       Reader for loading sound effects
	 * @param inputListener     Listener for user input
	 * @param windowController  Controller for window interactions
	 * @param brickCounter      Counter tracking destroyed bricks
	 * @param windowDimensions  Size of the game window
	 * @param lifeAdderArg      Interface to trigger extra life addition
	 * @return A collision strategy for a brick
	 */
	public static CollisionStrategy createStrategy(GameObjectCollection gameObjects,
												   ImageReader imageReader,
												   SoundReader soundReader,
												   UserInputListener inputListener,
												   WindowController windowController,
												   Counter brickCounter,
												   Vector2 windowDimensions,
												   LifeAdder lifeAdderArg) {
		StrategyFactory.gameObjects = gameObjects;
		StrategyFactory.imageReader = imageReader;
		StrategyFactory.soundReader = soundReader;
		StrategyFactory.inputListener = inputListener;
		StrategyFactory.windowController = windowController;
		StrategyFactory.brickCounter = brickCounter;
		StrategyFactory.windowDimensions = windowDimensions;
		StrategyFactory.collisionSound  = soundReader.readSound(TURBO_SOUND_PATH);
		StrategyFactory.lifeAdder = lifeAdderArg;
		mainBallRenderable = imageReader.readImage(BALL_IMAGE_PATH, false);
		paddleImage = imageReader.readImage(PADDLE_IMAGE_PATH, false);
		return createStrategyExtension(0, 0);
	}

	/** Randomly selects basic or special strategy based on limits */
	private static CollisionStrategy createStrategyExtension(int specialCount,
															 int doubleLayerCount) {
		float roll = random.nextFloat();

		if (roll < BASIC_PROBABILITY) {
			return new BasicCollisionStrategy(gameObjects, brickCounter);
		}

		SpecialStrategyType chosenStrategy = chooseSpecialStrategy(specialCount, doubleLayerCount);
		if (chosenStrategy == null) {
			return new BasicCollisionStrategy(gameObjects, brickCounter); // Handle the null case
		}
		return buildStrategy(chosenStrategy, specialCount, doubleLayerCount);
	}

	/** Selects one of the available strategy types */
	private static SpecialStrategyType chooseSpecialStrategy(int specialCount,
															 int doubleLayerCount) {
		List<SpecialStrategyType> possibleStrategies = createStrategies(specialCount,
				doubleLayerCount);
		if (possibleStrategies == null) {
			return null;
		}
		return possibleStrategies.get(random.nextInt(possibleStrategies.size()));
	}

	/** Builds a strategy instance based on type */
	private static CollisionStrategy buildStrategy(SpecialStrategyType type, int specialCount, int doubleLayerCount) {
		switch (type) {
			case PUCK:
				return new PuckStrategy(gameObjects, imageReader, soundReader,
						windowDimensions, brickCounter);
			case EXTRA_PADDLE:
				return new ExtraPaddleStrategy(gameObjects, inputListener, windowDimensions,
						paddleImage, brickCounter);
			case TURBO:
				return new TurboStrategy(gameObjects, imageReader,
						mainBallRenderable, brickCounter);
			case EXTRA_LIFE:
				return new ExtraLifeStrategy(gameObjects, imageReader, windowDimensions,
						lifeAdder, brickCounter);
			case DOUBLE:
				CollisionStrategy first = createSpecialOnlyStrategy(specialCount + 1,
						doubleLayerCount + 1);
				CollisionStrategy second = createSpecialOnlyStrategy(specialCount + 1,
						doubleLayerCount + 1);
				return new DoubleStrategy(gameObjects, first, second, brickCounter);
			default:
				return new BasicCollisionStrategy(gameObjects, brickCounter);
		}
	}
	/**
	 * @return Whether an extra paddle was already created.
	 */
	public static boolean getExtraPaddleCreated() {

		return extraPaddleCreated;
	}

	/**
	 * Marks that an extra paddle was created.
	 */
	public static void extraPaddleCreated() {

		extraPaddleCreated = true;
	}

	/**
	 * Resets the flag for extra paddle creation.
	 */
	public static void removeExtraPaddleCreated() {

		extraPaddleCreated = false;
	}

	/** Builds a strategy excluding basic logic */
	private static CollisionStrategy createSpecialOnlyStrategy(int specialCount, int
			doubleLayerCount) {
		List<SpecialStrategyType> possibleStrategies = createStrategies(specialCount,
				doubleLayerCount);
		if (possibleStrategies == null) {
			return new BasicCollisionStrategy(gameObjects, brickCounter); // Handle the null case
		}
		SpecialStrategyType chosenStrategy = possibleStrategies.get(random.nextInt(
				possibleStrategies.size()));
		return buildStrategy(chosenStrategy, specialCount, doubleLayerCount);
	}

	/** Builds a list of strategies available based on limits */
	private static List<SpecialStrategyType> createStrategies(int specialCount,
															  int doubleLayerCount) {
		List<SpecialStrategyType> possibleStrategies = new ArrayList<>();
		if (specialCount < MAX_SPECIAL_BEHAVIORS) {
			possibleStrategies.add(SpecialStrategyType.PUCK);
			possibleStrategies.add(SpecialStrategyType.EXTRA_PADDLE);
			possibleStrategies.add(SpecialStrategyType.TURBO);
			possibleStrategies.add(SpecialStrategyType.EXTRA_LIFE);
			if (doubleLayerCount < MAX_DOUBLE_LAYERS) {
				possibleStrategies.add(SpecialStrategyType.DOUBLE);
			}
		}

		if (possibleStrategies.isEmpty()) {
			return null;
		}
		return possibleStrategies;
	}
}
