package se233.chapter5part1;

import javafx.scene.input.KeyCode;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import se233.chapter5part1.model.GameCharacter;
import se233.chapter5part1.model.Keys;
import se233.chapter5part1.view.GameStage;

import java.lang.reflect.Field;

import static org.junit.jupiter.api.Assertions.*;

public class KeysTest {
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
    public void pressAllKeys() {
        Keys keys = new Keys();
        keys.add(KeyCode.A);
        keys.add(KeyCode.D);
        keys.add(KeyCode.W);
        assertTrue(keys.getKeys().get(gameCharacter.getLeftKey()));
        assertTrue(keys.getKeys().get(gameCharacter.getRightKey()));
        assertTrue(keys.getKeys().get(gameCharacter.getUpKey()));
    }

    @Test
    public void pressLKeys() {
        Keys keys = new Keys();
        keys.add(KeyCode.A);
        assertTrue(keys.getKeys().get(gameCharacter.getLeftKey()));
    }

    @Test
    public void pressRKeys() {
        Keys keys = new Keys();
        keys.add(KeyCode.D);
        assertTrue(keys.getKeys().get(gameCharacter.getRightKey()));
    }

    @Test
    public void pressWKeys() {
        Keys keys = new Keys();
        keys.add(KeyCode.W);
        assertTrue(keys.getKeys().get(gameCharacter.getUpKey()));
    }


}
