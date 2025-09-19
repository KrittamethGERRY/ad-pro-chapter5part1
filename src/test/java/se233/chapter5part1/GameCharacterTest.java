package se233.chapter5part1;

import javafx.scene.input.KeyCode;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import se233.chapter5part1.model.GameCharacter;
import se233.chapter5part1.view.GameStage;

import java.lang.reflect.Field;

import static org.junit.jupiter.api.Assertions.*;

public class GameCharacterTest {
    Field xVelocityField, yVelocityField, yAccelerationField;
    private GameCharacter gameCharacter;

    @BeforeAll
    public static void initJfxRuntime() {
        javafx.application.Platform.startup(() -> {});
    }

    @BeforeEach
    public void setUp() throws NoSuchFieldException {
        gameCharacter = new GameCharacter(0, 30, 30, "assets/Character1.png"
                , 4, 3, 2, 111, 97, KeyCode.A, KeyCode.D, KeyCode.W);
        xVelocityField = gameCharacter.getClass().getDeclaredField("xVelocity");
        yVelocityField = gameCharacter.getClass().getDeclaredField("yVelocity");
        yAccelerationField = gameCharacter.getClass().getDeclaredField("yAcceleration");
        xVelocityField.setAccessible(true);
        yVelocityField.setAccessible(true);
        yAccelerationField.setAccessible(true);
    }

    @Test
    public void moveX_givenMoveRightOnce_thenXcoordinateIncreasedByXVelocity() throws IllegalAccessException {
        gameCharacter.respawn();
        gameCharacter.moveRight();
        gameCharacter.moveX();
        assertEquals(30 + xVelocityField.getInt(gameCharacter), gameCharacter.getX(), "Move right x");
    }

    @Test
    public void moveY_givenTwoConsecutiveCalls_thenYVelocityIncreases() throws IllegalAccessException {
        gameCharacter.respawn();
        gameCharacter.moveY();
        int yVelocity1 = yVelocityField.getInt(gameCharacter);
        gameCharacter.moveY();
        int yVelocity2 = yVelocityField.getInt(gameCharacter);
        assertTrue(yVelocity2 > yVelocity1, "Velocity is increasing");
    }

    @Test
    public void moveY_givenTwoConsecutiveCalls_thenYAccelerationUnchanged() throws IllegalAccessException {
        gameCharacter.respawn();
        gameCharacter.moveY();
        int yAcceleration1 = yAccelerationField.getInt(gameCharacter);
        gameCharacter.moveY();
        int yAcceleration2 = yAccelerationField.getInt(gameCharacter);
        assertEquals(yAcceleration1, yAcceleration2, "Acceleration is not change");
    }

    @Test
    public void respawn_givenNewGameCharacter_thenCoordinatesAre30_30() {
        gameCharacter.respawn();
        assertEquals(30, gameCharacter.getX(), "Initial x");
        assertEquals(30, gameCharacter.getY(), "Initial y");
    }

    @Test
    public void respawn_givenNewGameCharacter_thenScoreIs0() {
        gameCharacter.respawn();
        assertEquals(0, gameCharacter.getScore(), "Initial score");
    }

    @Test
    public void moveX_toLeftBorderOfThePane_thenCheckCollision() {
        gameCharacter.respawn();
        while (gameCharacter.getX() > -1) {
            gameCharacter.moveLeft();
            gameCharacter.moveX();
        }
        gameCharacter.checkReachGameWall();
        assertEquals(0, gameCharacter.getX(), "Move left x to left boundary");
    }

    @Test
    public void moveX_toRightBorderOfThePane_thenCheckCollision() {
        gameCharacter.respawn();
        int rightBoundary = GameStage.WIDTH - (int) gameCharacter.getWidth();
        while (gameCharacter.getX() < rightBoundary+1) {
            gameCharacter.moveRight();
            gameCharacter.moveX();
        }
        gameCharacter.checkReachGameWall();
        assertEquals(rightBoundary, gameCharacter.getX(), "Move right x to right boundary");
    }

    @Test
    public void characterIsOnGround_moveY_andJump_thenCheckIfJumpIsTrue() throws IllegalAccessException {
        gameCharacter.respawn();

        gameCharacter.setY(GameStage.GROUND - gameCharacter.getCharacterHeight());
        gameCharacter.setFalling(true);
        gameCharacter.checkReachFloor();

        int yBeforeJumping =  gameCharacter.getY();

        gameCharacter.jump();
        gameCharacter.moveY();

        int yAfterJumping = gameCharacter.getY();

        assertTrue(yAfterJumping < yBeforeJumping, "Jumping is not true");
    }

    @Test
    public void characterIsAirBorne_andCheckIfCanJump() {
        gameCharacter.respawn();
        gameCharacter.checkReachFloor();

        assertTrue(gameCharacter.getIsFalling(), "Jumping is not permitted");
    }

    @Test
    public void twoCharacterStand_toEachOther_andCheckTheCollisionBetweenCharacter() {
        GameCharacter secondCharacter = new GameCharacter(1, gameCharacter.getX() + 30, 30,  "assets/Character2.png", 4, 4 ,1, 129,66, KeyCode.LEFT, KeyCode.RIGHT, KeyCode.UP);
        gameCharacter.respawn();
        secondCharacter.respawn();
        gameCharacter.moveRight();
        gameCharacter.moveX();
        System.out.println(gameCharacter.getX() + " " + secondCharacter.getX());
        assertTrue(gameCharacter.getX() + secondCharacter.getX() - 30 <= 61, "The character is not collided in x-Axis");
    }

    @Test
    public void secondCharacter_spawnOnTopOfTheFirstCharacter_andCheckIfCollisionIsTrue() throws IllegalAccessException {
        GameCharacter secondCharacter = new GameCharacter(1, gameCharacter.getX(), gameCharacter.getY() + 66,  "assets/Character2.png", 4, 4 ,1, 129,66, KeyCode.LEFT, KeyCode.RIGHT, KeyCode.UP);
        gameCharacter.respawn();
        secondCharacter.respawn();
        gameCharacter.moveY();
        assertTrue(secondCharacter.collided(gameCharacter), "The character is not collided in y-Axis");
    }



}
