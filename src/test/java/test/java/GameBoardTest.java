package test.java;

import game.board.GameBoard;
import game.board.Position;
import game.pieces.AbstractStone;
import game.pieces.StandardStone;
import game.player.PlayerCenk;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GameBoardTest {

    private GameBoard gameBoard;

    @BeforeEach
    void setUp() {
        gameBoard = new GameBoard();
    }

    @AfterEach
    void tearDown() {
        gameBoard = null;
    }

    @Test
    void shouldReturnCorrectWidth() {
        assertEquals(17, gameBoard.getWidth());
    }

    @Test
    void shouldReturnCorrectHeight() {
        assertEquals(17, gameBoard.getHeight());
    }

    @Test
    void shouldValidatePositionCorrectly() {
        // Valid positions (array indices 0-16)
        assertTrue(gameBoard.isValidPosition(0, 0));
        assertTrue(gameBoard.isValidPosition(8, 8)); // Center
        assertTrue(gameBoard.isValidPosition(16, 16)); // Corner
        
        // Invalid positions
        assertFalse(gameBoard.isValidPosition(-1, 0));
        assertFalse(gameBoard.isValidPosition(0, -1));
        assertFalse(gameBoard.isValidPosition(17, 0));
        assertFalse(gameBoard.isValidPosition(0, 17));
    }

    @Test
    void shouldValidateLogicalPositionCorrectly() {
        // Valid logical positions (center 0,0 means -8 to +8)
        assertTrue(gameBoard.isValidLogicalPosition(0, 0)); // Center
        assertTrue(gameBoard.isValidLogicalPosition(-8, -8)); // Corner
        assertTrue(gameBoard.isValidLogicalPosition(8, 8)); // Opposite corner
        
        // Invalid logical positions
        assertFalse(gameBoard.isValidLogicalPosition(-9, 0));
        assertFalse(gameBoard.isValidLogicalPosition(0, -9));
        assertFalse(gameBoard.isValidLogicalPosition(9, 0));
        assertFalse(gameBoard.isValidLogicalPosition(0, 9));
    }

    @Test
    void shouldReturnCorrectTile() {
        // Test getting tile by array indices
        GameBoard.Tile tile = gameBoard.getTile(0, 0);
        assertNotNull(tile);
        assertEquals(0, tile.getX());
        assertEquals(0, tile.getY());
        
        // Test center tile
        GameBoard.Tile centerTile = gameBoard.getTile(8, 8);
        assertNotNull(centerTile);
        assertEquals(8, centerTile.getX());
        assertEquals(8, centerTile.getY());
        
        // Test invalid coordinates throw exception
        assertThrows(IndexOutOfBoundsException.class, () -> gameBoard.getTile(-1, 0));
    }

    @Test
    void shouldReturnCorrectLogicalTile() {
        // Test center (logical 0,0 = array index 8,8)
        GameBoard.Tile centerTile = gameBoard.getLogicalTile(0, 0);
        assertNotNull(centerTile);
        assertEquals(8, centerTile.getX()); // Array index
        assertEquals(8, centerTile.getY()); // Array index
        assertEquals(0, centerTile.getLogicalX()); // Logical coordinate
        assertEquals(0, centerTile.getLogicalY()); // Logical coordinate
        
        // Test invalid logical coordinates return null
        assertNull(gameBoard.getLogicalTile(-9, 0));
        assertNull(gameBoard.getLogicalTile(9, 0));
    }

    @Test
    void shouldCheckIfPositionIsOccupied() {
        Position position = Position.fromArrayIndex(8, 8);
        
        // Initially should not be occupied
        assertFalse(gameBoard.isOccupied(position));
        
        // Test with invalid position
        Position invalidPosition = Position.fromArrayIndex(-1, -1);
        assertFalse(gameBoard.isOccupied(invalidPosition));
    }

    @Test
    void shouldSetTilePlayableLogical() {
        // Test setting tile as non-playable using logical coordinates
        assertTrue(gameBoard.setTilePlayableLogical(0, 0, false));
        
        GameBoard.Tile tile = gameBoard.getLogicalTile(0, 0);
        assertNotNull(tile);
        assertFalse(tile.isPlayable());
        
        // Test setting it back to playable
        assertTrue(gameBoard.setTilePlayableLogical(0, 0, true));
        assertTrue(tile.isPlayable());
        
        // Test with invalid logical coordinates
        assertFalse(gameBoard.setTilePlayableLogical(-9, 0, false));
    }

    @Test
void shouldPlaceStoneCorrectly() {
    // Create a test player and stone with correct constructor parameters
    PlayerCenk player = new PlayerCenk("1", "TestPlayer");
    AbstractStone stone = new StandardStone(player, "TestStone", "Red");
    Position position = Position.fromArrayIndex(8, 8);

    // Test successful placement
    assertTrue(gameBoard.placeStone(position, stone));
    assertTrue(gameBoard.isOccupied(position));

    GameBoard.Tile tile = gameBoard.getTile(position);
    assertEquals(stone, tile.getStone());

    // Test placing stone on occupied tile should fail
    AbstractStone secondStone = new StandardStone(player, "SecondStone", "Blue");
    assertFalse(gameBoard.placeStone(position, secondStone));

    // Test placing stone on non-playable tile
    Position nonPlayablePosition = Position.fromArrayIndex(0, 0);
    gameBoard.setTilePlayableLogical(-8, -8, false); // Make it non-playable
    AbstractStone thirdStone = new StandardStone(player, "ThirdStone", "Green");
    assertFalse(gameBoard.placeStone(nonPlayablePosition, thirdStone));
}

}