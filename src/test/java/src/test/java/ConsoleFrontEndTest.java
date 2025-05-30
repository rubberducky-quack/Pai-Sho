package src.test.java;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


class ConsoleFrontEndTest {

    @BeforeEach
    void setUp() {

    }

    @AfterEach
    void tearDown() {
    }

    @Test
    void requestPlayerAction() {
    }

    @Test
    void displayBoard() {
    }

    @Test
    void displayScore() {
    }

    @Test
     void displayCurrentPlayerInfo() {
    }

    @Test
    void displayMessage() {
    }

    @Test
    void displayGameOver() {
    }

    @Test
    void initializeBoardShape() {
        int breite = 17;
        int hoehe = 17;
        int radius = ((breite/2) * (hoehe/2) + 2);
        System.out.printf("Breite: %d, Hoehe: %d, Radius: %d\n", breite, hoehe, radius);

    }
}